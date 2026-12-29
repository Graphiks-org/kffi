package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.graphiks.kffi.win32.generated.POWERBROADCAST_SETTING

class Win32DesktopNotificationsTest {
    @Test
    fun cloakReadbackUsesCloakedAttributeAndPreservesRawFlags() {
        val port = FakePort().apply { cloakFlags = 3 }
        val cloak = Win32WindowCloaking.readForTesting(0x1000, port)
        assertEquals(14, port.attribute)
        assertEquals(4, port.attributeSize)
        assertTrue(cloak.application)
        assertTrue(cloak.shell)
        assertFalse(cloak.inherited)
        assertTrue(cloak.isCloaked)
        assertEquals(3, cloak.flags)
    }

    @Test
    fun registrationOwnersCopyGuidsAndCloseIdempotently() {
        val port = FakePort()
        val device = Win32DeviceNotificationRegistration.openForTesting(
            0x1000, Win32NotificationGuids.DEVINTERFACE_MONITOR, port,
        )
        assertEquals(0x1000L, port.deviceHwnd)
        assertEquals(32, port.filterSize)
        assertEquals(5, port.deviceType)
        assertEquals(Win32NotificationGuids.DEVINTERFACE_MONITOR, port.deviceGuid)
        device.close()
        device.close()
        assertEquals(listOf(0x1111L), port.unregisteredDevices)

        val power = Win32PowerSettingRegistration.openForTesting(
            0x1000, Win32NotificationGuids.MONITOR_POWER_ON, port,
        )
        assertEquals(Win32NotificationGuids.MONITOR_POWER_ON, port.powerGuid)
        power.close()
        power.close()
        assertEquals(listOf(0x2222L), port.unregisteredPowers)
    }

    @Test
    fun unregisterFailureIsTypedAndNotRetried() {
        val port = FakePort().apply { unregisterResult = 0 }
        val registration = Win32DeviceNotificationRegistration.openForTesting(
            0x1000, Win32NotificationGuids.DEVINTERFACE_HID, port,
        )
        val failure = assertFailsWith<Win32NotificationException> { registration.close() }
        assertEquals(5, failure.errorCode)
        assertTrue(registration.isClosed)
        registration.close()
        assertEquals(1, port.unregisteredDevices.size)
    }

    @Test
    fun powerClassificationDoesNotTreatQueriesAsTransitions() {
        assertEquals(Win32PowerTransition.SUSPEND,
            Win32PowerNotifications.classify(Win32PowerNotifications.WM_POWERBROADCAST,
                Win32PowerNotifications.PBT_APMSUSPEND))
        assertEquals(Win32PowerTransition.RESUME_AUTOMATIC,
            Win32PowerNotifications.classify(Win32PowerNotifications.WM_POWERBROADCAST,
                Win32PowerNotifications.PBT_APMRESUMEAUTOMATIC))
        assertNull(Win32PowerNotifications.classify(Win32PowerNotifications.WM_POWERBROADCAST, 0L))
        assertNull(Win32PowerNotifications.classify(0, Win32PowerNotifications.PBT_APMSUSPEND))
    }

    @Test
    fun powerSettingPayloadIsBoundedAndDetached() {
        Arena.ofConfined().use { arena ->
            val native = POWERBROADCAST_SETTING.allocate(arena)
            native.fill(0)
            MemorySegment.copy(Win32TextComAbi.guid(arena, Win32NotificationGuids.CONSOLE_DISPLAY_STATE),
                0, native, 0, 16)
            val dataOffset = POWERBROADCAST_SETTING.layout.byteOffset(
                MemoryLayout.PathElement.groupElement("Data"),
            )
            native.set(ValueLayout.JAVA_INT, 16, 3)
            native.set(ValueLayout.JAVA_BYTE, dataOffset, 1)
            native.set(ValueLayout.JAVA_BYTE, dataOffset + 1, 2)
            native.set(ValueLayout.JAVA_BYTE, dataOffset + 2, 3)
            val change = Win32PowerNotifications.readSettingChange(native.address())
            assertEquals(Win32NotificationGuids.CONSOLE_DISPLAY_STATE, change.powerSetting)
            assertEquals(listOf<Byte>(1, 2, 3), change.copyData().toList())
            native.set(ValueLayout.JAVA_BYTE, dataOffset, 9)
            assertEquals(listOf<Byte>(1, 2, 3), change.copyData().toList())
            val copy = change.copyData()
            copy[0] = 8
            assertEquals(listOf<Byte>(1, 2, 3), change.copyData().toList())
        }
    }

    private class FakePort : Win32DesktopNativePort {
        var cloakFlags = 0
        var attribute = 0
        var attributeSize = 0
        var unregisterResult = 1
        var deviceHwnd = 0L
        var filterSize = 0
        var deviceType = 0
        var deviceGuid = ""
        var powerGuid = ""
        val unregisteredDevices = mutableListOf<Long>()
        val unregisteredPowers = mutableListOf<Long>()

        override fun getWindowAttribute(hwnd: Long, attribute: Int, output: MemorySegment, size: Int): Int {
            this.attribute = attribute
            attributeSize = size
            output.set(ValueLayout.JAVA_INT, 0, cloakFlags)
            return 0
        }
        override fun registerDevice(hwnd: Long, filter: MemorySegment, flags: Int): Long {
            deviceHwnd = hwnd
            filterSize = filter.get(ValueLayout.JAVA_INT, 0)
            deviceType = filter.get(ValueLayout.JAVA_INT, 4)
            deviceGuid = Win32TextComAbi.guidText(filter.asSlice(12, 16))
            return 0x1111L
        }
        override fun unregisterDevice(handle: Long): Int {
            unregisteredDevices += handle
            return unregisterResult
        }
        override fun registerPower(hwnd: Long, guideline: MemorySegment, flags: Int): Long {
            powerGuid = Win32TextComAbi.guidText(guideline)
            return 0x2222L
        }
        override fun unregisterPower(handle: Long): Int {
            unregisteredPowers += handle
            return unregisterResult
        }
        override fun lastError(): Int = 5
    }
}
