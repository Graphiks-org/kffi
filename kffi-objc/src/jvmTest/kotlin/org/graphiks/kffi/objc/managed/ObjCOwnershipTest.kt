package org.graphiks.kffi.objc.managed

import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import org.graphiks.kffi.objc.NSObject
import org.graphiks.kffi.objc.ObjCRuntime

/**
 * The retain/release primitives are the only public way to give back an Objective-C +1, so they are
 * tested against the runtime's own retain count rather than against a mock.
 */
class ObjCOwnershipTest {
    @Test
    fun allocateReturnsAnObjectWithExactlyOneRetain() {
        val allocated = ObjCRuntime.allocate("NSObject")
        try {
            assertEquals(1L, retainCount(allocated))
        } finally {
            ObjCRuntime.release(allocated)
        }
    }

    @Test
    fun retainThenReleaseBalancesBackToTheInitialRetain() {
        val allocated = ObjCRuntime.allocate("NSObject")
        try {
            assertEquals(allocated, ObjCRuntime.retain(allocated))
            assertEquals(2L, retainCount(allocated))
            ObjCRuntime.release(allocated)
            assertEquals(1L, retainCount(allocated))
        } finally {
            ObjCRuntime.release(allocated)
        }
    }

    @Test
    fun takeOwnershipSpendsTheInitialRetainExactlyOnce() {
        val owner = NSObject(ObjCRuntime.allocate("NSObject")).takeOwnership()
        assertEquals(1L, retainCount(owner.value.ptr))
        owner.close()
        // A second close must not release again; this would deallocate twice and abort the JVM.
        owner.close()
    }

    @Test
    fun releaseToleratesANullReference() {
        ObjCRuntime.release(MemorySegment.NULL)
    }

    private fun retainCount(pointer: MemorySegment): Long =
        ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, pointer, ObjCRuntime.sel("retainCount")) as Long
}
