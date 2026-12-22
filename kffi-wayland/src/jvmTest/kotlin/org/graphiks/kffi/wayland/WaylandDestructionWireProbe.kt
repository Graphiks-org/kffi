package org.graphiks.kffi.wayland

import org.graphiks.kffi.wayland.managed.WaylandClient
import org.graphiks.kffi.wayland.managed.WaylandDecorationMode

/** Child-process driver whose libwayland wire log is asserted by the integration suite. */
public object WaylandDestructionWireProbe {
    @Suppress("UNUSED_PARAMETER")
    @JvmStatic
    public fun main(args: Array<String>) {
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        client.use {
            var seatName: Int? = null
            it.registry.addGlobalsListener(
                onGlobal = { name, interfaceName, _ ->
                    if (interfaceName == "wl_seat" && seatName == null) {
                        seatName = name
                    }
                },
            )
            check(it.roundtrip()) { "initial registry roundtrip failed" }

            val surface = it.createSurface()
            val xdg = it.createXdgSurface(surface)
            val toplevel = it.createToplevel(xdg)
            val decoration = requireNotNull(it.createToplevelDecoration(toplevel))
            decoration.setMode(WaylandDecorationMode.ServerSide)
            val buffer = it.createShmBuffer(16, 16)
            val seat = requireNotNull(seatName?.let { name -> it.bindSeat(name) }) {
                "the compositor advertises no wl_seat"
            }
            seat.addSeatListener(onCapabilities = {})
            val pointerManager = requireNotNull(it.bindVirtualPointerManager()) {
                "the compositor advertises no virtual pointer manager"
            }
            requireNotNull(it.createVirtualPointer(pointerManager, seat)) {
                "cannot create the virtual pointer"
            }
            seat.addPointerListener { }
            check(it.roundtrip()) { "creation roundtrip failed" }
            check(it.roundtrip()) { "pointer creation roundtrip failed" }

            buffer.close()
            decoration.close()
            toplevel.close()
            xdg.close()
            surface.close()
            seat.close()
            check(it.roundtrip()) { "destruction roundtrip failed" }
        }
    }
}
