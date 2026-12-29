package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import org.graphiks.kffi.win32.generated._HIDD_ATTRIBUTES
import org.graphiks.kffi.win32.generated._HIDP_CAPS
import org.graphiks.kffi.win32.generated.tagRAWINPUTDEVICELIST

class Win32HidDevicesTest {
    @Test
    fun inventoryReturnsDetachedIdentitiesAndPartialFailures() {
        val port = FakePort()
        val inventory = Win32HidDevices.snapshotForTesting(port)
        assertEquals(2, inventory.devices.size)
        assertEquals(1, inventory.gamepads.size)
        val gamepad = inventory.gamepads.single()
        assertEquals("hid-gamepad", gamepad.devicePath)
        assertEquals(1, gamepad.usagePage)
        assertEquals(5, gamepad.usage)
        assertEquals(0x045e, gamepad.vendorId)
        assertEquals(0x028e, gamepad.productId)
        assertEquals(1, gamepad.versionNumber)
        assertEquals("Microsoft", gamepad.manufacturer)
        assertEquals("Xbox Controller", gamepad.product)
        assertEquals("SERIAL42", gamepad.identity)
        val mouse = inventory.devices.first { it.devicePath == "hid-mouse" }
        assertEquals(2, mouse.usage)
        assertEquals("hid-mouse", mouse.identity)
        assertEquals(null, mouse.vendorId)
        assertEquals(listOf("attributes"), inventory.failures.map { it.operation })
        assertEquals(setOf(0x1201L, 0x1202L), port.freed.toSet())
        assertEquals(setOf(0x201L, 0x202L), port.closed.toSet())
        assertTrue(port.accessValues.all { it == 0 })
    }

    @Test
    fun openFailureIsIsolatedToItsDevice() {
        val port = FakePort().apply { failOpenPath = "hid-mouse" }
        val inventory = Win32HidDevices.snapshotForTesting(port)
        assertEquals(listOf("hid-gamepad"), inventory.devices.map { it.devicePath })
        assertEquals(1, inventory.failures.size)
        assertEquals("open", inventory.failures.single().operation)
        assertEquals("hid-mouse", inventory.failures.single().devicePath)
        assertEquals(listOf(0x201L), port.closed)
    }

    @Test
    fun capsFailureStillFreesPreparsedDataAndClosesHandle() {
        val port = FakePort().apply { failCapsPath = "hid-gamepad" }
        val inventory = Win32HidDevices.snapshotForTesting(port)
        assertEquals(listOf("hid-mouse"), inventory.devices.map { it.devicePath })
        assertTrue(inventory.failures.any { it.operation == "caps" && it.devicePath == "hid-gamepad" })
        assertTrue(port.freed.contains(0x1201L))
        assertTrue(port.closed.contains(0x201L))
    }

    private class FakePort : Win32HidNativePort {
        var failOpenPath: String? = null
        var failCapsPath: String? = null
        val accessValues = mutableListOf<Int>()
        val freed = mutableListOf<Long>()
        val closed = mutableListOf<Long>()

        override fun rawDeviceList(devices: MemorySegment, count: MemorySegment, size: Int): Int {
            assertEquals(tagRAWINPUTDEVICELIST.byteSize.toInt(), size)
            if (devices.address() == 0L) {
                count.set(ValueLayout.JAVA_INT, 0, 3)
                return 0
            }
            writeRaw(devices, 0, 0x101L, 2)
            writeRaw(devices, 1, 0x102L, 2)
            writeRaw(devices, 2, 0x103L, 0)
            count.set(ValueLayout.JAVA_INT, 0, 3)
            return 3
        }

        override fun rawDeviceInfo(device: Long, command: Int, data: MemorySegment, size: MemorySegment): Int {
            assertEquals(0x20000007, command)
            val path = pathForRaw(device)
            val characters = path.length + 1
            if (data.address() == 0L) {
                size.set(ValueLayout.JAVA_INT, 0, characters)
                return characters
            }
            assertEquals(characters, size.get(ValueLayout.JAVA_INT, 0))
            writeString(data, path)
            size.set(ValueLayout.JAVA_INT, 0, characters)
            return characters
        }

        override fun createFile(path: MemorySegment, access: Int, share: Int, disposition: Int, flags: Int): Long {
            val value = readString(path)
            accessValues += access
            assertEquals(3, share)
            assertEquals(3, disposition)
            if (value == failOpenPath) return -1L
            return if (value == "hid-gamepad") 0x201L else 0x202L
        }

        override fun closeHandle(handle: Long): Int { closed += handle; return 1 }
        override fun getPreparsedData(handle: Long, output: MemorySegment): Byte {
            output.set(ValueLayout.ADDRESS, 0, MemorySegment.ofAddress(if (handle == 0x201L) 0x1201L else 0x1202L))
            return 1
        }
        override fun freePreparsedData(data: Long): Byte { freed += data; return 1 }
        override fun getCaps(data: Long, capabilities: MemorySegment): Int {
            val path = if (data == 0x1201L) "hid-gamepad" else "hid-mouse"
            if (path == failCapsPath) return 0xc0000001.toInt()
            capabilities.fill(0)
            _HIDP_CAPS().Usage(capabilities, (if (path == "hid-gamepad") 5 else 2).toShort())
            _HIDP_CAPS().UsagePage(capabilities, 1)
            return 0x00110000
        }
        override fun getAttributes(handle: Long, attributes: MemorySegment): Byte {
            assertEquals(_HIDD_ATTRIBUTES.byteSize.toInt(), _HIDD_ATTRIBUTES().Size(attributes))
            if (handle != 0x201L) return 0
            _HIDD_ATTRIBUTES().VendorID(attributes, 0x045e.toShort())
            _HIDD_ATTRIBUTES().ProductID(attributes, 0x028e.toShort())
            _HIDD_ATTRIBUTES().VersionNumber(attributes, 1)
            return 1
        }
        override fun getManufacturerString(handle: Long, buffer: MemorySegment, length: Int): Byte =
            stringResult(handle, buffer, length, "Microsoft")
        override fun getProductString(handle: Long, buffer: MemorySegment, length: Int): Byte =
            stringResult(handle, buffer, length, "Xbox Controller")
        override fun getSerialNumberString(handle: Long, buffer: MemorySegment, length: Int): Byte =
            stringResult(handle, buffer, length, "SERIAL42")
        override fun lastError(): Int = 5

        private fun stringResult(handle: Long, buffer: MemorySegment, length: Int, value: String): Byte {
            if (handle != 0x201L) return 0
            assertEquals(512, length)
            writeString(buffer, value)
            return 1
        }

        private fun writeRaw(list: MemorySegment, index: Int, handle: Long, type: Int) {
            val item = tagRAWINPUTDEVICELIST.asSlice(list, index.toLong())
            item.fill(0)
            tagRAWINPUTDEVICELIST().hDevice(item, MemorySegment.ofAddress(handle))
            tagRAWINPUTDEVICELIST().dwType(item, type)
        }

        private fun pathForRaw(handle: Long): String = if (handle == 0x101L) "hid-gamepad" else "hid-mouse"

        private fun writeString(segment: MemorySegment, value: String) {
            segment.fill(0)
            value.forEachIndexed { index, char -> segment.set(ValueLayout.JAVA_CHAR, index * 2L, char) }
            segment.set(ValueLayout.JAVA_CHAR, value.length * 2L, '\u0000')
        }

        private fun readString(segment: MemorySegment): String {
            val result = StringBuilder()
            for (index in 0 until 4096) {
                val char = segment.get(ValueLayout.JAVA_CHAR, index * 2L)
                if (char == '\u0000') break
                result.append(char)
            }
            return result.toString()
        }
    }
}
