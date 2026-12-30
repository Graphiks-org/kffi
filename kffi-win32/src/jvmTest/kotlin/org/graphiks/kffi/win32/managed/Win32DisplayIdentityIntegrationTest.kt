package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.win32.generated.DefWindowProcW
import org.graphiks.kffi.win32.generated.SendMessageW
import org.graphiks.kffi.win32.generated._DEV_BROADCAST_DEVICEINTERFACE_W
import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertSame

class Win32DisplayIdentityIntegrationTest {
    @BeforeTest
    fun nativeGate() {
        assumeTrue(System.getProperty("os.name").startsWith("Windows"))
        assumeTrue(System.getenv("KFFI_WIN32_INTEGRATION") == "1")
    }

    @Test
    fun realInventoryJoinsQdcAndGdiWithoutChangingDisplayState() {
        val before = inventorySignature()
        val topology = Win32DisplayConfig.snapshotCurrentDatabase().topologyId
        assumeTrue(topology != DISPLAYCONFIG_TOPOLOGY_CLONE, "clone topology is outside this native scenario")
        val identified = Win32Displays.snapshotWithIdentities()
        val paths = Win32DisplayConfig.snapshotWithSourceNames(activeOnly = true)

        assertEquals(paths.count { it.isEligibleActivePath() }, identified.size)
        assertEquals(identified.size, identified.map { it.identity }.distinct().size)
        for (identifiedDisplay in identified) {
            val path = paths.single {
                it.isEligibleActivePath() &&
                    it.sourceDeviceName.equals(identifiedDisplay.deviceName, ignoreCase = true)
            }
            val devicePath = assertNotNull(path.path.monitorDevicePath)
            assertEquals(Win32DisplayIdentity.canonical(devicePath), identifiedDisplay.identity)
        }
        assertEquals(before, inventorySignature())
    }

    @Test
    fun realPathNotificationPayloadIsCopiedInsideAnOwnedWindowCallback() {
        val devicePath = Win32DisplayConfig.snapshotWithSourceNames(activeOnly = true)
            .firstNotNullOfOrNull { path ->
                path.path.monitorDevicePath?.takeIf {
                    path.isEligibleActivePath() && it.isNotBlank()
                }
            }
        assumeTrue(devicePath != null, "the current topology exposes no eligible monitor interface path")
        val presentPath = checkNotNull(devicePath)
        val expected = Win32DisplayIdentity.canonical(presentPath)
        val copied = ArrayList<Win32DisplayDeviceEvent?>()
        var callbackThread: Thread? = null
        var callbackFailure: Throwable? = null
        Arena.ofConfined().use { arena ->
            val payload = payload(arena, presentPath)
            Win32ManagedWindow.open("KFFI display identity notification") { hwnd, message, wParam, lParam ->
                if (message == Win32DisplayFlags.WM_DEVICECHANGE &&
                    (wParam == Win32DisplayFlags.DBT_DEVICEARRIVAL.toLong() ||
                        wParam == Win32DisplayFlags.DBT_DEVICEREMOVECOMPLETE.toLong())
                ) {
                    try {
                        copied += Win32DisplayNotifications.readDeviceEvent(wParam, lParam)
                        callbackThread = Thread.currentThread()
                    } catch (error: Throwable) {
                        callbackFailure = error
                    }
                }
                DefWindowProcW(MemorySegment.ofAddress(hwnd), message, wParam, lParam)
            }.use { window ->
                for (reason in listOf(
                    Win32DisplayFlags.DBT_DEVICEARRIVAL,
                    Win32DisplayFlags.DBT_DEVICEREMOVECOMPLETE,
                )) {
                    SendMessageW(
                        MemorySegment.ofAddress(window.hwnd),
                        Win32DisplayFlags.WM_DEVICECHANGE,
                        reason.toLong(),
                        payload.address(),
                    )
                }
            }
        }

        assertNull(callbackFailure)
        assertEquals(
            listOf(Win32DisplayDeviceChange.ARRIVAL, Win32DisplayDeviceChange.REMOVAL),
            copied.map { it?.change },
        )
        assertEquals(listOf(expected, expected), copied.map { it?.identity })
        assertSame(Thread.currentThread(), callbackThread)
    }

    private fun inventorySignature(): List<String> = Win32Displays.snapshot().map { display ->
        val current = display.current
        "${display.monitor}|${display.deviceName}|${display.left},${display.top},${display.right},${display.bottom}|" +
            "${display.scale}|${display.modes.size}|${current?.width}x${current?.height}@${current?.hz}/${current?.bits}"
    }
}

private fun Win32DisplayConfigPathObservation.isEligibleActivePath(): Boolean =
    path.targetAvailable &&
        path.pathFlags and DISPLAYCONFIG_PATH_ACTIVE != 0 &&
        path.sourceStatusFlags and DISPLAYCONFIG_SOURCE_IN_USE != 0 &&
        path.targetStatusFlags and DISPLAYCONFIG_TARGET_IN_USE != 0

private fun payload(arena: Arena, path: String): MemorySegment {
    val nameOffset = offset("dbcc_name")
    val size = nameOffset + (path.length + 1) * 2L
    val segment = arena.allocate(size, 4)
    segment.fill(0)
    segment.set(ValueLayout.JAVA_INT, offset("dbcc_size"), size.toInt())
    segment.set(ValueLayout.JAVA_INT, offset("dbcc_devicetype"), 5)
    MemorySegment.copy(
        Win32TextComAbi.guid(arena, Win32NotificationGuids.DEVINTERFACE_MONITOR),
        0,
        segment,
        offset("dbcc_classguid"),
        16,
    )
    path.forEachIndexed { index, character ->
        segment.set(ValueLayout.JAVA_CHAR, nameOffset + index * 2L, character)
    }
    return segment
}

private fun offset(name: String): Long =
    _DEV_BROADCAST_DEVICEINTERFACE_W.layout.byteOffset(MemoryLayout.PathElement.groupElement(name))
