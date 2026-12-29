package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemorySegment
import org.graphiks.kffi.win32.generated.DefWindowProcW
import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class Win32DesktopNotificationsIntegrationTest {
    @BeforeTest fun nativeGate() {
        assumeTrue(System.getProperty("os.name").startsWith("Windows"))
        assumeTrue(System.getenv("KFFI_WIN32_INTEGRATION") == "1")
    }

    @Test
    fun cloakTopologyAndRegistrationReadbackDoNotChangeSystemState() {
        val before = displayModeSignature()
        window().use { window ->
            val cloak = Win32WindowCloaking.read(window.hwnd)
            assertEquals(cloak.flags != 0, cloak.isCloaked)

            val device = Win32DeviceNotificationRegistration.open(
                window.hwnd, Win32NotificationGuids.DEVINTERFACE_MONITOR,
            )
            device.close()
            device.close()
            val power = Win32PowerSettingRegistration.open(
                window.hwnd, Win32NotificationGuids.MONITOR_POWER_ON,
            )
            power.close()
            power.close()

            val paths = Win32DisplayConfig.snapshot()
            assumeTrue(paths.isNotEmpty(), "the current Windows session has no QDC display path")
            assertTrue(paths.any { it.targetAvailable })
            assertTrue(paths.any {
                !it.friendlyName.isNullOrBlank() || !it.monitorDevicePath.isNullOrBlank()
            })
        }
        assertEquals(before, displayModeSignature())
    }

    private fun displayModeSignature(): List<String> = Win32Displays.snapshot().map { display ->
        val mode = display.current
        "${display.monitor}:${display.deviceName}:${display.left},${display.top},${display.right},${display.bottom}:" +
            "${mode?.width}:${mode?.height}:${mode?.hz}:${mode?.bits}"
    }

    private fun window() = Win32ManagedWindow.open("Native desktop notifications") { hwnd, message, wParam, lParam ->
        DefWindowProcW(MemorySegment.ofAddress(hwnd), message, wParam, lParam)
    }
}
