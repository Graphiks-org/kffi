package org.graphiks.kffi.win32.managed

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
}
