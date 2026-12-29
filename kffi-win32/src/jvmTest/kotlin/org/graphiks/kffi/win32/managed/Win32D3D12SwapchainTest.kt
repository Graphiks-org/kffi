package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue
import org.graphiks.kffi.win32.generated.D3D12_COMMAND_QUEUE_DESC
import org.graphiks.kffi.win32.generated.DXGI_RATIONAL
import org.graphiks.kffi.win32.generated.DXGI_SAMPLE_DESC
import org.graphiks.kffi.win32.generated.DXGI_SWAP_CHAIN_DESC1
import org.graphiks.kffi.win32.generated.DXGI_SWAP_CHAIN_FULLSCREEN_DESC

class Win32D3D12SwapchainTest {
    @Test
    fun generatedLayoutsMatchTheSdkAbi() {
        assertEquals(16, D3D12_COMMAND_QUEUE_DESC.byteSize)
        assertEquals(48, DXGI_SWAP_CHAIN_DESC1.byteSize)
        assertEquals(20, DXGI_SWAP_CHAIN_FULLSCREEN_DESC.byteSize)
        assertEquals(8, DXGI_RATIONAL.byteSize)
        assertEquals(8, DXGI_SAMPLE_DESC.byteSize)
        val layout = DXGI_SWAP_CHAIN_DESC1.layout
        assertEquals(0, layout.byteOffset(MemoryLayout.PathElement.groupElement("Width")))
        assertEquals(8, layout.byteOffset(MemoryLayout.PathElement.groupElement("Format")))
        assertEquals(16, layout.byteOffset(MemoryLayout.PathElement.groupElement("SampleDesc")))
        assertEquals(24, layout.byteOffset(MemoryLayout.PathElement.groupElement("BufferUsage")))
        assertEquals(28, layout.byteOffset(MemoryLayout.PathElement.groupElement("BufferCount")))
        assertEquals(32, layout.byteOffset(MemoryLayout.PathElement.groupElement("Scaling")))
        assertEquals(36, layout.byteOffset(MemoryLayout.PathElement.groupElement("SwapEffect")))
        assertEquals(40, layout.byteOffset(MemoryLayout.PathElement.groupElement("AlphaMode")))
        assertEquals(44, layout.byteOffset(MemoryLayout.PathElement.groupElement("Flags")))
    }

    @Test
    fun openPresentResizeAndCloseCertifyReadbackAndReverseRelease() {
        val port = FakePort().apply { presentResult = 0x087A0001 }
        val owner = Win32D3D12Swapchain.openForTesting(0x1000, 640, 480, port)
        assertEquals(101L, owner.deviceAddress)
        assertEquals(102L, owner.commandQueueAddress)
        assertEquals(104L, owner.swapchainAddress)
        assertEquals(640, owner.description().width)
        assertEquals(480, owner.description().height)
        assertEquals(28, owner.description().format)
        assertEquals(2, owner.description().bufferCount)
        assertTrue(port.queueDescription.all { it == 0.toByte() })
        assertEquals(16, port.queueDescription.size)
        assertEquals(0x087A0001, owner.present(1, 0))

        val resized = owner.resize(320, 200)
        assertEquals(320, resized.width)
        assertEquals(200, resized.height)
        assertEquals(listOf(0, 320, 200, 0, 0), port.resizeArguments)
        port.presentResult = 0
        assertEquals(0, owner.present(0, 0))
        owner.close()
        owner.close()

        assertTrue(owner.isClosed)
        assertEquals(listOf(104L, 103L, 102L, 101L), port.releases)
    }

    @Test
    fun creationReadbackMismatchReleasesEveryAcquiredReference() {
        val port = FakePort().apply { readbackWidthDelta = 1 }
        assertFailsWith<IllegalStateException> {
            Win32D3D12Swapchain.openForTesting(0x1000, 640, 480, port)
        }
        assertEquals(listOf(104L, 103L, 102L, 101L), port.releases)
    }

    @Test
    fun swapchainFailureReleasesOnlySuccessfullyAcquiredReferences() {
        val port = FakePort().apply { swapchainResult = 0x80004005.toInt() }
        val failure = assertFailsWith<Win32D3D12Exception> {
            Win32D3D12Swapchain.openForTesting(0x1000, 640, 480, port)
        }
        assertEquals(0x80004005.toInt(), failure.hresult)
        assertEquals(listOf(103L, 102L, 101L), port.releases)
    }

    @Test
    fun closeFailureIsNotHiddenByLaterCleanup() {
        val port = FakePort().apply { releaseFailureAddress = 103L }
        val owner = Win32D3D12Swapchain.openForTesting(0x1000, 64, 64, port)
        val failure = assertFailsWith<IllegalStateException> { owner.close() }
        assertEquals("release 103", failure.message)
        assertEquals(listOf(104L, 103L, 102L, 101L), port.releases)
        assertTrue(owner.isClosed)
    }

    @Test
    fun closedOwnerRejectsWorkWithoutMoreNativeCalls() {
        val port = FakePort()
        val owner = Win32D3D12Swapchain.openForTesting(0x1000, 64, 64, port)
        owner.close()
        port.calls.clear()
        assertFailsWith<IllegalStateException> { owner.description() }
        assertFailsWith<IllegalStateException> { owner.resize(32, 32) }
        assertFailsWith<IllegalStateException> { owner.present() }
        assertTrue(port.calls.isEmpty())
    }

    @Test
    fun invalidCreationArgumentsAreRejectedBeforeNativeAccess() {
        val port = FakePort()
        assertFailsWith<IllegalArgumentException> {
            Win32D3D12Swapchain.openForTesting(0L, 64, 64, port)
        }
        assertFailsWith<IllegalArgumentException> {
            Win32D3D12Swapchain.openForTesting(0x1000, 0, 64, port)
        }
        assertFailsWith<IllegalArgumentException> {
            Win32D3D12Swapchain.openForTesting(0x1000, 64, -1, port)
        }
        assertTrue(port.calls.isEmpty())
    }

    private class FakePort : Win32D3D12NativePort {
        var swapchainResult: Int = 0
        var presentResult: Int = 0
        var readbackWidthDelta: Int = 0
        var releaseFailureAddress: Long = 0
        var width: Int = 0
        var height: Int = 0
        var resizeArguments: List<Int> = emptyList()
        val releases = mutableListOf<Long>()
        val calls = mutableListOf<String>()
        val queueDescription = ByteArray(16)

        override fun createDevice(iid: MemorySegment, output: MemorySegment): Int {
            calls += "device"
            output.set(ValueLayout.ADDRESS, 0, MemorySegment.ofAddress(101))
            return 0
        }

        override fun createCommandQueue(
            device: Long,
            description: MemorySegment,
            iid: MemorySegment,
            output: MemorySegment,
        ): Int {
            calls += "queue:$device"
            for (index in queueDescription.indices) {
                queueDescription[index] = description.get(ValueLayout.JAVA_BYTE, index.toLong())
            }
            output.set(ValueLayout.ADDRESS, 0, MemorySegment.ofAddress(102))
            return 0
        }

        override fun createFactory(iid: MemorySegment, output: MemorySegment): Int {
            calls += "factory"
            output.set(ValueLayout.ADDRESS, 0, MemorySegment.ofAddress(103))
            return 0
        }

        override fun createSwapchain(
            factory: Long,
            commandQueue: Long,
            hwnd: Long,
            description: MemorySegment,
            output: MemorySegment,
        ): Int {
            calls += "swapchain:$factory:$commandQueue:$hwnd"
            width = description.get(ValueLayout.JAVA_INT, 0)
            height = description.get(ValueLayout.JAVA_INT, 4)
            assertEquals(28, description.get(ValueLayout.JAVA_INT, 8))
            assertEquals(1, description.get(ValueLayout.JAVA_INT, 16))
            assertEquals(0, description.get(ValueLayout.JAVA_INT, 20))
            assertEquals(0x20, description.get(ValueLayout.JAVA_INT, 24))
            assertEquals(2, description.get(ValueLayout.JAVA_INT, 28))
            assertEquals(0, description.get(ValueLayout.JAVA_INT, 32))
            assertEquals(4, description.get(ValueLayout.JAVA_INT, 36))
            assertEquals(3, description.get(ValueLayout.JAVA_INT, 40))
            assertEquals(0, description.get(ValueLayout.JAVA_INT, 44))
            output.set(ValueLayout.ADDRESS, 0, MemorySegment.ofAddress(104))
            return swapchainResult
        }

        override fun readDescription(swapchain: Long, output: MemorySegment): Int {
            calls += "read:$swapchain"
            output.reinterpret(48).fill(0)
            output.set(ValueLayout.JAVA_INT, 0, width + readbackWidthDelta)
            output.set(ValueLayout.JAVA_INT, 4, height)
            output.set(ValueLayout.JAVA_INT, 8, 28)
            output.set(ValueLayout.JAVA_INT, 16, 1)
            output.set(ValueLayout.JAVA_INT, 24, 0x20)
            output.set(ValueLayout.JAVA_INT, 28, 2)
            output.set(ValueLayout.JAVA_INT, 36, 4)
            output.set(ValueLayout.JAVA_INT, 40, 3)
            readbackWidthDelta = 0
            return 0
        }

        override fun resizeBuffers(
            swapchain: Long,
            bufferCount: Int,
            width: Int,
            height: Int,
            format: Int,
            flags: Int,
        ): Int {
            calls += "resize:$swapchain"
            resizeArguments = listOf(bufferCount, width, height, format, flags)
            this.width = width
            this.height = height
            return 0
        }

        override fun present(swapchain: Long, syncInterval: Int, flags: Int): Int {
            calls += "present:$swapchain:$syncInterval:$flags"
            return presentResult
        }

        override fun release(address: Long) {
            calls += "release:$address"
            releases += address
            if (address == releaseFailureAddress) throw IllegalStateException("release $address")
        }
    }
}
