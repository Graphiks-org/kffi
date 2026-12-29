package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import org.graphiks.kffi.win32.generated._DEV_BROADCAST_DEVICEINTERFACE_W

class Win32DisplayNotificationsTest {
    @Test
    fun displayAndSettingMessagesRequestAFreshSnapshot() {
        assertEquals(
            Win32DisplayNotification.DISPLAY_CHANGED,
            Win32DisplayNotifications.classify(Win32DisplayFlags.WM_DISPLAYCHANGE, 0),
        )
        assertEquals(
            Win32DisplayNotification.SETTINGS_CHANGED,
            Win32DisplayNotifications.classify(Win32DisplayFlags.WM_SETTINGCHANGE, 0),
        )
    }

    @Test
    fun deviceBroadcastsAreClassifiedWithoutReadingPayloadPointers() {
        for (reason in listOf(
            Win32DisplayFlags.DBT_DEVNODES_CHANGED,
            Win32DisplayFlags.DBT_DEVICEARRIVAL,
            Win32DisplayFlags.DBT_DEVICEREMOVECOMPLETE,
        )) {
            assertEquals(
                Win32DisplayNotification.DEVICES_CHANGED,
                Win32DisplayNotifications.classify(Win32DisplayFlags.WM_DEVICECHANGE, reason.toLong()),
            )
        }
    }

    @Test
    fun unrelatedMessagesAndDeviceReasonsAreIgnored() {
        assertNull(Win32DisplayNotifications.classify(0x0400, 0))
        assertNull(Win32DisplayNotifications.classify(Win32DisplayFlags.WM_DEVICECHANGE, 0x0001))
        assertNull(Win32DisplayNotifications.classify(Win32DisplayFlags.WM_DEVICECHANGE, -1))
        assertNull(Win32DisplayNotifications.readDeviceEvent(Win32DisplayFlags.DBT_DEVNODES_CHANGED.toLong(), 0L))
    }

    @Test
    fun nativeConstantsAndDeviceInterfaceLayoutMatchTheSdkValues() {
        assertEquals(0x007E, Win32DisplayFlags.WM_DISPLAYCHANGE)
        assertEquals(0x001A, Win32DisplayFlags.WM_SETTINGCHANGE)
        assertEquals(0x0219, Win32DisplayFlags.WM_DEVICECHANGE)
        assertEquals(0x0007, Win32DisplayFlags.DBT_DEVNODES_CHANGED)
        assertEquals(0x8000, Win32DisplayFlags.DBT_DEVICEARRIVAL)
        assertEquals(0x8004, Win32DisplayFlags.DBT_DEVICEREMOVECOMPLETE)
        assertEquals(32L, _DEV_BROADCAST_DEVICEINTERFACE_W.byteSize)
        assertEquals(12L, offset("dbcc_classguid"))
        assertEquals(28L, offset("dbcc_name"))
    }

    @Test
    fun monitorPayloadReturnsDetachedReasonAndCanonicalIdentity() {
        Arena.ofConfined().use { arena ->
            val address = payload(
                arena,
                "\\\\?\\DISPLAY#ABC#{E6F07B5F-EE97-4A90-B076-33F57BF4EAA7}",
                trailing = "\u0000\u0000",
            )

            assertEquals(
                Win32DisplayDeviceEvent(
                    Win32DisplayDeviceChange.REMOVAL,
                    "\\\\?\\display#abc#{e6f07b5f-ee97-4a90-b076-33f57bf4eaa7}",
                ),
                Win32DisplayNotifications.readDeviceEvent(
                    Win32DisplayFlags.DBT_DEVICEREMOVECOMPLETE.toLong(),
                    address,
                ),
            )
            assertEquals(
                Win32DisplayDeviceChange.ARRIVAL,
                Win32DisplayNotifications.readDeviceEvent(
                    Win32DisplayFlags.DBT_DEVICEARRIVAL.toLong(),
                    address,
                )?.change,
            )
        }
    }

    @Test
    fun otherDeviceTypesAndInterfaceGuidsAreIgnored() {
        Arena.ofConfined().use { arena ->
            assertNull(Win32DisplayNotifications.readDeviceEvent(
                Win32DisplayFlags.DBT_DEVICEARRIVAL.toLong(),
                payload(arena, deviceType = 2),
            ))
            assertNull(Win32DisplayNotifications.readDeviceEvent(
                Win32DisplayFlags.DBT_DEVICEARRIVAL.toLong(),
                payload(arena, guid = Win32NotificationGuids.DEVINTERFACE_HID, sizeOverride = 29),
            ))
        }
    }

    @Test
    fun malformedMonitorPayloadsAreRejected() {
        assertFailsWith<Win32DisplayNotificationException> {
            Win32DisplayNotifications.readDeviceEvent(
                Win32DisplayFlags.DBT_DEVICEARRIVAL.toLong(),
                0L,
            )
        }
        Arena.ofConfined().use { arena ->
            for (address in listOf(
                payload(arena, sizeOverride = 4),
                payload(arena, sizeOverride = 29),
                payload(arena, sizeOverride = 31),
                payload(arena, sizeOverride = 5_000),
                payload(arena, terminate = false),
                payload(arena, path = ""),
                payload(arena, trailing = "X"),
            )) {
                assertFailsWith<Win32DisplayNotificationException> {
                    Win32DisplayNotifications.readDeviceEvent(
                        Win32DisplayFlags.DBT_DEVICEARRIVAL.toLong(),
                        address,
                    )
                }
            }
        }
    }

    @Test
    fun identityLengthBoundaryIncludesRoomForTheTerminator() {
        Arena.ofConfined().use { arena ->
            val largest = payload(arena, path = "x".repeat(2_048))
            assertEquals(
                "x".repeat(2_048),
                Win32DisplayNotifications.readDeviceEvent(
                    Win32DisplayFlags.DBT_DEVICEARRIVAL.toLong(),
                    largest,
                )?.identity,
            )
            val oversize = payload(arena, path = "x".repeat(2_049))
            assertFailsWith<Win32DisplayNotificationException> {
                Win32DisplayNotifications.readDeviceEvent(
                    Win32DisplayFlags.DBT_DEVICEARRIVAL.toLong(),
                    oversize,
                )
            }
        }
    }
}

private fun payload(
    arena: Arena,
    path: String = "\\\\?\\DISPLAY#ABC",
    deviceType: Int = 5,
    guid: String = Win32NotificationGuids.DEVINTERFACE_MONITOR,
    sizeOverride: Int? = null,
    terminate: Boolean = true,
    trailing: String = "",
): Long {
    val nameOffset = offset("dbcc_name")
    val text = buildString {
        append(path)
        append(if (terminate) '\u0000' else 'X')
        append(trailing)
    }
    val size = (nameOffset + text.length * 2L).toInt()
    val segment = arena.allocate(size.toLong(), 4)
    segment.fill(0)
    segment.set(ValueLayout.JAVA_INT, offset("dbcc_size"), sizeOverride ?: size)
    segment.set(ValueLayout.JAVA_INT, offset("dbcc_devicetype"), deviceType)
    MemorySegment.copy(
        Win32TextComAbi.guid(arena, guid),
        0,
        segment,
        offset("dbcc_classguid"),
        16,
    )
    text.forEachIndexed { index, character ->
        segment.set(ValueLayout.JAVA_CHAR, nameOffset + index * 2L, character)
    }
    return segment.address()
}

private fun offset(name: String): Long =
    _DEV_BROADCAST_DEVICEINTERFACE_W.layout.byteOffset(MemoryLayout.PathElement.groupElement(name))
