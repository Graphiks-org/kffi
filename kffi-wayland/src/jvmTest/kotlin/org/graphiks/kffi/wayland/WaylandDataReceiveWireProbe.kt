package org.graphiks.kffi.wayland

import java.lang.foreign.Arena
import java.lang.foreign.FunctionDescriptor
import java.lang.foreign.Linker
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.lang.invoke.MethodHandle
import java.lang.invoke.MethodHandles
import java.lang.invoke.MethodType
import java.io.ByteArrayOutputStream
import java.util.Collections
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicReference
import org.graphiks.kffi.wayland.managed.WaylandClient
import org.graphiks.kffi.wayland.managed.WaylandDataDeviceEvent
import org.graphiks.kffi.wayland.managed.WaylandDisplayError
import org.graphiks.kffi.wayland.managed.WaylandKeyboardEvent
import org.graphiks.kffi.wayland.managed.WaylandSeatCapabilities
import org.graphiks.kffi.wayland.managed.WaylandXdgSurface
import org.graphiks.kffi.wayland.managed.WaylandSurface
import org.graphiks.kffi.wayland.managed.WaylandToplevel
import org.graphiks.kffi.wayland.managed.proxyClassName
import org.graphiks.kffi.wayland.managed.proxyObjectId

/**
 * Child-process driver whose libwayland wire log is asserted by
 * [WaylandDataReceiveIntegrationTest]. The parent starts this main with
 * `WAYLAND_DEBUG=1` and `redirectErrorStream(true)`, so native wire lines and
 * flushed `PHASE` markers share one ordered log.
 *
 * The `data-offer-receive` sequence owns both ends of the clipboard handshake:
 * a `wl_data_source` whose `send` upcall writes a known payload into the fd the
 * compositor forwards, and the `wl_data_device` that receives the resulting
 * selection and reads it back through `WaylandDataOffer.receive`.
 *
 * The `display-*` sequences cover `WaylandClient.checkError` on a healthy
 * display, on a compositor-posted protocol error and on a local socket
 * failure; `display-diagnostics` also covers the proxy introspection
 * (`proxyObjectId`/`proxyClassName`) on the seat it binds.
 */
public object WaylandDataReceiveWireProbe {

    private const val MIME = "text/plain"
    private const val PAYLOAD = "clipboard-payload"
    private const val DEADLINE_NANOS = 10_000_000_000L

    /**
     * What sway 1.9 posts for a `wl_registry.bind` on a name it never
     * advertised: `wl_registry.error.invalid_object`, a code of 0.
     */
    private const val SWAY_UNADVERTISED_BIND_ERROR = 0

    /** Linux `EBADF`: a send on a closed socket descriptor. */
    private const val EBADF = 9

    /** A `wl_registry` global name no compositor hands out. */
    private const val UNADVERTISED_GLOBAL_NAME = 0x4000_0000

    private fun phase(name: String) {
        System.out.println("PHASE $name")
        System.out.flush()
    }

    @JvmStatic
    public fun main(args: Array<String>) {
        require(args.size == 1) { "expected one argument: the wire sequence name" }
        when (args[0]) {
            "data-offer-receive" -> dataOfferReceive()
            "display-diagnostics" -> displayDiagnostics()
            "display-protocol-error" -> displayProtocolError()
            "display-local-error" -> displayLocalError()
            else -> throw IllegalArgumentException("unknown wire sequence name: ${args[0]}")
        }
    }

    private fun dataOfferReceive() {
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        try {
            // 1. seat + data device. The registry burst is dispatched once, at
            //    the first roundtrip, so the seat listener is registered before
            //    anything pumps; the device consumer is installed before the
            //    selection is set, otherwise libwayland drops the event.
            val seatName = resolveSeatName(client)
            val seat = requireNotNull(client.bindSeat(seatName)) { "cannot bind wl_seat@$seatName" }
            val device = requireNotNull(client.createDataDevice(seat)) {
                "cannot create the wl_data_device (no wl_data_device_manager?)"
            }
            val selection = AtomicReference<WaylandDataDeviceEvent?>(null)
            device.addListener { event ->
                // Only a selection carrying an offer is ours: an empty
                // clipboard is relayed as a null offer.
                if (event.kind == WaylandDataDeviceEvent.Kind.Selection && event.offerProxy.address() != 0L) {
                    selection.compareAndSet(null, event)
                }
            }

            // The compositor relays a selection only to the keyboard-focused
            // seat client, and it resolves that client when the focus enters:
            // the seat above must already be bound when this toplevel maps.
            // wlroots also rejects set_selection unless its serial was issued
            // to this seat client by an input event, and this headless seat
            // has no device: the module's virtual keyboard attaches one, the
            // facade requests wl_keyboard once the capability arrives, and
            // the focus below delivers the wl_keyboard.enter serial we reuse.
            val keyboardManager = requireNotNull(client.bindGlobal("zwp_virtual_keyboard_manager_v1", maxVersion = 1)) {
                "the compositor advertises no zwp_virtual_keyboard_manager_v1"
            }
            val close = requireHandle(nativeClose)
            val keyboardCapability = AtomicBoolean(false)
            val enterSerial = AtomicInteger(-1)
            seat.addSeatListener(onCapabilities = { capabilities ->
                if (capabilities and WaylandSeatCapabilities.KEYBOARD != 0) keyboardCapability.set(true)
            })
            seat.addKeyboardListener { event ->
                when (event.kind) {
                    // the keymap fd is owned by the receiver
                    WaylandKeyboardEvent.Kind.Keymap -> if (event.keymapFd >= 0) close.invoke(event.keymapFd)
                    WaylandKeyboardEvent.Kind.Enter -> enterSerial.set(event.serial)
                    else -> Unit
                }
            }
            requireNotNull(createVirtualKeyboard(keyboardManager.proxy, seat.rawProxy)) { "cannot create the virtual keyboard" }
            val capabilityDeadline = System.nanoTime() + DEADLINE_NANOS
            while (!keyboardCapability.get() && System.nanoTime() < capabilityDeadline) {
                check(client.roundtrip()) { "roundtrip failed while waiting for the keyboard capability" }
                if (!keyboardCapability.get()) {
                    Thread.sleep(25)
                }
            }
            check(keyboardCapability.get()) { "the virtual keyboard never granted the keyboard capability" }

            mapKeyboardFocusedToplevel(client)
            val serial = enterSerial.get()
            check(serial > 0) { "the focused toplevel never received wl_keyboard.enter" }

            // 2. Raw wl_data_device_manager and wl_data_source (v1).
            val manager = requireNotNull(client.bindGlobal("wl_data_device_manager", maxVersion = 3)) {
                "the compositor advertises no wl_data_device_manager"
            }
            val source = requireHandle(wlProxyMarshalNewId).invoke(
                manager.proxy,
                WL_DATA_DEVICE_MANAGER_CREATE_DATA_SOURCE,
                requireNotNull(wlDataSourceInterface) { "wl_data_source_interface is unavailable" },
                1,
                0,
                MemorySegment.NULL,
            ) as MemorySegment

            // 3. The `send` consumer of the source.
            val sends = AtomicInteger(0)
            val sendFailure = AtomicReference<Throwable?>(null)
            installSendListener(client, source, sends, sendFailure)

            // 4. The single advertised MIME type.
            Arena.ofConfined().use { temp ->
                requireHandle(wlProxyMarshalFlagsString).invoke(
                    source,
                    WL_DATA_SOURCE_OFFER,
                    MemorySegment.NULL,
                    1,
                    0,
                    temp.allocateFrom(MIME),
                )
            }

            // 5. set_selection(source, serial) through the fixed-arity array
            //    marshal (wire order: the source object then the serial).
            Arena.ofConfined().use { temp ->
                val args = temp.allocate(ValueLayout.ADDRESS, 2)
                args.set(ValueLayout.ADDRESS, 0, source)
                args.set(ValueLayout.JAVA_INT, 8, serial)
                requireHandle(wlProxyMarshalArrayFlags).invoke(
                    device.proxy,
                    WL_DATA_DEVICE_SET_SELECTION,
                    MemorySegment.NULL,
                    1,
                    0,
                    args,
                )
            }

            // 6. The relayed selection.
            val selectionDeadline = System.nanoTime() + DEADLINE_NANOS
            while (selection.get() == null && System.nanoTime() < selectionDeadline) {
                check(client.roundtrip()) { "roundtrip failed while waiting for the selection" }
                if (selection.get() == null) {
                    Thread.sleep(25)
                }
            }
            val selectionEvent = requireNotNull(selection.get()) { "the compositor never relayed the selection" }
            phase("selection-seen")

            // 7. Two receives on the same offer: each one owns its pipe.
            val offer = device.offerFor(selectionEvent)
            val readFd = offer.receive(MIME)
            check(readFd >= 0) { "the first receive returned $readFd" }
            val readFd2 = offer.receive(MIME)
            check(readFd2 >= 0) { "the second receive returned $readFd2" }
            phase("receive-done")

            // 8. The compositor relays both receive requests to our source.
            check(client.roundtrip()) { "the receive relay roundtrip failed" }
            sendFailure.get()?.let { throw IllegalStateException("the send upcall failed", it) }
            check(sends.get() >= 1) { "the compositor never asked the source for the payload (send events=${sends.get()})" }

            // 9. Both pipes must reach EOF: receive() closes its write end, so
            //    a blocking read can only end through the compositor's close.
            val payload = readToEOF(readFd)
            check(payload == PAYLOAD) { "unexpected payload on the first pipe: \"$payload\"" }
            val payload2 = readToEOF(readFd2)
            close.invoke(readFd)
            close.invoke(readFd2)
            System.err.println("probe: payload first=\"$payload\" second=\"$payload2\" send-events=${sends.get()} serial=$serial")
            phase("payload-read")
            phase("client-close")
            client.close()
            phase("client-closed")
        } finally {
            try {
                client.close()
            } catch (_: Throwable) {
            }
        }
    }

    /**
     * Healthy-display diagnostics: `checkError()` is `null` right after the
     * connect and stays `null` across a roundtrip. The sequence then binds
     * the seat and introspects its proxy: the id is positive and stable
     * across two calls, and the class is the interface it was bound with.
     * The report line lets the test match the id against the bind's wire
     * line.
     */
    private fun displayDiagnostics() {
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        try {
            // the registry burst is dispatched by the roundtrip below: the
            // seat-name listener has to be in place before it
            val seatName = trackSeatName(client)
            check(client.checkError() == null) { "a fresh display reported ${client.checkError()}" }
            check(client.roundtrip()) { "roundtrip failed on a healthy display" }
            check(client.checkError() == null) { "a healthy display reported ${client.checkError()} after a roundtrip" }
            phase("diagnostics-ok")

            val name = requireNotNull(seatName.get()) { "the compositor advertises no wl_seat" }
            val seat = requireNotNull(client.bindSeat(name)) { "cannot bind wl_seat@$name" }
            val id1 = proxyObjectId(seat.rawProxy)
            check(id1 != null && id1 > 0u) { "proxyObjectId reported $id1 for wl_seat@$name" }
            val id2 = proxyObjectId(seat.rawProxy)
            check(id2 == id1) { "proxyObjectId is not stable on wl_seat@$name: $id1 then $id2" }
            val className = proxyClassName(seat.rawProxy)
            check(className == "wl_seat") { "proxyClassName reported \"$className\" for a wl_seat proxy" }
            System.err.println("probe: introspection id=$id1 class=$className")
            phase("introspection-ok")
            phase("client-close")
            client.close()
            phase("client-closed")
        } finally {
            try {
                client.close()
            } catch (_: Throwable) {
            }
        }
    }

    /**
     * A compositor-posted protocol error: binding a global name that was
     * never advertised makes the compositor post a `wl_registry` error and
     * drop the client. The failed roundtrip raises `hasError()`, and
     * `checkError()` must then surface the protocol code and the interface
     * the error was posted on; the test matches its object id against the
     * `wl_display.error` wire line.
     */
    private fun displayProtocolError() {
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        try {
            // A registry of our own: the managed one refuses an unadvertised
            // name, and wl_display_get_registry is a static inline helper, not
            // an exported symbol — marshal it like the module does.
            val display = MemorySegment.ofAddress(client.displayProxyAddress)
            val registry = requireHandle(wlProxyMarshalNewId).invoke(
                display,
                WL_DISPLAY_GET_REGISTRY,
                requireNotNull(wlRegistryInterface) { "wl_registry_interface is unavailable" },
                requireHandle(wlProxyGetVersion).invoke(display),
                0,
                MemorySegment.NULL,
            ) as MemorySegment
            check(client.roundtrip()) { "roundtrip failed on a healthy display" }
            check(client.checkError() == null) { "a healthy display reported ${client.checkError()}" }

            Arena.ofConfined().use { temp ->
                // bind(new id wl_seat, name, "wl_seat", 1): the interface of the
                // new id is the marshal's third argument, the trailing NULL its slot.
                requireHandle(wlProxyMarshalBind).invoke(
                    registry,
                    WL_REGISTRY_BIND,
                    requireNotNull(wlSeatInterface) { "wl_seat_interface is unavailable" },
                    1,
                    0,
                    UNADVERTISED_GLOBAL_NAME,
                    temp.allocateFrom("wl_seat"),
                    1,
                    MemorySegment.NULL,
                )
            }

            check(!client.roundtrip()) { "the compositor accepted a bind of the name $UNADVERTISED_GLOBAL_NAME" }
            check(client.hasError()) { "the rejected bind did not raise hasError()" }
            val error = client.checkError()
            check(error is WaylandDisplayError.Protocol) { "expected a protocol error but got $error" }
            System.err.println(
                "probe: display-error kind=protocol code=${error.code} " +
                    "interface=${error.interfaceName} object-id=${error.objectId} message=${error.message}",
            )
            check(error.code == SWAY_UNADVERTISED_BIND_ERROR) { "expected the compositor's wl_registry error code $SWAY_UNADVERTISED_BIND_ERROR but got $error" }
            check(error.interfaceName == "wl_registry") { "expected the error on wl_registry but got $error" }
            check(error.objectId != 0u) { "expected the object id of the registry but got $error" }
            phase("protocol-error-reported")
            phase("client-close")
            client.close()
            phase("client-closed")
        } finally {
            try {
                client.close()
            } catch (_: Throwable) {
            }
        }
    }

    /**
     * A local (non-protocol) failure: closing the display socket underneath
     * libwayland turns the next roundtrip into a fatal `EBADF`. No
     * `wl_display.error` reaches the client, so `checkError()` must report the
     * errno as a local error, not a protocol one.
     */
    private fun displayLocalError() {
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        try {
            check(client.roundtrip()) { "roundtrip failed on a healthy display" }
            check(client.checkError() == null) { "a healthy display reported ${client.checkError()}" }
            // Behind libwayland's back: client.close() below closes this fd a second
            // time. Harmless today (a second close is only EBADF, nothing runs in
            // between); a reused fd would be at risk if I/O were added after this line.
            requireHandle(nativeClose).invoke(client.fileDescriptor)
            check(!client.roundtrip()) { "the roundtrip survived the closed display socket" }
            check(client.hasError()) { "the closed display socket did not raise hasError()" }
            val error = client.checkError()
            check(error is WaylandDisplayError.Local) { "expected a local error but got $error" }
            System.err.println("probe: display-error kind=local code=${error.code}")
            check(error.code == EBADF) { "expected EBADF ($EBADF) but got $error" }
            phase("local-error-reported")
            phase("client-close")
            client.close()
            phase("client-closed")
        } finally {
            try {
                client.close()
            } catch (_: Throwable) {
            }
        }
    }

    /**
     * Maps a 64x64 shm-backed toplevel with the handshake recipe of the other
     * integration probes. The mapping gives this client keyboard focus; the
     * seat must already be bound, because the compositor resolves the focused
     * seat client at that moment.
     */
    private fun mapKeyboardFocusedToplevel(client: WaylandClient) {
        val surface: WaylandSurface = client.createSurface()
        val xdg: WaylandXdgSurface = client.createXdgSurface(surface)
        val toplevel: WaylandToplevel = client.createToplevel(xdg)
        val configureSerials = Collections.synchronizedList(ArrayList<Int>())
        toplevel.addEventsListener(onConfigure = { _, _, _ -> }, onClose = {}, onFailure = {})
        xdg.addConfigureListener(
            onConfigure = { serial -> configureSerials.add(serial) },
            onFailure = {},
        )
        surface.commit()
        val configureDeadline = System.nanoTime() + DEADLINE_NANOS
        while (configureSerials.isEmpty() && System.nanoTime() < configureDeadline) {
            check(client.roundtrip()) { "roundtrip failed while waiting for the configure" }
            if (configureSerials.isEmpty()) {
                Thread.sleep(25)
            }
        }
        check(configureSerials.isNotEmpty()) { "surface never configured" }
        xdg.ackConfigure(configureSerials.last())
        surface.attachAndCommit(client.createShmBuffer(64, 64))
        check(client.roundtrip()) { "mapping roundtrip failed" }
    }

    private fun resolveSeatName(client: WaylandClient): Int {
        val seatName = trackSeatName(client)
        check(client.roundtrip()) { "registry roundtrip failed" }
        return requireNotNull(seatName.get()) { "the compositor advertises no wl_seat" }
    }

    /**
     * Installs a globals listener recording the numeric name of the first
     * advertised `wl_seat`. It has to be in place before the first roundtrip:
     * the registry burst is dispatched only once, and a late listener never
     * sees it.
     */
    private fun trackSeatName(client: WaylandClient): AtomicReference<Int?> {
        val seatName = AtomicReference<Int?>(null)
        client.registry.addGlobalsListener(
            onGlobal = { name, interfaceName, _ ->
                // the first advertised seat wins
                if (interfaceName == "wl_seat") seatName.updateAndGet { first -> first ?: name }
            },
        )
        return seatName
    }

    /**
     * `wl_data_source` listener of a v1 source: target, send, cancelled.
     * Every slot is filled because libwayland aborts on a NULL slot. The
     * `send` upcall writes [PAYLOAD] into the compositor-provided fd and closes
     * it; no exception ever crosses the native boundary.
     */
    private fun installSendListener(
        client: WaylandClient,
        source: MemorySegment,
        sends: AtomicInteger,
        sendFailure: AtomicReference<Throwable?>,
    ) {
        val write = requireHandle(nativeWrite)
        val close = requireHandle(nativeClose)
        val dispatcher = object : Any() {
            fun targetUpcall(data: MemorySegment, p: MemorySegment, mime: MemorySegment) {
            }

            fun sendUpcall(data: MemorySegment, p: MemorySegment, mime: MemorySegment, fd: Int) {
                try {
                    writeAll(write, fd, PAYLOAD.toByteArray())
                    close.invoke(fd)
                    sends.incrementAndGet()
                } catch (throwable: Throwable) {
                    sendFailure.compareAndSet(null, throwable)
                }
            }

            fun cancelledUpcall(data: MemorySegment, p: MemorySegment) {
            }
        }

        fun stub(method: String, descriptor: FunctionDescriptor): MemorySegment {
            val parameterTypes = descriptor.argumentLayouts().map { layout -> (layout as ValueLayout).carrier() }
            val target = MethodHandles.lookup()
                .findVirtual(dispatcher.javaClass, method, MethodType.methodType(Void.TYPE, parameterTypes))
                .bindTo(dispatcher)
            return Linker.nativeLinker().upcallStub(target, descriptor, client.managedArena)
        }

        val pointerSize = ValueLayout.ADDRESS.byteSize()
        val struct = client.managedArena.allocate(pointerSize * 3L, ValueLayout.ADDRESS.byteAlignment())
        struct.set(ValueLayout.ADDRESS, 0 * pointerSize, stub("targetUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS)))
        struct.set(ValueLayout.ADDRESS, 1 * pointerSize, stub("sendUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT)))
        struct.set(ValueLayout.ADDRESS, 2 * pointerSize, stub("cancelledUpcall", FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS)))

        val rc = requireHandle(wlProxyAddListener).invoke(source, struct, MemorySegment.NULL) as Int
        check(rc == 0) { "wl_data_source listener installation failed with rc=$rc" }
    }

    /** Writes [bytes] into [fd] completely; partial writes are resumed. */
    private fun writeAll(write: MethodHandle, fd: Int, bytes: ByteArray) {
        Arena.ofConfined().use { arena ->
            // downcall pointers must be native: a heap segment is rejected
            val buffer = arena.allocate(bytes.size.toLong())
            MemorySegment.copy(bytes, 0, buffer, ValueLayout.JAVA_BYTE, 0L, bytes.size)
            var offset = 0
            while (offset < bytes.size) {
                val written = write.invoke(fd, buffer.asSlice(offset.toLong()), (bytes.size - offset).toLong()) as Long
                check(written > 0) { "write(fd=$fd) returned $written" }
                offset += written.toInt()
            }
        }
    }

    /** Blocking read of [fd] until EOF; only a closed write end ends the loop. */
    private fun readToEOF(fd: Int): String {
        val read = requireHandle(nativeRead)
        val received = ByteArrayOutputStream()
        Arena.ofConfined().use { arena ->
            val buffer = arena.allocate(4096)
            while (true) {
                val count = read.invoke(fd, buffer, 4096L) as Long
                check(count >= 0) { "read(fd=$fd) failed with $count" }
                if (count == 0L) {
                    break
                }
                received.write(buffer.asSlice(0, count).toArray(ValueLayout.JAVA_BYTE))
            }
        }
        return received.toString("UTF-8")
    }

    private fun requireHandle(handle: MethodHandle?): MethodHandle =
        requireNotNull(handle) { "required native symbol is unavailable" }
}
