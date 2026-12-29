package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.win32.generated._DEV_BROADCAST_DEVICEINTERFACE_W

/** Native messages after which the display inventory must be sampled again. */
public enum class Win32DisplayNotification {
    DISPLAY_CHANGED,
    DEVICES_CHANGED,
    SETTINGS_CHANGED,
}

/** The device-broadcast reason for a monitor interface presence transition. */
public enum class Win32DisplayDeviceChange {
    ARRIVAL,
    REMOVAL,
}

/** A detached monitor presence notification copied while its native payload was valid. */
public data class Win32DisplayDeviceEvent(
    public val change: Win32DisplayDeviceChange,
    public val identity: String,
)

/** A malformed monitor device-broadcast payload. */
public class Win32DisplayNotificationException(message: String, cause: Throwable? = null) :
    RuntimeException(message, cause)

/**
 * Classifies display-topology messages without dereferencing their lParam payload.
 *
 * Device arrival/removal can concern a non-display device. Consumers must take a
 * fresh [Win32Displays.snapshot] and compare portable values instead of assuming
 * that every classified message changed a monitor. DBT_DEVNODES_CHANGED is
 * broadcast to top-level windows and needs no device-notification registration.
 * For arrival/removal, [readDeviceEvent] also copies the monitor interface identity.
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

    /**
     * Copies a monitor arrival/removal reason and canonical interface identity from a current
     * WM_DEVICECHANGE payload. Other reasons, device types and interface GUIDs return null.
     * The pointer is dereferenced only during this call and is never retained. The caller must
     * invoke this synchronously inside the owning WNDPROC with the lParam supplied by Windows and
     * contain [Win32DisplayNotificationException] at that native callback boundary.
     */
    @JvmStatic
    public fun readDeviceEvent(wParam: Long, lParam: Long): Win32DisplayDeviceEvent? {
        val change = when (wParam) {
            Win32DisplayFlags.DBT_DEVICEARRIVAL.toLong() -> Win32DisplayDeviceChange.ARRIVAL
            Win32DisplayFlags.DBT_DEVICEREMOVECOMPLETE.toLong() -> Win32DisplayDeviceChange.REMOVAL
            else -> return null
        }
        val identity = readMonitorIdentity(lParam) ?: return null
        return Win32DisplayDeviceEvent(change, identity)
    }

    private fun readMonitorIdentity(lParam: Long): String? {
        if (lParam == 0L) invalid("lParam must point to a current device-broadcast payload")
        val prefix = MemorySegment.ofAddress(lParam).reinterpret(HEADER_PREFIX_BYTES)
        val size = prefix.get(ValueLayout.JAVA_INT, SIZE_OFFSET).toUInt().toLong()
        val deviceType = prefix.get(ValueLayout.JAVA_INT, TYPE_OFFSET)
        if (size < HEADER_PREFIX_BYTES) invalid("the device-broadcast payload size is invalid: $size")
        if (deviceType != DEVICE_INTERFACE_TYPE) return null
        if (size < NAME_OFFSET) invalid("the device-interface header is truncated: $size")

        val header = MemorySegment.ofAddress(lParam).reinterpret(NAME_OFFSET)
        val monitorInterface = Arena.ofConfined().use { arena ->
            val expected = Win32TextComAbi.guid(arena, Win32NotificationGuids.DEVINTERFACE_MONITOR)
            (0 until GUID_BYTES).all { index ->
                header.get(ValueLayout.JAVA_BYTE, CLASS_GUID_OFFSET + index.toLong()) ==
                    expected.get(ValueLayout.JAVA_BYTE, index.toLong())
            }
        }
        if (!monitorInterface) return null
        if (size < MIN_DEVICE_INTERFACE_BYTES || size > MAX_PAYLOAD_BYTES ||
            (size - NAME_OFFSET) % 2L != 0L
        ) {
            invalid("the monitor device-interface payload size is invalid: $size")
        }

        val payload = MemorySegment.ofAddress(lParam).reinterpret(size)
        val characterCount = ((size - NAME_OFFSET) / 2L).toInt()
        val content = StringBuilder(characterCount)
        var terminated = false
        for (index in 0 until characterCount) {
            val character = payload.get(ValueLayout.JAVA_CHAR, NAME_OFFSET + index * 2L)
            if (terminated) {
                if (character != '\u0000') {
                    invalid("the monitor device-interface payload has trailing data")
                }
            } else if (character == '\u0000') {
                terminated = true
            } else {
                content.append(character)
            }
        }
        if (!terminated) invalid("the monitor device-interface name is not null-terminated")
        return try {
            Win32DisplayIdentity.canonical(content.toString())
        } catch (error: IllegalArgumentException) {
            throw Win32DisplayNotificationException("the monitor device-interface identity is invalid", error)
        }
    }

    private fun invalid(message: String): Nothing =
        throw Win32DisplayNotificationException(message)

    private const val DEVICE_INTERFACE_TYPE = 5
    private const val GUID_BYTES = 16
    private const val HEADER_PREFIX_BYTES = 8L
    private val SIZE_OFFSET = offset("dbcc_size")
    private val TYPE_OFFSET = offset("dbcc_devicetype")
    private val CLASS_GUID_OFFSET = offset("dbcc_classguid")
    private val NAME_OFFSET = offset("dbcc_name")
    private val MIN_DEVICE_INTERFACE_BYTES = NAME_OFFSET + 2L
    private val MAX_PAYLOAD_BYTES = NAME_OFFSET +
        (Win32DisplayIdentity.MAX_IDENTITY_LENGTH + 1L) * 2L

    private fun offset(name: String): Long =
        _DEV_BROADCAST_DEVICEINTERFACE_W.layout.byteOffset(MemoryLayout.PathElement.groupElement(name))
}
