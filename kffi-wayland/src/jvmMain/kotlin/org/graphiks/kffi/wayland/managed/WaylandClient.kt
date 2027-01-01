package org.graphiks.kffi.wayland.managed

import java.lang.foreign.Arena
import java.lang.foreign.FunctionDescriptor
import java.lang.foreign.Linker
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.lang.invoke.MethodHandle
import java.lang.invoke.MethodHandles
import java.lang.invoke.MethodType
import java.util.concurrent.atomic.AtomicBoolean
import org.graphiks.kffi.posix.LinuxErrno
import org.graphiks.kffi.posix.PollFd
import org.graphiks.kffi.wayland.invokeNativePoll
import org.graphiks.kffi.wayland.wlKeyboardInterface
import org.graphiks.kffi.wayland.wlOutputInterface
import org.graphiks.kffi.wayland.wlPointerInterface
import org.graphiks.kffi.wayland.wlProxyMarshalArrayFlags
import org.graphiks.kffi.wayland.wlDataDeviceInterface
import org.graphiks.kffi.wayland.wlDataDeviceManagerInterface
import org.graphiks.kffi.wayland.virtualKeyboardManagerInterfaceV1
import org.graphiks.kffi.wayland.zwpTextInputManagerInterfaceV1
import org.graphiks.kffi.wayland.zwpTextInputInterfaceV1
import org.graphiks.kffi.wayland.wlSeatInterface
import org.graphiks.kffi.wayland.wlDisplayCancelRead
import org.graphiks.kffi.wayland.wlDisplayConnect
import org.graphiks.kffi.wayland.wlDisplayDisconnect
import org.graphiks.kffi.wayland.wlDisplayDispatchPending
import org.graphiks.kffi.wayland.wlDisplayFlush
import org.graphiks.kffi.wayland.wlDisplayGetError
import org.graphiks.kffi.wayland.wlDisplayGetFd
import org.graphiks.kffi.wayland.wlDisplayGetProtocolError
import org.graphiks.kffi.wayland.wlDisplayPrepareRead
import org.graphiks.kffi.wayland.wlDisplayReadEvents
import org.graphiks.kffi.wayland.wlDisplayRoundtrip
import org.graphiks.kffi.wayland.wlProxyAddListener
import org.graphiks.kffi.wayland.wlProxyGetVersion
import org.graphiks.kffi.wayland.wlProxyMarshalBind
import org.graphiks.kffi.wayland.wlProxyMarshalNewId
import org.graphiks.kffi.wayland.wlRegistryInterface
import org.graphiks.kffi.wayland.WL_REGISTRY_BIND
import org.graphiks.kffi.wayland.wlCompositorInterface
import org.graphiks.kffi.wayland.generated.xdg_wm_base_interface
import org.graphiks.kffi.wayland.wlShmInterface
import org.graphiks.kffi.wayland.XDG_DECORATION_MANAGER_DESTROY
import org.graphiks.kffi.wayland.XDG_DECORATION_MANAGER_GET_TOPLEVEL_DECORATION
import org.graphiks.kffi.wayland.XDG_DECORATION_MANAGER_INTERFACE_NAME
import org.graphiks.kffi.wayland.generated.zxdg_decoration_manager_v1_interface
import org.graphiks.kffi.wayland.generated.zxdg_toplevel_decoration_v1_interface
import org.graphiks.kffi.wayland.WP_FRACTIONAL_SCALE_MANAGER_DESTROY
import org.graphiks.kffi.wayland.WP_FRACTIONAL_SCALE_MANAGER_GET_FRACTIONAL_SCALE
import org.graphiks.kffi.wayland.WP_FRACTIONAL_SCALE_MANAGER_INTERFACE_NAME
import org.graphiks.kffi.wayland.generated.wp_fractional_scale_manager_v1_interface
import org.graphiks.kffi.wayland.generated.wp_fractional_scale_v1_interface
import org.graphiks.kffi.wayland.WP_VIEWPORTER_DESTROY
import org.graphiks.kffi.wayland.WP_VIEWPORTER_GET_VIEWPORT
import org.graphiks.kffi.wayland.WP_VIEWPORTER_INTERFACE_NAME
import org.graphiks.kffi.wayland.generated.wp_viewporter_interface
import org.graphiks.kffi.wayland.generated.wp_viewport_interface

/** Outcome of a display+wake poll issued by [WaylandClient.pollForEvents]. */
public enum class WaylandPollOutcome { DisplayReady, WakeOnly, Interrupted, Failed }

/**
 * Managed Wayland client: a typed facade over `libwayland-client`. KFFI owns
 * every native segment, upcall stub and listener struct; the consumer never
 * touches a protocol `MemorySegment`.
 *
 * Lifecycle: [connect] → (registry, pump) → idempotent [close]. Closing first
 * revokes the listeners and forces every pending retired [WaylandShmBuffer],
 * then destroys the cached decoration, fractional-scale, and viewporter managers, cancels
 * a prepared read, disconnects the display and frees the upcall arena.
 * Revocation is best-effort at the dispatcher re-check: a callback already in
 * flight or past that re-check may still run after the call returns. Consumers
 * capturing releasable state must synchronize their own callbacks. Consumers
 * still own active non-retired buffers, decorations and windows and close them
 * before closing the client; the client additionally forces only pending
 * retired buffers and its cached managers before disconnect — it does not
 * destroy every active buffer. Once [close] has returned, retiring or closing
 * a buffer cleans up locally without marshaling on the disconnected proxy.
 */
public class WaylandClient private constructor(
    private val display: MemorySegment,
    private val arena: Arena,
    public val fileDescriptor: Int,
) : AutoCloseable {

    private val closed = AtomicBoolean(false)
    private val errorSeen = AtomicBoolean(false)
    private val prepared = AtomicBoolean(false)
    private val registryListeners = ArrayList<WaylandRegistryListener>()
    private val lock = Any()
    private val advertisedGlobals = HashMap<String, Pair<Int, Int>>() // interface -> (numeric name, version)
    private val advertisedGlobalsByName = HashMap<Int, Pair<String, Int>>() // numeric name -> (interface, version)
    private var decorationManager: ManagedProxy? = null
    private var decorationUnavailableWarningPrinted: Boolean = false
    private val fractionalScaleManager = CachedGlobalManager(
        lock = lock,
        warnUnavailable = {
            System.err.println("kffi: wp_fractional_scale_manager_v1 is not advertised; fractional scale preferences are unavailable")
        },
        bind = { bindGlobal(WP_FRACTIONAL_SCALE_MANAGER_INTERFACE_NAME, maxVersion = 1) },
    )

    private val viewporterManager = CachedGlobalManager(
        lock = lock,
        warnUnavailable = { System.err.println(VIEWPORTER_UNAVAILABLE_MESSAGE) },
        bind = { bindGlobal(WP_VIEWPORTER_INTERFACE_NAME, maxVersion = 1) },
    )

    // Live fractional scale objects per surface, guarded by [lock]. Keyed by
    // surface instance identity: a new WaylandSurface wrapper never shares a
    // proxy, and instance keying cannot alias a recycled proxy address onto a
    // stale entry. Entries are removed at close via compare-and-remove untrack,
    // inside close() under this same lock. Any present entry refuses a new
    // creation — including during a concurrent close — so the compositor never
    // sees two live objects for one surface.
    private val liveFractionalScales = HashMap<WaylandSurface, WaylandFractionalScale>()
    // Live viewport objects per surface, guarded by [lock]. Keyed by surface
    // instance identity: a new WaylandSurface wrapper never shares a proxy, and
    // instance keying cannot alias a recycled proxy address onto a stale entry.
    // Any present entry refuses a new creation — including while a close is in
    // progress, before its untrack completes. Entries are removed at close via
    // compare-and-remove untrack under this same lock.
    private val liveViewports = HashMap<WaylandSurface, WaylandViewport>()

    // Pending retired buffers, guarded by [lock]: only buffers whose release is
    // still outstanding are tracked; active non-retired buffers never are.
    private val retiredBuffers = mutableSetOf<WaylandShmBuffer>()

    // Guarded by [lock]; written only inside [close]'s synchronized block, after
    // the pending buffers and the cached decoration, fractional-scale, and
    // viewporter managers have been destroyed.
    private var nativeDestroyAllowedFlag = true

    // `wl_display_get_registry` is a static inline header helper: no such
    // symbol exists in libwayland-client — the request goes through the
    // generic marshal (opcode 1, wl_registry interface), like everywhere else.
    private val registryProxy: MemorySegment = createRegistryProxy(display)

    /**
     * Binds the zwp_text_input_manager_v3 global and creates one
     * `zwp_text_input_v3` for [seat] through the fixed-arity array marshal
     * (wire order: new_id slot then the seat object).
     */
    public fun createTextInput(seat: WaylandSeat): WaylandTextInput? {
        registry
        if (!roundtrip()) return null
        val (name, advertised) = synchronized(advertisedGlobals) {
            advertisedGlobals["zwp_text_input_manager_v3"] ?: return null
        }
        val manager = bindWithInterface(
            name,
            zwpTextInputManagerInterfaceV1,
            minOf(advertised, 1),
            "zwp_text_input_manager_v3",
        ) ?: return null
        // get_text_input: new_id + seat — through the array marshal
        val marshal = requireHandle(wlProxyMarshalArrayFlags)
        val interfacePointer = zwpTextInputInterfaceV1
        Arena.ofConfined().use { arena ->
            val args = arena.allocate(ValueLayout.ADDRESS, 2)
            args.set(ValueLayout.ADDRESS, 0, MemorySegment.NULL)
            args.set(ValueLayout.ADDRESS, 8, seat.rawProxy)
            val proxy = marshal.invoke(manager, 1, interfacePointer, 1, 0, args) as MemorySegment
            return WaylandTextInput(proxy, managedArena, managedLock)
        }
    }

    /**
     * Creates the `wl_data_device` for [seat] through the fixed-arity
     * array marshal (wire order: new_id then the seat object).
     */
    public fun createDataDevice(seat: WaylandSeat): WaylandDataDevice? {
        registry
        if (!roundtrip()) return null
        val (name, advertised) = synchronized(advertisedGlobals) {
            advertisedGlobals["wl_data_device_manager"] ?: return null
        }
        val managerVersion = minOf(advertised, 3)
        val manager = bindWithInterface(
            name,
            wlDataDeviceManagerInterface ?: return null,
            managerVersion,
            "wl_data_device_manager",
        ) ?: return null
        val marshal = requireHandle(wlProxyMarshalArrayFlags)
        val interfacePointer = wlDataDeviceInterface ?: return null
        Arena.ofConfined().use { arena ->
            val args = arena.allocate(ValueLayout.ADDRESS, 2)
            args.set(ValueLayout.ADDRESS, 0, MemorySegment.NULL)
            args.set(ValueLayout.ADDRESS, 8, seat.rawProxy)
            val proxy = marshal.invoke(manager, 1, interfacePointer, managerVersion, 0, args) as MemorySegment
            return WaylandDataDevice(proxy, managedArena, managedLock)
        }
    }

    /**
     * Binds the zwlr_virtual_pointer_manager_v1 global (authored interface:
     * the wlr protocol is not exported by libwayland-client). Returns the
     * raw manager proxy for the injection harness.
     */
    public fun bindVirtualPointerManager(): MemorySegment? {
        registry
        if (!roundtrip()) return null
        val (name, advertised) = synchronized(advertisedGlobals) {
            advertisedGlobals["zwlr_virtual_pointer_manager_v1"] ?: return null
        }
        return bindWithInterface(
            name,
            org.graphiks.kffi.wayland.virtualPointerManagerInterfaceV1,
            minOf(advertised, 2),
            "zwlr_virtual_pointer_manager_v1",
        )
    }

    /**
     * Creates the virtual pointer attached to [seat] through [managerProxy];
     * attaching it grants the seat the pointer capability and the injected
     * events flow to every regular pointer listener.
     */
    public fun createVirtualPointer(managerProxy: MemorySegment, seat: WaylandSeat): MemorySegment? =
        org.graphiks.kffi.wayland.createVirtualPointer(managerProxy, seat.rawProxy)

    /** Injects one absolute pointer motion (centre of a 640x480 layout). */
    public fun injectPointerMotion(virtualPointer: MemorySegment, x: Double, y: Double) {
        org.graphiks.kffi.wayland.virtualPointerMotionAbsolute(virtualPointer, 0, x, y, 640.0, 480.0)
    }

    /** Injects one button event (BTN_LEFT=0x110). */
    public fun injectPointerButton(virtualPointer: MemorySegment, button: Int, state: Int) {
        org.graphiks.kffi.wayland.virtualPointerButton(virtualPointer, 0, button, state)
    }

    /** Terminates the injected pointer batch. */
    public fun injectPointerFrame(virtualPointer: MemorySegment) {
        org.graphiks.kffi.wayland.virtualPointerFrame(virtualPointer)
    }

    /** Injects one value120 scroll unit (0 = vertical axis). */
    public fun injectPointerAxisValue120(virtualPointer: MemorySegment, axis: Int, value120: Int) {
        org.graphiks.kffi.wayland.virtualPointerAxisValue120(virtualPointer, 0, axis, value120)
    }

    /**
     * Binds one advertised `wl_seat` global and wraps it in the managed
     * [WaylandSeat] facade; pointer/keyboard sub-objects are created lazily
     * when their listener is requested (the get_pointer/get_keyboard
     * requests go through the fixed-arity array marshal).
     */
    public fun bindSeat(name: Int, maxVersion: Int = 9): WaylandSeat? {
        // clamp to the advertised version: binding above it is a protocol error
        registry
        if (!roundtrip()) {
            throw WaylandWindowingException("wl_display roundtrip failed while resolving 'wl_seat'")
        }
        val advertised = synchronized(advertisedGlobals) { advertisedGlobals["wl_seat"]?.second } ?: return null
        val proxy = bindByGlobalName(name, "wl_seat", minOf(advertised, maxVersion)) ?: return null
        return WaylandSeat(proxy.proxy, managedArena, managedLock, ::requestSubObject)
    }

    /**
     * Issues one new_id request (get_pointer/get_keyboard) through the
     * fixed-arity array marshal: the array carries only the new_id slot,
     * which libwayland fills from the interface.
     */
    private fun requestSubObject(proxy: MemorySegment, opcode: Int, interfaceName: String): MemorySegment {
        val marshalArray = requireHandle(wlProxyMarshalArrayFlags)
        val interfacePointer = requireNotNull(interfacePointer(interfaceName)) {
            "required libwayland interface '$interfaceName' is unavailable"
        }
        val version = requireHandle(wlProxyGetVersion).invoke(proxy) as Int
        Arena.ofConfined().use { arena ->
            val args = arena.allocate(ValueLayout.ADDRESS, 1)
            return marshalArray.invoke(
                proxy, opcode, interfacePointer, version, 0, args,
            ) as MemorySegment
        }
    }

    /**
     * Binds one advertised `wl_output` global and wraps it in the managed
     * [WaylandOutput] facade (native listener installed lazily at the first
     * consumer). The global [name] comes from the registry globals listener.
     * The bind is clamped to the version advertised for this exact global.
     * Refreshing the registry performs a blocking roundtrip and dispatches pending events first.
     * Returns `null` when [name] is not currently tracked as a `wl_output` global.
     *
     * @throws WaylandWindowingException if the registry roundtrip fails.
     */
    public fun bindOutput(name: Int, maxVersion: Int = 4): WaylandOutput? {
        registry
        if (!roundtrip()) {
            throw WaylandWindowingException("wl_display roundtrip failed while resolving 'wl_output'")
        }
        val advertised = synchronized(advertisedGlobals) {
            advertisedGlobalsByName[name]?.takeIf { it.first == "wl_output" }?.second
        } ?: return null
        val proxy = bindByGlobalName(name, "wl_output", minOf(advertised, maxVersion)) ?: return null
        return WaylandOutput(proxy.proxy, managedArena, managedLock)
    }

    internal fun bindGlobal(interfaceName: String, maxVersion: Int): ManagedProxy? {
        // force the internal globals-tracking listener to install before any
        // event dispatch
        registry
        if (!roundtrip()) {
            throw WaylandWindowingException("wl_display roundtrip failed while resolving '$interfaceName'")
        }
        val (name, advertised) = synchronized(advertisedGlobals) { advertisedGlobals[interfaceName] }
            ?: return null
        return bindByGlobalName(name, interfaceName, minOf(advertised, maxVersion))
    }

    private fun bindWithInterface(
        name: Int,
        interfacePointer: MemorySegment,
        version: Int,
        interfaceName: String,
    ): MemorySegment? {
        val bind = requireHandle(wlProxyMarshalBind)
        Arena.ofConfined().use { temp ->
            val namePointer = temp.allocateFrom(interfaceName)
            val proxy = bind.invoke(
                registryProxy,
                WL_REGISTRY_BIND,
                interfacePointer,
                version,
                0,
                name,
                namePointer,
                version,
                MemorySegment.NULL,
            ) as MemorySegment
            return proxy.takeIf { it != MemorySegment.NULL }
        }
    }

    private fun bindByGlobalName(name: Int, interfaceName: String, version: Int): ManagedProxy? {
        val bind = requireHandle(wlProxyMarshalBind)
        val interfacePointer = requireNotNull(interfacePointer(interfaceName)) {
            "required libwayland interface '$interfaceName' is unavailable"
        }
        // the interface name string is consumed synchronously by the marshal:
        // a confined temp arena is enough
        Arena.ofConfined().use { temp ->
            val namePointer = temp.allocateFrom(interfaceName)
            val proxy = bind.invoke(
                registryProxy,
                WL_REGISTRY_BIND,
                interfacePointer,
                version,
                0,
                name,
                namePointer,
                version,
                MemorySegment.NULL,
            ) as MemorySegment
            if (proxy == MemorySegment.NULL) {
                return null
            }
            return ManagedProxy(proxy, version)
        }
    }

    private fun interfacePointer(name: String): MemorySegment? = when (name) {
        "wl_compositor" -> wlCompositorInterface
        "xdg_wm_base" -> xdg_wm_base_interface
        "zxdg_decoration_manager_v1" -> zxdg_decoration_manager_v1_interface
        WP_FRACTIONAL_SCALE_MANAGER_INTERFACE_NAME -> wp_fractional_scale_manager_v1_interface
        WP_VIEWPORTER_INTERFACE_NAME -> wp_viewporter_interface
        "wl_shm" -> wlShmInterface
        "wl_output" -> wlOutputInterface
        "wl_seat" -> wlSeatInterface
        "wl_pointer" -> wlPointerInterface
        "wl_keyboard" -> wlKeyboardInterface
        "wl_data_device_manager" -> wlDataDeviceManagerInterface
        "zwp_virtual_keyboard_manager_v1" -> virtualKeyboardManagerInterfaceV1
        else -> null
    }

    private fun createRegistryProxy(display: MemorySegment): MemorySegment {
        val marshalNewId = requireHandle(wlProxyMarshalNewId)
        val registryInterface = requireNotNull(wlRegistryInterface) {
            "required libwayland symbol 'wl_registry_interface' is unavailable"
        }
        val version = requireHandle(wlProxyGetVersion).invoke(display) as Int
        return marshalNewId.invoke(display, 1, registryInterface, version, 0, MemorySegment.NULL) as MemorySegment
    }

    /**
     * Address of the native `wl_display` pointer, for consumers that must hand
     * the display to external renderers (EGL/Vulkan platforms) alongside a
     * surface address. Valid until [close].
     */
    public val displayProxyAddress: Long
        get() = display.address()

    /** Managed entry point to this connection's `wl_registry`. */
    public val registry: WaylandRegistry by lazy {
        val managed = WaylandRegistry(registryProxy, arena, registryListeners, lock)
        managed.addGlobalsListener(
            onGlobal = { name, interfaceName, version ->
                synchronized(advertisedGlobals) {
                    advertisedGlobals[interfaceName] = name to version
                    advertisedGlobalsByName[name] = interfaceName to version
                }
            },
            onGlobalRemove = { name ->
                synchronized(advertisedGlobals) {
                    advertisedGlobalsByName.remove(name)
                }
            },
        )
        managed
    }

    /** Blocking roundtrip; `false` = a display error was observed. */
    public fun roundtrip(): Boolean = expectOk(wlDisplayRoundtrip)

    /** Dispatches already-received events; `false` = a display error was observed. */
    public fun dispatchPending(): Boolean = expectOk(wlDisplayDispatchPending)

    /**
     * `wl_display_prepare_read`: 0 = read prepared, -1 = queue not empty
     * (call [dispatchPending]) or a display error ([hasError]).
     */
    public fun prepareRead(): Int {
        if (closed.get()) {
            return -1
        }
        val handle = wlDisplayPrepareRead ?: return errorInt()
        val rc = handle.invoke(display) as Int
        if (rc == 0) {
            prepared.set(true)
        }
        return rc
    }

    /** Completes a prepared read; `false` = a display error was observed. */
    public fun readEvents(): Boolean {
        val ok = expectOk(wlDisplayReadEvents)
        prepared.set(false)
        return ok
    }

    /** Cancels a prepared read (stop path, application wake); idempotent. */
    public fun cancelRead() {
        if (prepared.compareAndSet(true, false)) {
            wlDisplayCancelRead?.let { handle -> handle.invoke(display) }
        }
    }

    /**
     * `wl_display_flush`: raw libwayland return code (0 = queue empty, 1 =
     * sent, -1 = error or EAGAIN — the caller then watches writability; a
     * failed flush does not raise [hasError], connection loss is observed by
     * the next primitive).
     */
    public fun flush(): Int {
        if (closed.get()) {
            return -1
        }
        val handle = wlDisplayFlush ?: return -1
        return handle.invoke(display) as Int
    }

    /** A read/dispatch/roundtrip primitive returned a display error. */
    public fun hasError(): Boolean = errorSeen.get()

    /**
     * Detail of the error [hasError] reported, for an explicit consumer call:
     * a [WaylandDisplayError.Protocol] error the compositor posted, or the
     * [WaylandDisplayError.Local] errno of the connection. Returns `null`
     * while the display is healthy, after [close], when a libwayland handle
     * is unavailable, when the detail cannot be read, or when [hasError]
     * was raised without libwayland recording an error (a primitive that
     * failed before reaching the library) — it never throws.
     * The borrowed interface name is decoded before the confined arena closes;
     * no native segment outlives the call.
     */
    public fun checkError(): WaylandDisplayError? {
        if (closed.get() || !errorSeen.get()) {
            return null
        }
        val getError = wlDisplayGetError ?: return null
        val getProtocolError = wlDisplayGetProtocolError ?: return null
        return try {
            val localCode = getError.invoke(display) as Int
            Arena.ofConfined().use { temp ->
                val interfacePointer = temp.allocate(ValueLayout.ADDRESS)
                val idSlot = temp.allocate(ValueLayout.JAVA_INT)
                val protocolCode = getProtocolError.invoke(display, interfacePointer, idSlot) as Int
                classifyError(
                    localCode = localCode,
                    protocolCode = protocolCode,
                    interfaceName = interfaceNameOf(interfacePointer),
                    objectId = idSlot.get(ValueLayout.JAVA_INT, 0).toUInt(),
                )
            }
        } catch (_: Throwable) {
            null
        }
    }

    internal val managedArena: Arena get() = arena
    internal val managedLock: Any get() = lock
    internal fun managedClosed(): Boolean = closed.get()

    /**
     * Tracks a buffer whose retirement is still waiting for its release.
     * Uses [managedLock] (reentrant, so safe to call with the lock already
     * held); only the pending-retire branch of [WaylandShmBuffer.retire]
     * registers a buffer — active non-retired buffers are never tracked.
     */
    internal fun trackRetiredBuffer(buffer: WaylandShmBuffer) {
        synchronized(lock) {
            retiredBuffers.add(buffer)
        }
    }

    /**
     * Reverse of [trackRetiredBuffer], called at every buffer destruction exit
     * (release resolution, forced [WaylandShmBuffer.close], or local-only
     * destruction after this client is closed).
     */
    internal fun untrackRetiredBuffer(buffer: WaylandShmBuffer) {
        synchronized(lock) {
            retiredBuffers.remove(buffer)
        }
    }

    /**
     * Whether managed facades may still marshal native destructor requests on
     * this connection. **Requires [managedLock] to be held by the caller** —
     * never read or write this outside that lock. It remains `true` while
     * [close] forces the pending retired buffers and the cached decoration,
     * fractional-scale, and viewporter managers, and becomes `false` only after
     * that work, before `cancelRead()`,
     * the disconnect and the arena close; a buffer closed or retired after
     * [close] has returned therefore cleans up locally without marshaling on
     * the disconnected proxy.
     */
    internal val nativeDestroyAllowed: Boolean
        get() = nativeDestroyAllowedFlag

    /** Creates a managed `wl_surface` bound to this connection's compositor. */
    public fun createSurface(): WaylandSurface = WindowingFactory.createSurface(this)

    /** Creates a managed `xdg_surface` role for [surface] through `xdg_wm_base`. */
    public fun createXdgSurface(surface: WaylandSurface): WaylandXdgSurface =
        WindowingFactory.createXdgSurface(this, surface)

    /** Creates a managed `xdg_toplevel` for [xdgSurface]. */
    public fun createToplevel(xdgSurface: WaylandXdgSurface): WaylandToplevel =
        WindowingFactory.createToplevel(this, xdgSurface)

    /**
     * Creates a managed `zxdg_toplevel_decoration_v1` for [toplevel] through
     * the client-cached `zxdg_decoration_manager_v1` (bound at v1 on first
     * use; the bind roundtrip precedes `get_toplevel_decoration`). Returns
     * `null` — with one warning per client — when the compositor does not
     * advertise the manager. No roundtrip follows the proxy creation: the
     * caller installs the configure listener immediately after this returns.
     */
    public fun createToplevelDecoration(toplevel: WaylandToplevel): WaylandToplevelDecoration? {
        val manager = synchronized(lock) {
            decorationManager ?: bindGlobal(XDG_DECORATION_MANAGER_INTERFACE_NAME, maxVersion = 1).also {
                decorationManager = it
            }
        }
        if (manager == null) {
            synchronized(lock) {
                if (!decorationUnavailableWarningPrinted) {
                    decorationUnavailableWarningPrinted = true
                    System.err.println("kffi: zxdg_decoration_manager_v1 is not advertised; SSD is unavailable")
                }
            }
            return null
        }
        val marshal = requireHandle(wlProxyMarshalArrayFlags)
        return Arena.ofConfined().use { temp ->
            val args = temp.allocate(ValueLayout.ADDRESS, 2)
            args.set(ValueLayout.ADDRESS, 0, MemorySegment.NULL) // new_id slot
            args.set(ValueLayout.ADDRESS, 8, toplevel.proxy)
            val proxy = marshal.invoke(
                manager.proxy,
                XDG_DECORATION_MANAGER_GET_TOPLEVEL_DECORATION,
                zxdg_toplevel_decoration_v1_interface,
                manager.version,
                0,
                args,
            ) as MemorySegment
            WaylandToplevelDecoration(managedArena, proxy, managedLock)
        }
    }

    /**
     * Creates a managed `wp_fractional_scale_v1` for [surface] through the
     * client-cached `wp_fractional_scale_manager_v1` (bound at v1 on first use;
     * the bind roundtrip precedes `get_fractional_scale`). Returns `null` — with
     * one warning per client — when the compositor does not advertise the
     * manager. A surface supports exactly one fractional scale object at a time:
     * any call while an object is still registered for the surface throws
     * [WaylandWindowingException] before any `get_fractional_scale` request is
     * marshaled — including a call racing a concurrent `close()`, which fails
     * until that close returns — so the compositor's `fractional_scale_exists`
     * protocol error never fires; once the previous `close()` has returned, a new
     * creation is permitted. No roundtrip follows the proxy creation: the caller
     * installs the preferred-scale listener immediately after this returns. Close
     * the fractional scale before its surface, and the surface before the client.
     */
    public fun createFractionalScale(surface: WaylandSurface): WaylandFractionalScale? {
        // client-close guard: fail locally before any manager resolution or wire request
        if (managedClosed()) {
            throw WaylandWindowingException("client is closed")
        }
        synchronized(lock) {
            if (liveFractionalScales.containsKey(surface)) {
                throw WaylandWindowingException(
                    "surface already has a fractional scale object; close it before creating a new one",
                )
            }
            val manager = fractionalScaleManager.resolve()
            if (manager == null) {
                return null
            }
            val marshal = requireHandle(wlProxyMarshalArrayFlags)
            return Arena.ofConfined().use { temp ->
                val args = temp.allocate(ValueLayout.ADDRESS, 2)
                args.set(ValueLayout.ADDRESS, 0, MemorySegment.NULL) // new_id slot, filled from the interface
                args.set(ValueLayout.ADDRESS, 8, surface.proxy)
                val proxy = marshal.invoke(
                    manager.proxy,
                    WP_FRACTIONAL_SCALE_MANAGER_GET_FRACTIONAL_SCALE,
                    wp_fractional_scale_v1_interface,
                    manager.version,
                    0,
                    args,
                ) as MemorySegment
                val scale = WaylandFractionalScale(this, surface, managedArena, proxy, managedLock)
                liveFractionalScales[surface] = scale
                scale
            }
        }
    }

    /**
     * Creates a managed `wp_viewport` for [surface] through the client-cached
     * `wp_viewporter` (bound at v1 on first use; the bind roundtrip precedes
     * `get_viewport`). Returns `null` — with one warning per client — when the
     * compositor does not advertise the manager. A surface supports exactly one
     * live viewport object: while any registry entry is present — including
     * during a concurrent close, before its untrack completes — a second call
     * throws [WaylandWindowingException] before any `get_viewport` request is
     * marshaled, so the compositor's `viewport_exists` protocol error never
     * fires; once the previous object is closed and untracked, a new creation is
     * permitted. No roundtrip follows the proxy creation. Close the viewport
     * before its surface, and the surface before the client.
     */
    public fun createViewport(surface: WaylandSurface): WaylandViewport? {
        if (managedClosed()) {
            throw WaylandWindowingException("client is closed")
        }
        synchronized(lock) {
            if (liveViewports.containsKey(surface)) {
                throw WaylandWindowingException(
                    "surface already has a live viewport object; close it before creating a new one",
                )
            }
            val manager = viewporterManager.resolve()
            if (manager == null) {
                return null
            }
            val marshal = requireHandle(wlProxyMarshalArrayFlags)
            return Arena.ofConfined().use { temp ->
                val args = temp.allocate(ValueLayout.ADDRESS, 2)
                args.set(ValueLayout.ADDRESS, 0, MemorySegment.NULL) // new_id slot, filled from the interface
                args.set(ValueLayout.ADDRESS, 8, surface.proxy)
                val proxy = marshal.invoke(
                    manager.proxy,
                    WP_VIEWPORTER_GET_VIEWPORT,
                    wp_viewport_interface,
                    manager.version,
                    0,
                    args,
                ) as MemorySegment
                val viewport = WaylandViewport(this, surface, proxy, manager.version, managedLock)
                liveViewports[surface] = viewport
                viewport
            }
        }
    }

    /** Removes [viewport] from the per-surface registry if it is still the registered object (compare-and-remove). */
    internal fun untrackViewport(surface: WaylandSurface, viewport: WaylandViewport) {
        synchronized(lock) {
            liveViewports.remove(surface, viewport)
        }
    }

    /** Removes [scale] from the per-surface registry if it is still the registered object (compare-and-remove). */
    internal fun untrackFractionalScale(surface: WaylandSurface, scale: WaylandFractionalScale) {
        synchronized(lock) {
            liveFractionalScales.remove(surface, scale)
        }
    }

    /** Creates a managed shm-backed ARGB8888 buffer of [width] × [height]. */
    public fun createShmBuffer(width: Int, height: Int): WaylandShmBuffer =
        ShmFactory.createShmBuffer(this, width, height)

    /**
     * Blocking poll over the display fd (plus `POLLOUT` when [watchWrite]) and
     * the consumer-provided wake fd (e.g. `PosixWakeup` from `kffi-posix`). KFFI
     * builds the `struct pollfd` array; the timeout is infinite; `EINTR` comes
     * back as [WaylandPollOutcome.Interrupted] without consuming the prepared
     * read.
     */
    public fun pollForEvents(wakeFd: Int, watchWrite: Boolean): WaylandPollOutcome {
        if (closed.get() || wakeFd < 0) {
            return WaylandPollOutcome.Failed
        }
        val arena = Arena.ofConfined()
        try {
            val descriptors = PollFd.allocate(arena, 2)
            val displayEvents: Short =
                if (watchWrite) (PollFd.POLLIN + PollFd.POLLWRNORM).toShort() else PollFd.POLLIN
            PollFd.set(descriptors, 0, fileDescriptor, displayEvents)
            PollFd.set(descriptors, 1, wakeFd, PollFd.POLLIN)
            val result = invokeNativePoll(descriptors, 2, -1)
            if (result.value < 0) {
                return if (result.errno == LinuxErrno.EINTR) {
                    WaylandPollOutcome.Interrupted
                } else {
                    WaylandPollOutcome.Failed
                }
            }
            // A hung-up or erroneous display is terminal: treating HUP as a
            // plain readable event leaves a session spinning forever against
            // a dead peer (EOF is not surfaced by wl_display_read_events).
            val displayRevents = PollFd.revents(descriptors, 0)
            val terminalEvents = PollFd.POLLERR.toInt() or
                PollFd.POLLHUP.toInt() or
                PollFd.POLLNVAL.toInt()
            if (displayRevents.toInt() and terminalEvents != 0) {
                return WaylandPollOutcome.Failed
            }
            val displayReady = displayRevents != 0.toShort()
            val wakeReady = PollFd.revents(descriptors, 1) != 0.toShort()
            return when {
                wakeReady -> WaylandPollOutcome.WakeOnly
                displayReady -> WaylandPollOutcome.DisplayReady
                else -> WaylandPollOutcome.Interrupted
            }
        } catch (_: Throwable) {
            return WaylandPollOutcome.Failed
        } finally {
            arena.close()
        }
    }

    /**
     * Idempotent close: listener quiescence, then — still under the managed
     * lock — forced destruction of every pending retired buffer and of the
     * cached decoration, fractional-scale, and viewporter managers while native destruction is allowed, then
     * `cancelRead()`, the disconnect and the arena close. Active non-retired
     * buffers remain the consumer's responsibility; once this call returns,
     * retiring or closing a buffer cleans up locally only.
     */
    override fun close() {
        if (!closed.compareAndSet(false, true)) {
            return
        }
        synchronized(lock) {
            registryListeners.forEach(WaylandRegistryListener::revoke)
            // Iterate a copy: each buffer close() untracks itself from the
            // original set under this same reentrant lock.
            retiredBuffers.toList().forEach { buffer -> buffer.close() }
            decorationManager?.let { manager ->
                WaylandProxyLifecycle.destroy(manager.proxy, XDG_DECORATION_MANAGER_DESTROY)
            }
            decorationManager = null
            fractionalScaleManager.destroyCached { manager ->
                WaylandProxyLifecycle.destroy(manager.proxy, WP_FRACTIONAL_SCALE_MANAGER_DESTROY)
            }
            viewporterManager.destroyCached { manager ->
                WaylandProxyLifecycle.destroy(manager.proxy, WP_VIEWPORTER_DESTROY)
            }
            // Only now — after the pending buffers and the cached decoration,
            // fractional-scale, and viewporter managers are destroyed — may native
            // destruction be disallowed.
            nativeDestroyAllowedFlag = false
        }
        cancelRead()
        runCatching { wlDisplayDisconnect?.invoke(display) }
        arena.close()
    }

    public companion object {
        /**
         * Connects by socket name (`null` = libwayland default; an absolute
         * path is accepted). Returns `null` when the library is unavailable
         * or the compositor refuses the connection.
         */
        public fun connect(socketName: String? = null): WaylandClient? {
            val arena = Arena.ofShared()
            try {
                val connectHandle = wlDisplayConnect ?: return disposed(arena)
                val namePointer = socketName?.let { arena.allocateFrom(it) } ?: MemorySegment.NULL
                val display = connectHandle.invoke(namePointer) as MemorySegment
                if (display == MemorySegment.NULL) {
                    return disposed(arena)
                }
                val fd = (wlDisplayGetFd ?: return disposed(arena)).invoke(display) as Int
                return WaylandClient(display, arena, fd)
            } catch (_: Throwable) {
                return disposed(arena)
            }
        }

        private fun disposed(arena: Arena): WaylandClient? {
            arena.close()
            return null
        }
    }

    private fun expectOk(handle: MethodHandle?): Boolean {
        val resolved = handle ?: return error()
        return try {
            val rc = resolved.invoke(display) as Int
            if (rc < 0) error() else true
        } catch (_: Throwable) {
            error()
        }
    }

    private fun error(): Boolean {
        errorSeen.set(true)
        return false
    }

    private fun errorInt(): Int {
        errorSeen.set(true)
        return -1
    }

    private fun requireHandle(handle: MethodHandle?): MethodHandle =
        requireNotNull(handle) { "required libwayland symbol is unavailable" }

    /**
     * Decodes a `const struct wl_interface **` out-parameter that
     * [checkError] allocated: the interface's `name`, or `null` when
     * libwayland stored no interface. Read inside the caller's confined arena.
     */
    private fun interfaceNameOf(interfacePointer: MemorySegment): String? {
        val descriptor = interfacePointer.get(ValueLayout.ADDRESS, 0)
        if (descriptor == MemorySegment.NULL) {
            return null
        }
        // struct wl_interface { const char *name; ... }
        val name = descriptor.reinterpret(ValueLayout.ADDRESS.byteSize()).get(ValueLayout.ADDRESS, 0)
        return if (name == MemorySegment.NULL) null else name.reinterpret(256).getString(0)
    }
}

/**
 * Detail of the last display error, reported by [WaylandClient.checkError]
 * once [WaylandClient.hasError] turned `true`. Every string is a copy: no
 * native segment outlives the call.
 */
public sealed class WaylandDisplayError {
    /**
     * A local failure of the connection, as an errno (`EPIPE` when the
     * compositor hung up, `EBADF`, `ENOMEM`...). libwayland reports a
     * display-object protocol error as `EINVAL` or `EFAULT` as well;
     * [WaylandClient.checkError] tells those apart through the recorded
     * interface, so a `Local` with either code is a connection failure.
     */
    public data class Local(public val code: Int) : WaylandDisplayError()

    /**
     * A `wl_display.error` the compositor posted: the protocol [code] (it
     * compares to the error enum of [interfaceName]) on the object with the
     * wire id [objectId] — the `object_id` of the `wl_display.error` event
     * (libwayland's `protocol_error.id`), the object the error was posted
     * on; `0` for an object unknown to the client. For an error posted on
     * the display itself, [interfaceName] is `wl_display` and [code] a
     * `WL_DISPLAY_ERROR_*` value (`invalid_object` for a request on an
     * object the compositor no longer knows is 0). libwayland-client hands
     * the compositor's text to its log handler only, so [message] is `null`.
     */
    public data class Protocol(
        public val code: Int,
        public val interfaceName: String?,
        public val objectId: UInt,
        public val message: String?,
    ) : WaylandDisplayError()
}

/** Linux `EPROTO`: the errno libwayland keeps for a protocol error. */
private const val EPROTO: Int = 71

/**
 * Classifies what libwayland recorded for a failed display into the detail
 * [WaylandClient.checkError] reports.
 *
 * `wl_display_get_protocol_error` returns the recorded code, interface and
 * object id unconditionally: all zero until the compositor's error has been
 * read, never reset afterwards. For an error on any object but the display,
 * libwayland keeps `EPROTO`; for one posted on the display itself it maps the
 * code to an errno (`invalid_object`/`invalid_method` → `EINVAL`,
 * `no_memory` → `ENOMEM`, `implementation` → `EPROTO`, anything else →
 * `EFAULT`), and `invalid_object` — the compositor's answer to a request on
 * an object it no longer knows — is code 0. So neither the errno nor the code
 * alone tells a compositor error from a local failure: a recorded interface or
 * code does; failing both, `EPROTO` with nothing recorded can only be an error
 * on an object the client no longer knows.
 *
 * When `wl_display_get_error` is 0 as well, libwayland recorded no error at
 * all: [WaylandClient.hasError] was raised by a primitive that failed before
 * reaching the library (an unavailable handle, a downcall that threw), and
 * there is no detail to report — `null`.
 */
internal fun classifyError(
    localCode: Int,
    protocolCode: Int,
    interfaceName: String?,
    objectId: UInt,
): WaylandDisplayError? {
    // Nothing recorded: hasError() was raised by a primitive that never
    // reached libwayland (an unavailable handle, a downcall that threw).
    if (localCode == 0 && protocolCode == 0 && interfaceName == null) {
        return null
    }
    return if (interfaceName != null || protocolCode != 0 || localCode == EPROTO) {
        WaylandDisplayError.Protocol(
            code = protocolCode,
            interfaceName = interfaceName,
            objectId = objectId,
            message = null,
        )
    } else {
        WaylandDisplayError.Local(localCode)
    }
}

/**
 * Managed `wl_registry` listener: a revocable owner. Once [revoke] returns
 * `true`, no consumer lambda is invoked again; payloads (the interface string)
 * are copied before the upcall returns; Kotlin exceptions thrown by the
 * lambdas are isolated and routed to the reporter supplied at installation,
 * never unwound across the native upcall.
 */
public class WaylandRegistryListener internal constructor(
    private val revoked: AtomicBoolean,
) : AutoCloseable {

    public fun revoke(): Boolean = revoked.compareAndSet(false, true)

    public fun isActive(): Boolean = !revoked.get()

    override fun close() {
        revoke()
    }
}

/** Managed facade over a [WaylandClient]'s `wl_registry`. */
public class WaylandRegistry internal constructor(
    private val registryProxy: MemorySegment,
    private val arena: Arena,
    private val listeners: MutableList<WaylandRegistryListener>,
    private val lock: Any,
) {

    private val nativeInstalled = AtomicBoolean(false)
    private val consumers = ArrayList<GlobalConsumer>()

    /**
     * Installs a revocable globals listener. `wl_proxy_add_listener` replaces
     * (and fails on re-add for some compositors), so exactly one native
     * listener is installed per registry and fanned out to every consumer.
     * The arena and stubs belong to the client and live until
     * [WaylandClient.close].
     */
    public fun addGlobalsListener(
        onGlobal: (name: Int, interfaceName: String, version: Int) -> Unit,
        onGlobalRemove: (name: Int) -> Unit = {},
        onFailure: (Throwable) -> Unit = {},
    ): WaylandRegistryListener {
        val revoked = AtomicBoolean(false)
        val listener = WaylandRegistryListener(revoked)
        synchronized(lock) {
            if (nativeInstalled.compareAndSet(false, true)) {
                installNativeDispatcher()
            }
            consumers.add(GlobalConsumer(onGlobal, onGlobalRemove, onFailure, revoked))
            listeners.add(listener)
        }
        return listener
    }

    private fun installNativeDispatcher() {
        val dispatcher = object : Any() {
            fun globalUpcall(
                @Suppress("UNUSED_PARAMETER") data: MemorySegment,
                @Suppress("UNUSED_PARAMETER") registry: MemorySegment,
                name: Int,
                interfaceName: MemorySegment,
                version: Int,
            ) {
                // copy immediately: the C string is only valid inside the upcall
                val copied = interfaceName.reinterpret(512).getString(0)
                snapshotConsumers().forEach { it.deliverGlobal(name, copied, version) }
            }

            fun globalRemoveUpcall(
                @Suppress("UNUSED_PARAMETER") data: MemorySegment,
                @Suppress("UNUSED_PARAMETER") registry: MemorySegment,
                name: Int,
            ) {
                snapshotConsumers().forEach { it.deliverRemove(name) }
            }
        }
        val globalStub = upcallStub(
            dispatcher,
            "globalUpcall",
            FunctionDescriptor.ofVoid(
                ValueLayout.ADDRESS, ValueLayout.ADDRESS,
                ValueLayout.JAVA_INT, ValueLayout.ADDRESS, ValueLayout.JAVA_INT,
            ),
        )
        val removeStub = upcallStub(
            dispatcher,
            "globalRemoveUpcall",
            FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT),
        )
        val pointerSize = ValueLayout.ADDRESS.byteSize()
        val listenerStruct = arena.allocate(pointerSize * 2L, ValueLayout.ADDRESS.byteAlignment())
        listenerStruct.set(ValueLayout.ADDRESS, 0, globalStub)
        listenerStruct.set(ValueLayout.ADDRESS, pointerSize.toLong(), removeStub)
        // `wl_registry_add_listener` is a static inline helper: go through the
        // real `wl_proxy_add_listener` symbol.
        val addHandle = requireHandle(wlProxyAddListener)
        val rc = addHandle.invoke(registryProxy, listenerStruct, MemorySegment.NULL) as Int
        check(rc == 0) { "wl_registry_add_listener failed with rc=$rc" }
    }

    private fun snapshotConsumers(): List<GlobalConsumer> = synchronized(lock) {
        consumers.filter { !it.revoked.get() }
    }

    private fun upcallStub(
        sink: Any,
        method: String,
        descriptor: FunctionDescriptor,
    ): MemorySegment {
        val parameterTypes = descriptor.argumentLayouts().map { layout -> (layout as ValueLayout).carrier() }
        val target = MethodHandles.lookup()
            .findVirtual(sink.javaClass, method, MethodType.methodType(Void.TYPE, parameterTypes))
            .bindTo(sink)
        return Linker.nativeLinker().upcallStub(target, descriptor, arena)
    }

    private fun requireHandle(handle: MethodHandle?): MethodHandle =
        requireNotNull(handle) { "required libwayland symbol is unavailable" }

    internal class GlobalConsumer(
        private val onGlobal: (name: Int, interfaceName: String, version: Int) -> Unit,
        private val onGlobalRemove: (name: Int) -> Unit,
        private val onFailure: (Throwable) -> Unit,
        internal val revoked: AtomicBoolean,
    ) {
        fun deliverGlobal(name: Int, interfaceName: String, version: Int) {
            try {
                onGlobal(name, interfaceName, version)
            } catch (throwable: Throwable) {
                runCatching { onFailure(throwable) }
            }
        }

        fun deliverRemove(name: Int) {
            try {
                onGlobalRemove(name)
            } catch (throwable: Throwable) {
                runCatching { onFailure(throwable) }
            }
        }
    }
}
