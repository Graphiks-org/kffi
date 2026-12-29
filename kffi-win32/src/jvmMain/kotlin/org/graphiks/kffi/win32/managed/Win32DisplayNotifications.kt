package org.graphiks.kffi.win32.managed

/** Native messages after which the display inventory must be sampled again. */
public enum class Win32DisplayNotification {
    DISPLAY_CHANGED,
    DEVICES_CHANGED,
    SETTINGS_CHANGED,
}

/**
 * Classifies display-topology messages without dereferencing their lParam payload.
 *
 * Device arrival/removal can concern a non-display device. Consumers must take a
 * fresh [Win32Displays.snapshot] and compare portable values instead of assuming
 * that every classified message changed a monitor. DBT_DEVNODES_CHANGED is
 * broadcast to top-level windows and needs no device-notification registration.
 */
public object Win32DisplayNotifications {
    @JvmStatic
    public fun classify(message: Int, wParam: Long): Win32DisplayNotification? = when (message) {
        Win32DisplayFlags.WM_DISPLAYCHANGE -> Win32DisplayNotification.DISPLAY_CHANGED
        Win32DisplayFlags.WM_SETTINGCHANGE -> Win32DisplayNotification.SETTINGS_CHANGED
        Win32DisplayFlags.WM_DEVICECHANGE -> when (wParam) {
            Win32DisplayFlags.DBT_DEVNODES_CHANGED.toLong(),
            Win32DisplayFlags.DBT_DEVICEARRIVAL.toLong(),
            Win32DisplayFlags.DBT_DEVICEREMOVECOMPLETE.toLong(),
            -> Win32DisplayNotification.DEVICES_CHANGED
            else -> null
        }
        else -> null
    }
}
