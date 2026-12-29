package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.util.concurrent.atomic.AtomicReference
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue
import org.graphiks.kffi.win32.generated.DXGI_MODE_DESC
import org.graphiks.kffi.win32.generated.DXGI_OUTPUT_DESC

class Win32DxgiOutputTest {
    @Test
    fun outputReadbackModesAndClosestMatchAreDetached() {
        val port = FakePort()
        val output = Win32DxgiOutput(OUTPUT, port)
        val description = output.description()
        assertEquals("\\\\.\\DISPLAY1", description.deviceName)
        assertEquals(-1920, description.left)
        assertEquals(0, description.top)
        assertEquals(0, description.right)
        assertEquals(1080, description.bottom)
        assertTrue(description.attachedToDesktop)
        assertEquals(0x1234L, description.monitorAddress)

        val modes = output.modes(28)
        assertEquals(2, modes.size)
        assertEquals(1920, modes[0].width)
        assertEquals(60L, modes[0].refreshNumerator)
        assertEquals(1L, modes[0].refreshDenominator)
        assertEquals(1280, modes[1].width)
        val closest = output.findClosestMatchingMode(modes[0], DEVICE)
        assertEquals(1920, closest.width)
        assertEquals(1080, closest.height)
        assertEquals(DEVICE, port.concernedDevice)
        val unspecified = output.findClosestMatchingMode(
            Win32DxgiMode(0, 0, 0L, 0L, 0, 0, 0),
        )
        assertEquals(0, unspecified.width)
        assertEquals(0L, port.concernedDevice)

        output.close()
        output.close()
        assertEquals(listOf(OUTPUT), port.releases)
        assertFailsWith<IllegalStateException> { output.description() }
        assertFailsWith<IllegalStateException> { output.modes(28) }
    }

    @Test
    fun fullscreenSetterAndContainingOutputUseExplicitOwnership() {
        val port = FakePort()
        assertFalse(Win32DxgiSwapchainState.fullscreenState(port, SWAPCHAIN))
        port.fullscreen = true
        assertTrue(Win32DxgiSwapchainState.fullscreenState(port, SWAPCHAIN))
        Win32DxgiSwapchainState.setFullscreen(port, SWAPCHAIN, true, OUTPUT)
        assertEquals(1 to OUTPUT, port.fullscreenArguments)
        Win32DxgiSwapchainState.setFullscreen(port, SWAPCHAIN, false, 0L)
        assertEquals(0 to 0L, port.fullscreenArguments)

        val output = Win32DxgiSwapchainState.containingOutput(port, SWAPCHAIN)
        assertEquals(OUTPUT, output.address)
        output.close()
        assertEquals(listOf(OUTPUT), port.releases)
    }

    @Test
    fun outputRejectsAnotherThread() {
        val port = FakePort()
        val output = Win32DxgiOutput(OUTPUT, port)
        val failure = AtomicReference<Throwable>()
        val thread = Thread {
            try {
                output.description()
            } catch (caught: Throwable) {
                failure.set(caught)
            }
        }
        thread.start()
        thread.join()
        assertTrue(failure.get() is IllegalStateException)
        output.close()
    }

    private class FakePort : Win32DxgiNativePort {
        var fullscreen = false
        var fullscreenArguments: Pair<Int, Long>? = null
        var concernedDevice = 0L
        val releases = mutableListOf<Long>()

        override fun call(address: Long, slot: Int, signature: String, vararg arguments: Any): Int {
            when (address to slot) {
                OUTPUT to 7 -> {
                    val output = arguments[0] as MemorySegment
                    output.fill(0)
                    "\\\\.\\DISPLAY1".forEachIndexed { index, char ->
                        output.set(ValueLayout.JAVA_CHAR, index * 2L, char)
                    }
                    val rectangle = DXGI_OUTPUT_DESC().DesktopCoordinates(output)
                    rectangle.set(ValueLayout.JAVA_INT, 0, -1920)
                    rectangle.set(ValueLayout.JAVA_INT, 4, 0)
                    rectangle.set(ValueLayout.JAVA_INT, 8, 0)
                    rectangle.set(ValueLayout.JAVA_INT, 12, 1080)
                    output.set(ValueLayout.JAVA_INT, 80, 1)
                    output.set(ValueLayout.JAVA_INT, 84, 0)
                    output.set(ValueLayout.ADDRESS, 88, MemorySegment.ofAddress(0x1234))
                    return 0
                }
                OUTPUT to 8 -> {
                    val count = arguments[2] as MemorySegment
                    val modes = arguments[3] as MemorySegment
                    if (modes.address() == 0L) {
                        count.set(ValueLayout.JAVA_INT, 0, 2)
                    } else {
                        assertEquals(2, count.get(ValueLayout.JAVA_INT, 0))
                        writeMode(DXGI_MODE_DESC.asSlice(modes, 0), 1920, 1080, 60L)
                        writeMode(DXGI_MODE_DESC.asSlice(modes, 1), 1280, 720, 59L)
                        count.set(ValueLayout.JAVA_INT, 0, 2)
                    }
                    return 0
                }
                OUTPUT to 9 -> {
                    val requested = arguments[0] as MemorySegment
                    val closest = arguments[1] as MemorySegment
                    concernedDevice = (arguments[2] as MemorySegment).address()
                    MemorySegment.copy(requested, 0, closest, 0, DXGI_MODE_DESC.byteSize)
                    return 0
                }
                SWAPCHAIN to 11 -> {
                    (arguments[0] as MemorySegment).set(ValueLayout.JAVA_INT, 0, if (fullscreen) 1 else 0)
                    assertEquals(0L, (arguments[1] as MemorySegment).address())
                    return 0
                }
                SWAPCHAIN to 10 -> {
                    fullscreenArguments = (arguments[0] as Int) to (arguments[1] as MemorySegment).address()
                    return 0
                }
                SWAPCHAIN to 15 -> {
                    (arguments[0] as MemorySegment).set(ValueLayout.ADDRESS, 0, MemorySegment.ofAddress(OUTPUT))
                    return 0
                }
                else -> error("unexpected DXGI call $address/$slot/$signature")
            }
        }

        override fun release(address: Long) { releases += address }

        private fun writeMode(segment: MemorySegment, width: Int, height: Int, refresh: Long) {
            segment.fill(0)
            segment.set(ValueLayout.JAVA_INT, 0, width)
            segment.set(ValueLayout.JAVA_INT, 4, height)
            segment.set(ValueLayout.JAVA_INT, 8, refresh.toInt())
            segment.set(ValueLayout.JAVA_INT, 12, 1)
            segment.set(ValueLayout.JAVA_INT, 16, 28)
            segment.set(ValueLayout.JAVA_INT, 20, 1)
            segment.set(ValueLayout.JAVA_INT, 24, 0)
        }
    }

    private companion object {
        const val OUTPUT = 0x5000L
        const val SWAPCHAIN = 0x6000L
        const val DEVICE = 0x7000L
    }
}
