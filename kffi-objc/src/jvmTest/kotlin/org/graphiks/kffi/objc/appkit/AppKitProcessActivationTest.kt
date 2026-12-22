package org.graphiks.kffi.objc.appkit

import java.lang.foreign.MemorySegment
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AppKitProcessActivationTest {
    @Test
    fun transformPassesCurrentProcessPsnAndForegroundState() {
        val native = RecordingProcessActivationNative()
        val result = AppKitProcessActivation.transformCurrentProcessToForeground(native)
        assertEquals(ProcessTransformResult(0), result)
        assertTrue(result.isSuccess)
        assertEquals(listOf("transform:0:2:1"), native.calls)
    }

    @Test
    fun transformReturnsFailureStatusWithoutThrowing() {
        val native = RecordingProcessActivationNative(status = -50)
        val result = AppKitProcessActivation.transformCurrentProcessToForeground(native)
        assertEquals(-50, result.status)
        assertFalse(result.isSuccess)
        assertEquals(listOf("transform:0:2:1"), native.calls)
    }

    @Test
    fun eachCallDelegatesExactlyOnce() {
        val native = RecordingProcessActivationNative()
        AppKitProcessActivation.transformCurrentProcessToForeground(native)
        AppKitProcessActivation.transformCurrentProcessToForeground(native)
        assertEquals(listOf("transform:0:2:1", "transform:0:2:1"), native.calls)
    }

    @Test
    fun publicSurfaceCarriesNoNativeHandles() {
        val types = ProcessTransformResult::class.java.declaredFields.map { it.type } +
            AppKitProcessActivation::class.java.declaredMethods.flatMap {
                listOf(it.returnType) + it.parameterTypes
            }
        assertFalse(types.any { it == MemorySegment::class.java })
    }
}

private class RecordingProcessActivationNative(
    private val status: Int = 0,
) : AppKitProcessActivationNative {
    val calls: MutableList<String> = mutableListOf()

    override fun transformProcessType(processHigh: Int, processLow: Int, transformState: Int): Int {
        calls += "transform:$processHigh:$processLow:$transformState"
        return status
    }
}
