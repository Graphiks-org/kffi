package org.graphiks.kffi.win32.managed

import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import org.junit.jupiter.api.Assumptions.assumeTrue

class Win32DisplayModeLeaseIntegrationTest {
    @BeforeTest
    fun nativeGate() {
        assumeTrue(System.getProperty("os.name").startsWith("Windows"))
        assumeTrue(System.getenv("KFFI_WIN32_INTEGRATION") == "1")
    }

    @Test
    fun enumeratedTargetResolvesAndProbesWithoutChangingCurrentMode() {
        val before = Win32Displays.snapshot()
        val display = before.first { it.primary }
        val current = assertNotNull(display.current)
        val candidate = assertNotNull(
            display.modes.firstOrNull {
                it.width == current.width && it.height == current.height &&
                    it.hz == current.hz && it.bits == current.bits
            },
            "the current mode must have an enumerated native identity",
        )

        val resolution = Win32DisplaySettings.resolveModeForTesting(display, candidate)

        assertEquals(candidate.key, resolution.target.key)
        assertTrue(
            resolution.target.matches(resolution.initial),
            "fields selected by the enumerated target must match the current DEVMODE",
        )
        val restoration = resolution.initial.withFields(
            resolution.initial.fields or resolution.target.fields,
        )
        assertTrue(restoration.matches(resolution.initial))
        val probe = Win32DisplaySettings.probe(display, display.modes.indexOf(candidate))
        assertEquals(Win32DisplaySettings.DISP_CHANGE_SUCCESSFUL, probe)

        val after = Win32Displays.snapshot()
        assertEquals(before.map(::displayRecord), after.map(::displayRecord))
        val currentAfter = readNativeDisplayMode(
            Win32DisplayModeNativePort.native,
            assertNotNull(display.deviceName),
            display.monitor,
            Win32DisplayFlags.ENUM_CURRENT_SETTINGS,
            Win32DisplayModeOperation.Readback,
        )
        assertTrue(
            resolution.initial.currentSnapshotEquals(currentAfter),
            "resolution and CDS_TEST must leave every copied current-mode field unchanged",
        )
    }
}

private data class ModeRecord(
    val key: Long,
    val width: Int,
    val height: Int,
    val hz: Int,
    val bits: Int,
)

private data class DisplayRecord(
    val monitor: Long,
    val deviceName: String?,
    val primary: Boolean,
    val left: Int,
    val top: Int,
    val right: Int,
    val bottom: Int,
    val modes: List<ModeRecord>,
    val current: ModeRecord?,
)

private fun modeRecord(mode: Win32DisplayModeValue): ModeRecord = ModeRecord(
    key = mode.key,
    width = mode.width,
    height = mode.height,
    hz = mode.hz,
    bits = mode.bits,
)

private fun displayRecord(display: Win32DisplaySnapshotValue): DisplayRecord = DisplayRecord(
    monitor = display.monitor,
    deviceName = display.deviceName,
    primary = display.primary,
    left = display.left,
    top = display.top,
    right = display.right,
    bottom = display.bottom,
    modes = display.modes.map(::modeRecord),
    current = display.current?.let(::modeRecord),
)
