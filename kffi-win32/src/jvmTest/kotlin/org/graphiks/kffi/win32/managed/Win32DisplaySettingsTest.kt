package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import org.graphiks.kffi.win32.generated._devicemodeW
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class Win32DisplaySettingsTest {
    @Test fun probeRejectsAnInvalidModeIndexBeforeNativeAccess() {
        val display = Win32DisplaySnapshotValue(
            monitor = 1L,
            left = 0,
            top = 0,
            right = 1920,
            bottom = 1080,
            workLeft = 0,
            workTop = 0,
            workRight = 1920,
            workBottom = 1040,
            scale = 1.0,
            modes = emptyList(),
            current = null,
        )

        assertEquals(null, display.deviceName)
        assertEquals(false, display.primary)
        assertFailsWith<IllegalArgumentException> {
            Win32DisplaySettings.probe(display, -2)
        }
        assertEquals(0x00000002, Win32DisplaySettings.CDS_TEST)
    }

    @Test fun probeNormalizesEndAndMissingErrorBeforeChange() {
        val results = listOf(
            Win32DisplayEnumerationResult.End,
            Win32DisplayEnumerationResult.Error(0),
        )

        for (result in results) {
            var changes = 0
            val failure = assertFailsWith<Win32DisplayException> {
                Arena.ofConfined().use { arena ->
                    probeDisplayMode(
                        deviceName = "DISPLAY",
                        devmode = _devicemodeW.allocate(arena),
                        modeIndex = 0,
                        port = ProbePort(result),
                    ) {
                        changes++
                        0
                    }
                }
            }

            assertEquals(Win32Displays.ERROR_GEN_FAILURE, failure.code)
            assertEquals(0, changes)
        }
    }

    @Test fun probePreservesNativeErrorBeforeChange() {
        var changes = 0

        val failure = assertFailsWith<Win32DisplayException> {
            Arena.ofConfined().use { arena ->
                probeDisplayMode(
                    deviceName = "DISPLAY",
                    devmode = _devicemodeW.allocate(arena),
                    modeIndex = 0,
                    port = ProbePort(Win32DisplayEnumerationResult.Error(1168)),
                ) {
                    changes++
                    0
                }
            }
        }

        assertEquals(1168, failure.code)
        assertEquals(0, changes)
    }

    @Test fun probeReturnsChangeResultAfterMode() {
        val result = Arena.ofConfined().use { arena ->
            probeDisplayMode(
                deviceName = "DISPLAY",
                devmode = _devicemodeW.allocate(arena),
                modeIndex = 0,
                port = ProbePort(Win32DisplayEnumerationResult.Mode),
            ) {
                Win32DisplaySettings.DISP_CHANGE_RESTART
            }
        }

        assertEquals(Win32DisplaySettings.DISP_CHANGE_RESTART, result)
    }
}

private class ProbePort(
    private val result: Win32DisplayEnumerationResult,
) : Win32DisplayModeNativePort {
    override fun enumSettings(
        device: String,
        indexOrCurrent: Int,
        devmode: MemorySegment,
    ): Win32DisplayEnumerationResult = result

    override fun changeSettings(device: String, devmode: MemorySegment, flags: Int): Int =
        error("probe test must inject its change result")

    override fun lastError(): Int = 0
}
