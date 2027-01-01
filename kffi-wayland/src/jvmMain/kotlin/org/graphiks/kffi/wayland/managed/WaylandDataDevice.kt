package org.graphiks.kffi.wayland.managed

import org.graphiks.kffi.wayland.O_CLOEXEC
import org.graphiks.kffi.wayland.WL_DATA_OFFER_ACCEPT
import org.graphiks.kffi.wayland.WL_DATA_OFFER_DESTROY
import org.graphiks.kffi.wayland.WL_DATA_OFFER_FINISH
import org.graphiks.kffi.wayland.WL_DATA_OFFER_RECEIVE
import org.graphiks.kffi.wayland.WL_DATA_DEVICE_RELEASE
import org.graphiks.kffi.wayland.nativeClose
import org.graphiks.kffi.wayland.nativePipe2

import java.lang.foreign.Arena
import java.lang.foreign.FunctionDescriptor
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.lang.invoke.MethodHandle
import java.lang.invoke.MethodHandles
import java.lang.invoke.MethodType
import java.util.concurrent.atomic.AtomicBoolean

/** One wl_data_device lifecycle event with its offer proxy (0 when none). */
public class WaylandDataDeviceEvent public constructor(
    public val kind: Kind,
    public val serial: Int,
    public val surfaceAddress: Long,
    public val x: Double,
    public val y: Double,
    public val offerProxy: MemorySegment,
    public val offerProxyAddress: Long,
) {
    public enum class Kind { DataOffer, Enter, Leave, Motion, Drop, Selection }
}

/** One wl_data_offer event: a MIME type announce or an action change. */
public class WaylandDataOfferEvent public constructor(
    public val kind: Kind,
    public val mime: String?,
    public val sourceActions: Int,
    public val action: Int,
) {
    public enum class Kind { Offer, SourceActions, Action }
}

/** Revocable handle for one registered device/offer consumer. */
public class WaylandDataListener internal constructor(
    private val revoked: AtomicBoolean,
) {
    public fun revoke(): Boolean = revoked.compareAndSet(false, true)
    public fun isActive(): Boolean = !revoked.get()
}

/** Managed facade over one `wl_data_offer`. */
public class WaylandDataOffer internal constructor(
    internal val proxy: MemorySegment,
    private val arena: Arena,
    private val lock: Any,
) : AutoCloseable {

    private val closed = AtomicBoolean(false)
    private val consumers = ArrayList<(WaylandDataOfferEvent) -> Unit>()
    private var installed = false

    public fun addListener(
        onEvent: (WaylandDataOfferEvent) -> Unit,
    ): WaylandDataListener {
        val revoked = AtomicBoolean(false)
        synchronized(lock) {
            if (!installed) {
                installed = true
                installListener()
            }
            consumers.add { event -> if (!revoked.get()) onEvent(event) }
        }
        return WaylandDataListener(revoked)
    }

    /** `accept(serial, mime)` — null mime refuses the offer. */
    public fun accept(serial: Int, mime: String?) {
        val handle = DataAccess.stringNullableHandle() ?: return
        Arena.ofConfined().use { temp ->
            val mimePointer = mime?.let { temp.allocateFrom(it) } ?: MemorySegment.NULL
            handle.invoke(proxy, WL_DATA_OFFER_ACCEPT, MemorySegment.NULL, 1, 0, serial, mimePointer) as Int
        }
    }

    /**
     * `receive(mime)` — the real Wayland path: a `pipe2` pair, the
     * `wl_data_offer.receive(mime, writeFd)` request through the generic
     * marshal, then the client's `writeFd` closed right away (libwayland
     * duplicates the fd into the request and closes the duplicate once sent,
     * so the caller's read end reaches EOF once the compositor is done).
     * Returns the read fd OWNED by the caller, who reads it to EOF then
     * closes it; `-1` when a native handle is missing (one warning per
     * process), the pipe cannot be created, or the request cannot be sent
     * (a closed client) — in which case both pipe ends are released.
     */
    public fun receive(mime: String): Int {
        val marshal = DataAccess.receiveMarshalHandle()
        val pipe = nativePipe2
        val close = nativeClose
        if (marshal == null || pipe == null || close == null) {
            if (receiveUnavailableWarning.compareAndSet(false, true)) {
                System.err.println("kffi: wl_data_offer receive unavailable")
            }
            return -1
        }
        Arena.ofConfined().use { temp ->
            val fds = temp.allocate(ValueLayout.JAVA_INT, 2)
            val pipeRc = pipe.invoke(fds, O_CLOEXEC) as Int
            if (pipeRc != 0) {
                return -1
            }
            val readFd = fds.get(ValueLayout.JAVA_INT, 0)
            val writeFd = fds.get(ValueLayout.JAVA_INT, 4)
            try {
                val mimePointer = temp.allocateFrom(mime)
                marshal.invoke(proxy, WL_DATA_OFFER_RECEIVE, MemorySegment.NULL, 1, 0, mimePointer, writeFd)
            } catch (_: Throwable) {
                // The request never left (a closed client's dead segment): the
                // pipe is ours alone, so give both ends back and degrade.
                close.invoke(readFd)
                close.invoke(writeFd)
                return -1
            }
            close.invoke(writeFd)
            return readFd
        }
    }

    /** `finish` (v3) — terminalises an accepted drop. */
    public fun finish() {
        val handle = DataAccess.voidHandle() ?: return
        handle.invoke(proxy, WL_DATA_OFFER_FINISH, MemorySegment.NULL, 1, 0)
    }

    /** `destroy`; idempotent. */
    override fun close() {
        if (!closed.compareAndSet(false, true)) return
        synchronized(lock) { consumers.clear() }
        WaylandProxyLifecycle.destroy(proxy, WL_DATA_OFFER_DESTROY)
    }

    private fun deliver(event: WaylandDataOfferEvent) {
        synchronized(lock) { ArrayList(consumers) }.forEach { it(event) }
    }

    private fun installListener() {
        val dispatcher = object : Any() {
            fun offerUpcall(data: MemorySegment, p: MemorySegment, mime: MemorySegment) {
                val copied = if (mime.address() == 0L) null else mime.reinterpret(1024).getString(0)
                deliver(WaylandDataOfferEvent(WaylandDataOfferEvent.Kind.Offer, copied, 0, 0))
            }

            fun sourceActionsUpcall(data: MemorySegment, p: MemorySegment, actions: Int) {
                deliver(WaylandDataOfferEvent(WaylandDataOfferEvent.Kind.SourceActions, null, actions, 0))
            }

            fun actionUpcall(data: MemorySegment, p: MemorySegment, action: Int) {
                deliver(WaylandDataOfferEvent(WaylandDataOfferEvent.Kind.Action, null, 0, action))
            }
        }

        fun stub(method: String, descriptor: FunctionDescriptor): MemorySegment {
            val parameterTypes = descriptor.argumentLayouts().map { layout -> (layout as ValueLayout).carrier() }
            val target = MethodHandles.lookup()
                .findVirtual(dispatcher.javaClass, method, MethodType.methodType(Void.TYPE, parameterTypes))
                .bindTo(dispatcher)
            return java.lang.foreign.Linker.nativeLinker().upcallStub(target, descriptor, arena)
        }

        val pointerSize = ValueLayout.ADDRESS.byteSize()
        val struct = arena.allocate(pointerSize * 3L, ValueLayout.ADDRESS.byteAlignment())
        struct.set(ValueLayout.ADDRESS, 0 * pointerSize, stub("offerUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS)))
        struct.set(ValueLayout.ADDRESS, 1 * pointerSize, stub("sourceActionsUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT)))
        struct.set(ValueLayout.ADDRESS, 2 * pointerSize, stub("actionUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT)))

        val add = DataAccess.proxyAddListener()
        val rc = add.invoke(proxy, struct, MemorySegment.NULL) as Int
        check(rc == 0) { "wl_data_offer listener installation failed with rc=$rc" }
    }

    private companion object {
        /** A missing native handle never comes back: warn once per process. */
        val receiveUnavailableWarning = AtomicBoolean(false)
    }
}

/** Managed facade over one `wl_data_device` bound to a seat. */
public class WaylandDataDevice internal constructor(
    internal val proxy: MemorySegment,
    private val arena: Arena,
    private val lock: Any,
) : AutoCloseable {

    private val closed = AtomicBoolean(false)
    private val consumers = ArrayList<(WaylandDataDeviceEvent) -> Unit>()
    private var installed = false

    public fun addListener(
        onEvent: (WaylandDataDeviceEvent) -> Unit,
    ): WaylandDataListener {
        val revoked = AtomicBoolean(false)
        synchronized(lock) {
            if (!installed) {
                installed = true
                installListener()
            }
            consumers.add { event -> if (!revoked.get()) onEvent(event) }
        }
        return WaylandDataListener(revoked)
    }

    /**
     * The managed [WaylandDataOffer] carried by [event]: the public bridge
     * to `receive`/`accept`/`finish` for a `DataOffer`, `Enter` or
     * `Selection` event. Every call for the same offer returns a new facade
     * over the same client-owned proxy; the proxy lives until the offer is
     * closed or the client disconnects.
     *
     * @throws IllegalArgumentException if the event carries no offer — `Leave`,
     * `Motion`, `Drop` and the `Selection(nil)` of an empty clipboard, where
     * [WaylandDataDeviceEvent.offerProxyAddress] is 0: the first request on a
     * facade over a null proxy would crash the process instead of failing.
     */
    public fun offerFor(event: WaylandDataDeviceEvent): WaylandDataOffer {
        require(event.offerProxyAddress != 0L) { "event carries no wl_data_offer" }
        return WaylandDataOffer(event.offerProxy, arena, lock)
    }

    private fun deliver(event: WaylandDataDeviceEvent) {
        synchronized(lock) { ArrayList(consumers) }.forEach { it(event) }
    }

    private fun installListener() {
        val dispatcher = object : Any() {
            fun dataOfferUpcall(data: MemorySegment, p: MemorySegment, offer: MemorySegment) {
                deliver(WaylandDataDeviceEvent(WaylandDataDeviceEvent.Kind.DataOffer, 0, 0L, 0.0, 0.0, offer, offer.address()))
            }

            fun enterUpcall(data: MemorySegment, p: MemorySegment, serial: Int, surface: MemorySegment, xFixed: Int, yFixed: Int, offer: MemorySegment) {
                deliver(
                    WaylandDataDeviceEvent(
                        WaylandDataDeviceEvent.Kind.Enter, serial, surface.address(),
                        xFixed / 256.0, yFixed / 256.0, offer, offer.address(),
                    ),
                )
            }

            fun leaveUpcall(data: MemorySegment, p: MemorySegment) {
                deliver(WaylandDataDeviceEvent(WaylandDataDeviceEvent.Kind.Leave, 0, 0L, 0.0, 0.0, MemorySegment.NULL, 0L))
            }

            fun motionUpcall(data: MemorySegment, p: MemorySegment, time: Int, xFixed: Int, yFixed: Int) {
                deliver(WaylandDataDeviceEvent(WaylandDataDeviceEvent.Kind.Motion, 0, 0L, xFixed / 256.0, yFixed / 256.0, MemorySegment.NULL, 0L))
            }

            fun dropUpcall(data: MemorySegment, p: MemorySegment) {
                deliver(WaylandDataDeviceEvent(WaylandDataDeviceEvent.Kind.Drop, 0, 0L, 0.0, 0.0, MemorySegment.NULL, 0L))
            }

            fun selectionUpcall(data: MemorySegment, p: MemorySegment, offer: MemorySegment) {
                deliver(WaylandDataDeviceEvent(WaylandDataDeviceEvent.Kind.Selection, 0, 0L, 0.0, 0.0, offer, offer.address()))
            }
        }

        fun stub(method: String, descriptor: FunctionDescriptor): MemorySegment {
            val parameterTypes = descriptor.argumentLayouts().map { layout -> (layout as ValueLayout).carrier() }
            val target = MethodHandles.lookup()
                .findVirtual(dispatcher.javaClass, method, MethodType.methodType(Void.TYPE, parameterTypes))
                .bindTo(dispatcher)
            return java.lang.foreign.Linker.nativeLinker().upcallStub(target, descriptor, arena)
        }

        val pointerSize = ValueLayout.ADDRESS.byteSize()
        val struct = arena.allocate(pointerSize * 6L, ValueLayout.ADDRESS.byteAlignment())
        struct.set(ValueLayout.ADDRESS, 0 * pointerSize, stub("dataOfferUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS)))
        struct.set(ValueLayout.ADDRESS, 1 * pointerSize, stub("enterUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT, ValueLayout.ADDRESS, ValueLayout.JAVA_INT, ValueLayout.JAVA_INT, ValueLayout.ADDRESS)))
        struct.set(ValueLayout.ADDRESS, 2 * pointerSize, stub("leaveUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS)))
        struct.set(ValueLayout.ADDRESS, 3 * pointerSize, stub("motionUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT, ValueLayout.JAVA_INT, ValueLayout.JAVA_INT)))
        struct.set(ValueLayout.ADDRESS, 4 * pointerSize, stub("dropUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS)))
        struct.set(ValueLayout.ADDRESS, 5 * pointerSize, stub("selectionUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS)))

        val add = DataAccess.proxyAddListener()
        val rc = add.invoke(proxy, struct, MemorySegment.NULL) as Int
        check(rc == 0) { "wl_data_device listener installation failed with rc=$rc" }
    }

    /** `release` (v2); idempotent. */
    override fun close() {
        if (!closed.compareAndSet(false, true)) return
        synchronized(lock) { consumers.clear() }
        WaylandProxyLifecycle.destroy(proxy, WL_DATA_DEVICE_RELEASE, sinceVersion = 2)
    }
}

/** Bridge to the generated handles. */
internal object DataAccess {
    fun proxyAddListener(): MethodHandle =
        org.graphiks.kffi.wayland.wlProxyAddListener
            ?: error("required libwayland symbol 'wl_proxy_add_listener' is unavailable")

    fun voidHandle(): java.lang.invoke.MethodHandle? =
        org.graphiks.kffi.wayland.wlProxyMarshalFlagsVoid

    fun receiveMarshalHandle(): java.lang.invoke.MethodHandle? =
        org.graphiks.kffi.wayland.wlDataOfferReceive

    fun stringNullableHandle(): java.lang.invoke.MethodHandle? =
        org.graphiks.kffi.wayland.wlProxyMarshalFlagsUintString
}
