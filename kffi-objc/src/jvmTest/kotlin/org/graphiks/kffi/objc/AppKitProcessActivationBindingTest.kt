package org.graphiks.kffi.objc

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import kotlin.test.Test
import kotlin.test.assertEquals

class AppKitProcessActivationBindingTest {
    @Test
    fun processSerialNumberUsesTheCLayout() {
        assertEquals(8L, ProcessSerialNumber.byteSize)
        Arena.ofConfined().use { arena ->
            val segment = ProcessSerialNumber.allocate(arena)
            val psn = ProcessSerialNumber()
            psn.highLongOfPSN(segment, 0)
            psn.lowLongOfPSN(segment, 2)
            assertEquals(0, psn.highLongOfPSN(segment))
            assertEquals(2, psn.lowLongOfPSN(segment))
        }
    }

    @Suppress("UNUSED_VARIABLE")
    private val typedCallContract: (MemorySegment, ProcessApplicationTransformState) -> OSStatus =
        { psn, state -> TransformProcessType(psn, state) }
}
