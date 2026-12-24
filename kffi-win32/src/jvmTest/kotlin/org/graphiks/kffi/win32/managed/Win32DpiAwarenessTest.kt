package org.graphiks.kffi.win32.managed

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class Win32DpiAwarenessTest {
    @Test fun perMonitorV2UsesTheSdkContextValue() {
        assertEquals(-4L, Win32DpiAwareness.PER_MONITOR_AWARE_V2.raw)
    }

    @Test fun nullContextsAreRejectedBeforeNativeAccess() {
        assertFailsWith<IllegalArgumentException> {
            Win32DpiAwareness.setThreadContext(Win32DpiContext(0L))
        }
        assertFailsWith<IllegalArgumentException> {
            Win32DpiAwareness.areEqual(Win32DpiContext(0L), Win32DpiAwareness.PER_MONITOR_AWARE_V2)
        }
    }
}
