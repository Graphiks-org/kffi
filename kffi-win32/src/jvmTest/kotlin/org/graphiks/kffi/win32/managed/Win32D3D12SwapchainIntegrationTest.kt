package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemorySegment
import org.graphiks.kffi.win32.generated.DefWindowProcW
import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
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

    private fun displayModeSignature(): List<String> = Win32Displays.snapshot().map { display ->
        val mode = display.current
        "${display.monitor}:${display.deviceName}:${display.left},${display.top},${display.right},${display.bottom}:" +
            "${mode?.width}:${mode?.height}:${mode?.hz}:${mode?.bits}"
    }

    private fun window() = Win32ManagedWindow.open("Native D3D12 swapchain") { hwnd, message, wParam, lParam ->
        DefWindowProcW(MemorySegment.ofAddress(hwnd), message, wParam, lParam)
    }
}
