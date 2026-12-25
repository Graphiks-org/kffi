package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemorySegment
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import org.graphiks.kffi.win32.generated.DefWindowProcW
import org.junit.jupiter.api.Assumptions.assumeTrue

class Win32ExclusiveWindowPresentationIntegrationTest {
    @BeforeTest
    fun nativeGate() {
        assumeTrue(System.getProperty("os.name").startsWith("Windows"))
        assumeTrue(System.getenv("KFFI_WIN32_INTEGRATION") == "1")
    }

    @Test
    fun hiddenPresentationRoundTripRestoresOwnedWindowAndReleasesGuard() {
        Win32ManagedWindow.open("exclusive-presentation") { hwnd, message, wParam, lParam ->
            DefWindowProcW(MemorySegment.ofAddress(hwnd), message, wParam, lParam)
        }.use { window ->
            val hwnd = window.hwnd
            val initialProperties = Win32WindowProperties.read(hwnd)
            val initialPlacement = Win32WindowPlacement.read(hwnd)
            val initialTopmost = Win32WindowOperations.readTopmost(hwnd)
            assertFalse(initialProperties.visible)
            assertFalse(initialTopmost)
            var lease: Win32ExclusiveWindowPresentationLease? = null
            try {
                val opened = assertIs<Win32WindowPresentationOpenResult.Opened>(
                    Win32ExclusiveWindowPresentationServices.open(hwnd),
                )
                lease = opened.lease
                assertEquals(initialProperties, lease.initial.properties)
                assertEquals(initialPlacement.normalPosition, lease.initial.placement.normalPosition)
                assertEquals(initialTopmost, lease.initial.topmost)
                assertIs<Win32WindowPresentationOpenResult.DuplicateWindowLease>(
                    Win32ExclusiveWindowPresentationServices.open(hwnd),
                )
                val targetExtendedStyle = initialProperties.extendedStyle and 0x00020301.inv()
                val target = Win32WindowPresentationTarget(
                    bounds = Win32WindowRect(
                        initialProperties.outer.x + 16,
                        initialProperties.outer.y + 16,
                        320,
                        240,
                    ),
                    style = (initialProperties.style and 0x00CF0000.inv()) or Int.MIN_VALUE,
                    extendedStyle = targetExtendedStyle,
                    visible = false,
                    topmost = (targetExtendedStyle and 0x00000008) != 0,
                )

                val presentation = lease.present(target)
                val presented = assertIs<Win32WindowPresentationResult.Presented>(
                    presentation,
                    "presentation=$presentation target=$target",
                )

                assertEquals(target.bounds, presented.readback.properties.outer)
                assertEquals(target.style, presented.readback.properties.style)
                assertEquals(target.extendedStyle, presented.readback.properties.extendedStyle)
                assertFalse(presented.readback.properties.visible)
                assertFalse(presented.readback.topmost)
                val restored = assertIs<Win32WindowPresentationRestoreResult.Restored>(
                    lease.restore(),
                )
                assertRestored(restored.readback, lease.initial)
                val closed = assertIs<Win32WindowPresentationCloseResult.Terminated>(lease.close())
                assertIs<Win32WindowPresentationTerminalRestoration.Restored>(closed.restoration)
                val reopened = assertIs<Win32WindowPresentationOpenResult.Opened>(
                    Win32ExclusiveWindowPresentationServices.open(hwnd),
                )
                lease = reopened.lease
                val reclosed = assertIs<Win32WindowPresentationCloseResult.Terminated>(lease.close())
                assertIs<Win32WindowPresentationTerminalRestoration.Restored>(reclosed.restoration)
            } finally {
                val close = lease?.close()
                if (close !is Win32WindowPresentationCloseResult.Terminated ||
                    close.restoration !is Win32WindowPresentationTerminalRestoration.Restored
                ) {
                    restoreDefensively(hwnd, initialProperties, initialPlacement, initialTopmost)
                }
                assertInitialState(hwnd, initialProperties, initialPlacement, initialTopmost)
            }
        }
    }
}

private fun restoreDefensively(
    hwnd: Long,
    properties: Win32WindowSnapshot,
    placement: Win32PlacementValue,
    topmost: Boolean,
) {
    val port = Win32WindowPresentationNativePort.native
    port.setStyle(hwnd, properties.style)
    port.writePlacement(hwnd, placement)
    port.setExtendedStyle(hwnd, properties.extendedStyle)
    port.setTopmost(hwnd, topmost)
    port.setVisible(hwnd, properties.visible)
}

private fun assertInitialState(
    hwnd: Long,
    properties: Win32WindowSnapshot,
    placement: Win32PlacementValue,
    topmost: Boolean,
) {
    val current = Win32WindowPresentationNativePort.native.read(hwnd)
    assertEquals(properties.style, current.properties.style)
    assertEquals(properties.extendedStyle, current.properties.extendedStyle)
    assertEquals(properties.visible, current.properties.visible)
    assertEquals(properties.clientWidth, current.properties.clientWidth)
    assertEquals(properties.clientHeight, current.properties.clientHeight)
    assertEquals(placement.normalPosition, current.placement.normalPosition)
    assertEquals(topmost, current.topmost)
}

private fun assertRestored(
    actual: Win32WindowPresentationReadback,
    initial: Win32WindowPresentationSnapshot,
) {
    assertEquals(initial.placement.normalPosition, actual.placement.normalPosition)
    assertEquals(initial.properties.style, actual.properties.style)
    assertEquals(initial.properties.extendedStyle, actual.properties.extendedStyle)
    assertEquals(initial.properties.visible, actual.properties.visible)
    assertEquals(initial.properties.clientWidth, actual.properties.clientWidth)
    assertEquals(initial.properties.clientHeight, actual.properties.clientHeight)
    assertEquals(initial.topmost, actual.topmost)
}
