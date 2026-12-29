package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue
import org.graphiks.kffi.win32.generated.D3D12_PLACED_SUBRESOURCE_FOOTPRINT
import org.graphiks.kffi.win32.generated.D3D12_RESOURCE_BARRIER
import org.graphiks.kffi.win32.generated.D3D12_RESOURCE_TRANSITION_BARRIER
import org.graphiks.kffi.win32.generated.D3D12_TEXTURE_COPY_LOCATION

class Win32D3D12ReadbackTest {
    @Test
    fun generatedUnionLayoutsMatchTheSdkAbi() {
        assertEquals(32, D3D12_RESOURCE_BARRIER.byteSize)
        assertEquals(24, D3D12_RESOURCE_TRANSITION_BARRIER.byteSize)
        assertEquals(48, D3D12_TEXTURE_COPY_LOCATION.byteSize)
        assertEquals(32, D3D12_PLACED_SUBRESOURCE_FOOTPRINT.byteSize)
        assertEquals(8, D3D12_RESOURCE_BARRIER.byteSize - D3D12_RESOURCE_TRANSITION_BARRIER.byteSize)
        assertEquals(16, D3D12_TEXTURE_COPY_LOCATION.byteSize - D3D12_PLACED_SUBRESOURCE_FOOTPRINT.byteSize)
    }

    @Test
    fun clearCopyReadbackIsDetachedAndReleasesInReverseOrder() {
        FakePort().use { port ->
            val ownerResources = Win32ComResources()
            val frame = Win32D3D12Readback.read(ownerResources, port, DEVICE, QUEUE, SWAPCHAIN,
                description, Win32D3D12ClearColor(1.0f, 0.0f, 0.0f, 1.0f), 5_000L)
            assertEquals(2, frame.width)
            assertEquals(2, frame.height)
            assertEquals(256, frame.sourceRowPitch)
            assertEquals(16, frame.copyBytes().size)
            assertEquals(Win32D3D12Pixel(255, 0, 0, 255), frame.pixel(1, 1))
            assertEquals(listOf(0 to 4, 4 to 2048, 2048 to 0), port.transitions)
            assertEquals("ppl", port.signatures[DEVICE to 20])
            assertEquals("ipip", port.signatures[13L to 46])
            assertEquals("lpip", port.signatures[13L to 48])
            assertEquals("piilpppp", port.signatures[DEVICE to 38])
            assertEquals(listOf(16L, 15L, 14L, 13L, 12L, 11L, 10L), port.releases)
            assertEquals(listOf(77L), port.closedHandles)
            assertTrue(port.unmapped)
            ownerResources.close()
        }
    }

    @Test
    fun timeoutKeepsSubmittedResourcesWithTheOwnerUntilClose() {
        FakePort().use { port ->
            port.waitResult = 0x102
            val ownerResources = Win32ComResources()
            assertFailsWith<Win32D3D12TimeoutException> {
                Win32D3D12Readback.read(ownerResources, port, DEVICE, QUEUE, SWAPCHAIN,
                    description, Win32D3D12ClearColor(0.0f, 1.0f, 0.0f, 1.0f), 5_000L)
            }
            assertTrue(port.releases.isEmpty())
            assertTrue(port.closedHandles.isEmpty())
            ownerResources.close()
            assertEquals(listOf(16L, 15L, 14L, 13L, 12L, 11L, 10L), port.releases)
            assertEquals(listOf(77L), port.closedHandles)
        }
    }

    @Test
    fun acquisitionFailureReleasesOnlySuccessfulReferences() {
        FakePort().use { port ->
            port.fenceResult = 0x80004005.toInt()
            val ownerResources = Win32ComResources()
            val failure = assertFailsWith<Win32D3D12Exception> {
                Win32D3D12Readback.read(ownerResources, port, DEVICE, QUEUE, SWAPCHAIN,
                    description, Win32D3D12ClearColor(0.0f, 0.0f, 1.0f, 1.0f), 5_000L)
            }
            assertEquals(0x80004005.toInt(), failure.hresult)
            assertEquals(listOf(15L, 14L, 13L, 12L, 11L, 10L), port.releases)
            ownerResources.close()
        }
    }

    private val description = Win32D3D12SwapchainDescription(
        width = 2, height = 2, format = 28, stereo = false,
        sampleCount = 1, sampleQuality = 0, bufferUsage = 0x20, bufferCount = 2,
        scaling = 0, swapEffect = 4, alphaMode = 3, flags = 0,
    )

    private class FakePort : Win32D3D12ReadbackNativePort, AutoCloseable {
        private val arena = Arena.ofConfined()
        private val mapped = arena.allocate(512, 8)
        var waitResult = 0
        var fenceResult = 0
        var unmapped = false
        val transitions = mutableListOf<Pair<Int, Int>>()
        val signatures = mutableMapOf<Pair<Long, Int>, String>()
        val releases = mutableListOf<Long>()
        val closedHandles = mutableListOf<Long>()

        init {
            for (y in 0 until 2) {
                for (x in 0 until 2) {
                    val offset = (y * 256 + x * 4).toLong()
                    mapped.set(ValueLayout.JAVA_BYTE, offset, 0xff.toByte())
                    mapped.set(ValueLayout.JAVA_BYTE, offset + 1, 0)
                    mapped.set(ValueLayout.JAVA_BYTE, offset + 2, 0)
                    mapped.set(ValueLayout.JAVA_BYTE, offset + 3, 0xff.toByte())
                }
            }
        }

        override fun call(address: Long, slot: Int, signature: String, vararg arguments: Any): Int {
            signatures[address to slot] = signature
            fun output(index: Int, value: Long) {
                (arguments[index] as MemorySegment).set(ValueLayout.ADDRESS, 0, MemorySegment.ofAddress(value))
            }
            if (slot == 0) {
                output(1, SWAPCHAIN3)
                return 0
            }
            when (address to slot) {
                SWAPCHAIN3 to 36 -> return 1
                SWAPCHAIN to 9 -> output(2, BACK_BUFFER)
                DEVICE to 9 -> output(2, ALLOCATOR)
                DEVICE to 12 -> output(5, COMMAND_LIST)
                DEVICE to 14 -> output(2, DESCRIPTOR_HEAP)
                DEVICE to 15 -> return 32
                DEVICE to 27 -> output(6, READBACK)
                DEVICE to 36 -> {
                    output(3, FENCE)
                    return fenceResult
                }
                COMMAND_LIST to 9, QUEUE to 14, FENCE to 9 -> return 0
                READBACK to 8 -> output(2, mapped.address())
                else -> error("unexpected call $address/$slot/$signature")
            }
            return 0
        }

        override fun callLong(address: Long, slot: Int, signature: String, vararg arguments: Any): Long {
            signatures[address to slot] = signature
            return when (address to slot) {
                DESCRIPTOR_HEAP to 9 -> {
                    assertEquals("p", signature)
                    (arguments[0] as MemorySegment).set(ValueLayout.JAVA_LONG, 0, 0x12345678L)
                    0L
                }
                FENCE to 8 -> 1L
                else -> error("unexpected long call $address/$slot/$signature")
            }
        }

        override fun callVoid(address: Long, slot: Int, signature: String, vararg arguments: Any) {
            signatures[address to slot] = signature
            when (address to slot) {
                DEVICE to 38 -> {
                    val footprint = arguments[4] as MemorySegment
                    footprint.fill(0)
                    footprint.set(ValueLayout.JAVA_INT, 8, 28)
                    footprint.set(ValueLayout.JAVA_INT, 12, 2)
                    footprint.set(ValueLayout.JAVA_INT, 16, 2)
                    footprint.set(ValueLayout.JAVA_INT, 20, 1)
                    footprint.set(ValueLayout.JAVA_INT, 24, 256)
                    (arguments[5] as MemorySegment).set(ValueLayout.JAVA_INT, 0, 2)
                    (arguments[6] as MemorySegment).set(ValueLayout.JAVA_LONG, 0, 8L)
                    (arguments[7] as MemorySegment).set(ValueLayout.JAVA_LONG, 0, 512L)
                }
                DEVICE to 20, COMMAND_LIST to 46, COMMAND_LIST to 48, QUEUE to 10 -> Unit
                COMMAND_LIST to 26 -> {
                    val barrier = arguments[1] as MemorySegment
                    transitions += barrier.get(ValueLayout.JAVA_INT, 20) to
                        barrier.get(ValueLayout.JAVA_INT, 24)
                }
                COMMAND_LIST to 16 -> Unit
                READBACK to 9 -> unmapped = true
                else -> error("unexpected void call $address/$slot/$signature")
            }
        }

        override fun release(address: Long) { releases += address }
        override fun createEvent(): Long = 77L
        override fun waitForSingleObject(handle: Long, timeoutMillis: Long): Int {
            assertEquals(77L, handle)
            assertTrue(timeoutMillis in 1L..5_000L)
            return waitResult
        }
        override fun closeHandle(handle: Long): Int { closedHandles += handle; return 1 }
        override fun lastError(): Int = 5
        override fun close() = arena.close()

        private companion object {
            const val DEVICE = 1L
            const val QUEUE = 2L
            const val SWAPCHAIN = 3L
            const val SWAPCHAIN3 = 10L
            const val BACK_BUFFER = 11L
            const val ALLOCATOR = 12L
            const val COMMAND_LIST = 13L
            const val DESCRIPTOR_HEAP = 14L
            const val READBACK = 15L
            const val FENCE = 16L
        }
    }

    private companion object {
        const val DEVICE = 1L
        const val QUEUE = 2L
        const val SWAPCHAIN = 3L
    }
}
