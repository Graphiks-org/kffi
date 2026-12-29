package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemorySegment
import org.graphiks.kffi.win32.generated.DefWindowProcW
import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class Win32D3D12SwapchainIntegrationTest {
    @BeforeTest fun nativeGate() {
        assumeTrue(System.getProperty("os.name").startsWith("Windows"))
        assumeTrue(System.getenv("KFFI_WIN32_INTEGRATION") == "1")
    }

    @Test
    fun windowedSwapchainPresentsAndResizesWithoutChangingDisplayModes() {
        val before = displayModeSignature()
        window().use { window ->
            val properties = Win32WindowProperties.read(window.hwnd)
            assertTrue(properties.clientWidth > 0 && properties.clientHeight > 0)
            Win32D3D12Swapchain.open(window.hwnd, properties.clientWidth, properties.clientHeight).use { owner ->
                val initial = owner.description()
                assertEquals(properties.clientWidth, initial.width)
                assertEquals(properties.clientHeight, initial.height)
                assertEquals(Win32D3D12Swapchain.FORMAT_RGBA8_UNORM, initial.format)
                assertEquals(Win32D3D12Swapchain.BUFFER_COUNT, initial.bufferCount)
                assertTrue(owner.deviceAddress != 0L)
                assertTrue(owner.commandQueueAddress != 0L)
                assertTrue(owner.swapchainAddress != 0L)
                assertTrue(owner.present(0, 0) >= 0)

                val targetWidth = (properties.clientWidth - 16).coerceAtLeast(1)
                val targetHeight = (properties.clientHeight - 16).coerceAtLeast(1)
                val resized = owner.resize(targetWidth, targetHeight)
                assertEquals(targetWidth, resized.width)
                assertEquals(targetHeight, resized.height)
                assertTrue(owner.present(0, 0) >= 0)
            }
        }
        assertEquals(before, displayModeSignature())
    }

    @Test
    fun clearedFramesAreReadBackAndRecreatedWithoutChangingDisplayModes() {
        val before = displayModeSignature()
        window().use { window ->
            val properties = Win32WindowProperties.read(window.hwnd)
            fun verify(clear: Win32D3D12ClearColor, expected: Win32D3D12Pixel) {
                Win32D3D12Swapchain.open(window.hwnd, properties.clientWidth, properties.clientHeight).use { owner ->
                    val frame = owner.readClearedFrame(clear)
                    assertEquals(properties.clientWidth, frame.width)
                    assertEquals(properties.clientHeight, frame.height)
                    assertTrue(frame.sourceRowPitch >= frame.width * 4)
                    assertEquals(frame.width * frame.height * 4, frame.copyBytes().size)
                    assertEquals(expected, frame.pixel(0, 0))
                    assertEquals(expected, frame.pixel(frame.width - 1, 0))
                    assertEquals(expected, frame.pixel(0, frame.height - 1))
                    assertEquals(expected, frame.pixel(frame.width - 1, frame.height - 1))
                    assertEquals(expected, frame.pixel(frame.width / 2, frame.height / 2))
                    assertTrue(owner.present(0, 0) >= 0)
                }
            }

            verify(Win32D3D12ClearColor(1.0f, 0.0f, 0.0f, 1.0f), Win32D3D12Pixel(255, 0, 0, 255))
            // A fresh owner exercises close/open recreation on the same HWND.
            verify(Win32D3D12ClearColor(0.0f, 1.0f, 0.0f, 1.0f), Win32D3D12Pixel(0, 255, 0, 255))
        }
        assertEquals(before, displayModeSignature())
    }

    @Test
    fun outputModesAndFullscreenStateAreReadWithoutApplyingModes() {
        val before = displayModeSignature()
        window().use { window ->
            val properties = Win32WindowProperties.read(window.hwnd)
            Win32D3D12Swapchain.open(window.hwnd, properties.clientWidth, properties.clientHeight).use { owner ->
                assertFalse(owner.fullscreenState())
                owner.containingOutput().use { output ->
                    val description = output.description()
                    assertTrue(description.deviceName.isNotBlank())
                    assertTrue(description.monitorAddress != 0L)
                    val modes = output.modes(owner.description().format)
                    assertTrue(modes.isNotEmpty())
                    val current = owner.description()
                    val closest = output.findClosestMatchingMode(
                        Win32DxgiMode(current.width, current.height, 60L, 1L, current.format, 0, 0),
                    )
                    assertTrue(closest.width > 0 && closest.height > 0)
                    assertTrue(closest.refreshDenominator != 0L)
                }
                assertFalse(owner.fullscreenState())
            }
        }
        assertEquals(before, displayModeSignature())
    }

    private fun displayModeSignature(): List<String> = Win32Displays.snapshot().map { display ->
        val mode = display.current
        "${display.monitor}:${display.deviceName}:${display.left},${display.top},${display.right},${display.bottom}:" +
            "${mode?.width}:${mode?.height}:${mode?.hz}:${mode?.bits}"
    }

    private fun window() = Win32ManagedWindow.open("Native D3D12 swapchain") { hwnd, message, wParam, lParam ->
        DefWindowProcW(MemorySegment.ofAddress(hwnd), message, wParam, lParam)
    }
}
