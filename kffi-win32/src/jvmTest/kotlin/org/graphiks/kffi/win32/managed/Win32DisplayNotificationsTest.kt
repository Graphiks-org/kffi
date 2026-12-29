package org.graphiks.kffi.win32.managed

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class Win32DisplayNotificationsTest {
    @Test
    fun displayAndSettingMessagesRequestAFreshSnapshot() {
        assertEquals(Win32DisplayNotification.DISPLAY_CHANGED,
            Win32DisplayNotifications.classify(Win32DisplayFlags.WM_DISPLAYCHANGE, 0))
        assertEquals(Win32DisplayNotification.SETTINGS_CHANGED,
            Win32DisplayNotifications.classify(Win32DisplayFlags.WM_SETTINGCHANGE, 0))
    }

    @Test
    fun deviceBroadcastsAreClassifiedWithoutReadingPayloadPointers() {
        for (reason in listOf(
            Win32DisplayFlags.DBT_DEVNODES_CHANGED,
            Win32DisplayFlags.DBT_DEVICEARRIVAL,
            Win32DisplayFlags.DBT_DEVICEREMOVECOMPLETE,
        )) {
            assertEquals(Win32DisplayNotification.DEVICES_CHANGED,
                Win32DisplayNotifications.classify(Win32DisplayFlags.WM_DEVICECHANGE, reason.toLong()))
        }
    }

    @Test
    fun unrelatedMessagesAndDeviceReasonsAreIgnored() {
        assertNull(Win32DisplayNotifications.classify(0x0400, 0))
        assertNull(Win32DisplayNotifications.classify(Win32DisplayFlags.WM_DEVICECHANGE, 0x0001))
        assertNull(Win32DisplayNotifications.classify(Win32DisplayFlags.WM_DEVICECHANGE, -1))
    }

    @Test
    fun nativeConstantsMatchTheSdkValues() {
        assertEquals(0x007E, Win32DisplayFlags.WM_DISPLAYCHANGE)
        assertEquals(0x001A, Win32DisplayFlags.WM_SETTINGCHANGE)
        assertEquals(0x0219, Win32DisplayFlags.WM_DEVICECHANGE)
        assertEquals(0x0007, Win32DisplayFlags.DBT_DEVNODES_CHANGED)
        assertEquals(0x8000, Win32DisplayFlags.DBT_DEVICEARRIVAL)
        assertEquals(0x8004, Win32DisplayFlags.DBT_DEVICEREMOVECOMPLETE)
    }
}
