package org.graphiks.kffi.wayland.managed

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WaylandDecorationTest {
    @Test
    fun mapsOnlyTheTwoVersionOneModes() {
        assertEquals(WaylandDecorationMode.ClientSide, WaylandDecorationMode.fromWire(1))
        assertEquals(WaylandDecorationMode.ServerSide, WaylandDecorationMode.fromWire(2))
        assertNull(WaylandDecorationMode.fromWire(0))
        assertNull(WaylandDecorationMode.fromWire(3))
    }
}
