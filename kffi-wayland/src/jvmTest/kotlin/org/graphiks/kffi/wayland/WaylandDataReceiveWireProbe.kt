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
import org.graphiks.kffi.wayland.managed.WaylandKeyboardEvent
import org.graphiks.kffi.wayland.managed.WaylandSeatCapabilities
import org.graphiks.kffi.wayland.managed.WaylandXdgSurface
import org.graphiks.kffi.wayland.managed.WaylandSurface
import org.graphiks.kffi.wayland.managed.WaylandToplevel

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
 */
public object WaylandDataReceiveWireProbe {

    private const val MIME = "text/plain"
    private const val PAYLOAD = "clipboard-payload"
    private const val DEADLINE_NANOS = 10_000_000_000L

    private fun phase(name: String) {
        System.out.println("PHASE $name")
        System.out.flush()
    }

    @JvmStatic
    public fun main(args: Array<String>) {
        require(args.size == 1) { "expected one argument: the wire sequence name" }
        when (args[0]) {
            "data-offer-receive" -> dataOfferReceive()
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
        var seatName: Int? = null
        client.registry.addGlobalsListener(
            onGlobal = { name, interfaceName, _ ->
                if (interfaceName == "wl_seat" && seatName == null) seatName = name
            },
        )
        check(client.roundtrip()) { "registry roundtrip failed" }
        return requireNotNull(seatName) { "the compositor advertises no wl_seat" }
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
