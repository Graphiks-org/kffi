package org.graphiks.kffi.objc

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import java.lang.foreign.MemoryLayout.PathElement.groupElement
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AppKitProcessActivationBindingTest {
    @Test
    fun processSerialNumberUsesTheCLayout() {
        assertEquals(8L, ProcessSerialNumber.byteSize)
        assertEquals(0L, ProcessSerialNumber.layout.byteOffset(groupElement("highLongOfPSN")))
        assertEquals(4L, ProcessSerialNumber.layout.byteOffset(groupElement("lowLongOfPSN")))
        Arena.ofConfined().use { arena ->
            val segment = ProcessSerialNumber.allocate(arena)
            val psn = ProcessSerialNumber()
            psn.highLongOfPSN(segment, 0)
            psn.lowLongOfPSN(segment, 2)
            assertEquals(0, psn.highLongOfPSN(segment))
            assertEquals(2, psn.lowLongOfPSN(segment))
        }
    }

    @Test
    fun generatedTransformProcessTypeSymbolResolvesOnMacOs() {
        if (!System.getProperty("os.name").startsWith("Mac", ignoreCase = true)) return
        assertTrue(LOOKUP.find("TransformProcessType").isPresent)
    }

    @Suppress("UNUSED_VARIABLE")
    private val typedCallContract: (MemorySegment, ProcessApplicationTransformState) -> OSStatus =
        { psn, state -> TransformProcessType(psn, state) }
}
