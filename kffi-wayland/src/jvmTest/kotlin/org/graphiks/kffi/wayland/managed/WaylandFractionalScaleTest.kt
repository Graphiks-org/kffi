package org.graphiks.kffi.wayland.managed

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WaylandFractionalScaleTest {

    @Test
    fun keepsTheExactNumeratorIn120ths() {
        assertEquals(180u, WaylandScaleFactor(180u).numerator)
        assertEquals(120u, WaylandScaleFactor(120u).numerator)
        assertEquals(1u, WaylandScaleFactor(1u).numerator)
    }

    @Test
    fun derivesTheDoubleValueFromTheNumerator() {
        // values exactly representable in binary floating point
        assertEquals(1.0, WaylandScaleFactor(120u).value)
        assertEquals(1.5, WaylandScaleFactor(180u).value)
        assertEquals(0.5, WaylandScaleFactor(60u).value)
        assertEquals(0.75, WaylandScaleFactor(90u).value)
        assertEquals(2.0, WaylandScaleFactor(240u).value)
    }

    @Test
    fun rejectsAZeroNumerator() {
        assertNull(decodePreferredScale(0u))
        assertEquals(WaylandScaleFactor(180u), decodePreferredScale(180u))
        assertEquals(WaylandScaleFactor(120u), decodePreferredScale(120u))
    }
}
