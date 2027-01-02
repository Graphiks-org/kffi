package org.graphiks.kffi.objc

import java.lang.foreign.MemorySegment
import java.lang.reflect.Proxy
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test

/** Contract tests for the borrowed typed-return adapters and their raw unwrap. */
class ObjCTypedReturnUnwrapTest {
    private val roundTrips: List<Pair<String, (MemorySegment) -> MemorySegment>> = listOf(
        "MTLFunction" to { p -> p.asMTLFunction().asMemorySegment() },
        "MTLRenderPipelineState" to { p -> p.asMTLRenderPipelineState().asMemorySegment() },
        "MTLComputePipelineState" to { p -> p.asMTLComputePipelineState().asMemorySegment() },
        "MTLDepthStencilState" to { p -> p.asMTLDepthStencilState().asMemorySegment() },
        "MTLSamplerState" to { p -> p.asMTLSamplerState().asMemorySegment() },
        "MTLComputeCommandEncoder" to { p -> p.asMTLComputeCommandEncoder().asMemorySegment() },
        "MTLBlitCommandEncoder" to { p -> p.asMTLBlitCommandEncoder().asMemorySegment() },
        "MTLParallelRenderCommandEncoder" to { p -> p.asMTLParallelRenderCommandEncoder().asMemorySegment() },
    )

    @Test
    fun everyTargetProtocolRoundTripsItsPointer() {
        val pointer = MemorySegment.ofAddress(0x1234L)
        roundTrips.forEach { (name, roundTrip) ->
            assertEquals(pointer.address(), roundTrip(pointer).address(), name)
        }
    }

    @Test
    fun nullPointerRoundTripsWithoutHiddenChecks() {
        assertEquals(MemorySegment.NULL.address(), MemorySegment.NULL.asMTLFunction().asMemorySegment().address())
    }

    @Test
    fun foreignImplementationsAreRejected() {
        assertThrows(IllegalArgumentException::class.java) { foreignProxy<MTLFunction>().asMemorySegment() }
        assertThrows(IllegalArgumentException::class.java) { foreignProxy<MTLRenderPipelineState>().asMemorySegment() }
        assertThrows(IllegalArgumentException::class.java) { foreignProxy<MTLComputePipelineState>().asMemorySegment() }
        assertThrows(IllegalArgumentException::class.java) { foreignProxy<MTLDepthStencilState>().asMemorySegment() }
        assertThrows(IllegalArgumentException::class.java) { foreignProxy<MTLSamplerState>().asMemorySegment() }
        assertThrows(IllegalArgumentException::class.java) { foreignProxy<MTLComputeCommandEncoder>().asMemorySegment() }
        assertThrows(IllegalArgumentException::class.java) { foreignProxy<MTLBlitCommandEncoder>().asMemorySegment() }
        assertThrows(IllegalArgumentException::class.java) { foreignProxy<MTLParallelRenderCommandEncoder>().asMemorySegment() }
    }

    /** A proxy implements the interface but not the internal carrier, so unwrap must reject it. */
    @Suppress("UNCHECKED_CAST")
    private inline fun <reified T> foreignProxy(): T =
        Proxy.newProxyInstance(T::class.java.classLoader, arrayOf(T::class.java)) { _, _, _ -> null } as T
}
