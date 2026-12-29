package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.win32.generated.CloseHandle
import org.graphiks.kffi.win32.generated.CreateFileW
import org.graphiks.kffi.win32.generated.GetLastError
import org.graphiks.kffi.win32.generated.GetRawInputDeviceInfoW
import org.graphiks.kffi.win32.generated.GetRawInputDeviceList
import org.graphiks.kffi.win32.generated.HidD_FreePreparsedData
import org.graphiks.kffi.win32.generated.HidD_GetAttributes
import org.graphiks.kffi.win32.generated.HidD_GetManufacturerString
import org.graphiks.kffi.win32.generated.HidD_GetPreparsedData
import org.graphiks.kffi.win32.generated.HidD_GetProductString
import org.graphiks.kffi.win32.generated.HidD_GetSerialNumberString
import org.graphiks.kffi.win32.generated.HidP_GetCaps
import org.graphiks.kffi.win32.generated._HIDD_ATTRIBUTES
import org.graphiks.kffi.win32.generated._HIDP_CAPS
import org.graphiks.kffi.win32.generated.init
import org.graphiks.kffi.win32.generated.tagRAWINPUTDEVICELIST

public class Win32HidException(public val errorCode: Int, public val operation: String) :
    RuntimeException("HID $operation error $errorCode")

public data class Win32HidDevice(
    public val devicePath: String,
    public val usagePage: Int,
    public val usage: Int,
    public val vendorId: Int?,
    public val productId: Int?,
    public val versionNumber: Int?,
    public val manufacturer: String?,
    public val product: String?,
    public val serialNumber: String?,
) {
    public val isGamepad: Boolean
        get() = usagePage == 0x01 && (usage == 0x04 || usage == 0x05)

    /** Serial number when supplied, otherwise the device-interface path; never an XInput slot. */
    public val identity: String
        get() = serialNumber?.takeIf { it.isNotBlank() } ?: devicePath
}

public data class Win32HidDeviceFailure(
    public val devicePath: String?,
    public val operation: String,
    public val errorCode: Int,
)

public class Win32HidInventory internal constructor(
    devices: List<Win32HidDevice>,
    failures: List<Win32HidDeviceFailure>,
) {
    public val devices: List<Win32HidDevice> = devices.toList()
    public val failures: List<Win32HidDeviceFailure> = failures.toList()
    public val gamepads: List<Win32HidDevice> get() = devices.filter { it.isGamepad }
}

internal interface Win32HidNativePort {
    fun rawDeviceList(devices: MemorySegment, count: MemorySegment, size: Int): Int
    fun rawDeviceInfo(device: Long, command: Int, data: MemorySegment, size: MemorySegment): Int
    fun createFile(path: MemorySegment, access: Int, share: Int, disposition: Int, flags: Int): Long
    fun closeHandle(handle: Long): Int
    fun getPreparsedData(handle: Long, output: MemorySegment): Byte
    fun freePreparsedData(data: Long): Byte
    fun getCaps(data: Long, capabilities: MemorySegment): Int
    fun getAttributes(handle: Long, attributes: MemorySegment): Byte
    fun getManufacturerString(handle: Long, buffer: MemorySegment, length: Int): Byte
    fun getProductString(handle: Long, buffer: MemorySegment, length: Int): Byte
    fun getSerialNumberString(handle: Long, buffer: MemorySegment, length: Int): Byte
    fun lastError(): Int
}

internal object Win32HidGeneratedPort : Win32HidNativePort {
    @Suppress("unused") private val loaded = init()
    override fun rawDeviceList(devices: MemorySegment, count: MemorySegment, size: Int): Int =
        GetRawInputDeviceList(devices, count, size)
    override fun rawDeviceInfo(device: Long, command: Int, data: MemorySegment, size: MemorySegment): Int =
        GetRawInputDeviceInfoW(MemorySegment.ofAddress(device), command, data, size)
    override fun createFile(path: MemorySegment, access: Int, share: Int, disposition: Int, flags: Int): Long =
        CreateFileW(path, access, share, MemorySegment.NULL, disposition, flags, MemorySegment.NULL).address()
    override fun closeHandle(handle: Long): Int = CloseHandle(MemorySegment.ofAddress(handle))
    override fun getPreparsedData(handle: Long, output: MemorySegment): Byte =
        HidD_GetPreparsedData(MemorySegment.ofAddress(handle), output)
    override fun freePreparsedData(data: Long): Byte = HidD_FreePreparsedData(MemorySegment.ofAddress(data))
    override fun getCaps(data: Long, capabilities: MemorySegment): Int =
        HidP_GetCaps(MemorySegment.ofAddress(data), capabilities)
    override fun getAttributes(handle: Long, attributes: MemorySegment): Byte =
        HidD_GetAttributes(MemorySegment.ofAddress(handle), attributes)
    override fun getManufacturerString(handle: Long, buffer: MemorySegment, length: Int): Byte =
        HidD_GetManufacturerString(MemorySegment.ofAddress(handle), buffer, length)
    override fun getProductString(handle: Long, buffer: MemorySegment, length: Int): Byte =
        HidD_GetProductString(MemorySegment.ofAddress(handle), buffer, length)
    override fun getSerialNumberString(handle: Long, buffer: MemorySegment, length: Int): Byte =
        HidD_GetSerialNumberString(MemorySegment.ofAddress(handle), buffer, length)
    override fun lastError(): Int = GetLastError()
}

public object Win32HidDevices {
    private const val RIM_TYPEHID = 2
    private const val RIDI_DEVICENAME = 0x20000007
    private const val MAX_RAW_DEVICES = 4096
    private const val MAX_PATH_CHARACTERS = 2048
    private const val STRING_BYTES = 512
    private const val FILE_SHARE_READ_WRITE = 3
    private const val OPEN_EXISTING = 3
    private const val FILE_ATTRIBUTE_NORMAL = 0x80

    @JvmStatic
    public fun snapshot(): Win32HidInventory {
        check(Win32ControlWindow.isSupported()) { "HID inventory requires Windows" }
        return snapshotInternal(Win32HidGeneratedPort)
    }

    internal fun snapshotForTesting(port: Win32HidNativePort): Win32HidInventory = snapshotInternal(port)

    private fun snapshotInternal(port: Win32HidNativePort): Win32HidInventory = Arena.ofConfined().use { arena ->
        val count = arena.allocate(ValueLayout.JAVA_INT)
        val initial = port.rawDeviceList(MemorySegment.NULL, count, tagRAWINPUTDEVICELIST.byteSize.toInt())
        if (initial == -1) throw Win32HidException(port.lastError(), "device-list")
        val expected = count.get(ValueLayout.JAVA_INT, 0)
        check(expected in 0..MAX_RAW_DEVICES) { "raw input returned an unreasonable device count" }
        if (expected == 0) return@use Win32HidInventory(emptyList(), emptyList())
        val list = tagRAWINPUTDEVICELIST.allocateArray(expected.toLong(), arena)
        val actual = port.rawDeviceList(list, count, tagRAWINPUTDEVICELIST.byteSize.toInt())
        if (actual == -1) throw Win32HidException(port.lastError(), "device-list")
        check(actual in 0..expected) { "raw input device list grew during readback" }
        val devices = ArrayList<Win32HidDevice>()
        val failures = ArrayList<Win32HidDeviceFailure>()
        for (index in 0 until actual) {
            val item = tagRAWINPUTDEVICELIST.asSlice(list, index.toLong())
            if (tagRAWINPUTDEVICELIST().dwType(item) != RIM_TYPEHID) continue
            val rawHandle = tagRAWINPUTDEVICELIST().hDevice(item).address()
            if (rawHandle == 0L) continue
            var path: String? = null
            try {
                path = readDevicePath(arena, port, rawHandle)
                devices += readDevice(arena, port, path, failures)
            } catch (failure: Win32HidException) {
                failures += Win32HidDeviceFailure(path, failure.operation, failure.errorCode)
            }
        }
        Win32HidInventory(devices, failures)
    }

    private fun readDevicePath(arena: Arena, port: Win32HidNativePort, rawHandle: Long): String {
        val size = arena.allocate(ValueLayout.JAVA_INT)
        val initial = port.rawDeviceInfo(rawHandle, RIDI_DEVICENAME, MemorySegment.NULL, size)
        val requiredCharacters = size.get(ValueLayout.JAVA_INT, 0)
        if (initial == -1 || requiredCharacters <= 0 || requiredCharacters > MAX_PATH_CHARACTERS) {
            throw Win32HidException(port.lastError(), "device-path")
        }
        val data = arena.allocate(Math.multiplyExact(requiredCharacters, 2).toLong(), 2)
        size.set(ValueLayout.JAVA_INT, 0, requiredCharacters)
        val writtenCharacters = port.rawDeviceInfo(rawHandle, RIDI_DEVICENAME, data, size)
        if (writtenCharacters == -1 || writtenCharacters <= 0 || writtenCharacters > requiredCharacters) {
            throw Win32HidException(port.lastError(), "device-path")
        }
        return readWideString(data, requiredCharacters)
    }

    private fun readDevice(
        arena: Arena,
        port: Win32HidNativePort,
        path: String,
        failures: MutableList<Win32HidDeviceFailure>,
    ): Win32HidDevice {
        val nativePath = arena.allocate((path.length + 1) * 2L, 2)
        path.forEachIndexed { index, char -> nativePath.set(ValueLayout.JAVA_CHAR, index * 2L, char) }
        nativePath.set(ValueLayout.JAVA_CHAR, path.length * 2L, '\u0000')
        val handle = port.createFile(nativePath, 0, FILE_SHARE_READ_WRITE, OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL)
        if (handle == 0L || handle == -1L) throw Win32HidException(port.lastError(), "open")
        var preparsed = 0L
        try {
            val preparsedOutput = arena.allocate(ValueLayout.ADDRESS)
            if (port.getPreparsedData(handle, preparsedOutput) == 0.toByte()) {
                throw Win32HidException(port.lastError(), "preparsed-data")
            }
            preparsed = preparsedOutput.get(ValueLayout.ADDRESS, 0).address()
            if (preparsed == 0L) throw Win32HidException(port.lastError(), "preparsed-data")
            val capabilities = _HIDP_CAPS.allocate(arena)
            val status = port.getCaps(preparsed, capabilities)
            if (status < 0) throw Win32HidException(status, "caps")
            val usage = _HIDP_CAPS().Usage(capabilities).toInt() and 0xffff
            val usagePage = _HIDP_CAPS().UsagePage(capabilities).toInt() and 0xffff

            var vendorId: Int? = null
            var productId: Int? = null
            var versionNumber: Int? = null
            val attributes = _HIDD_ATTRIBUTES.allocate(arena)
            attributes.fill(0)
            _HIDD_ATTRIBUTES().Size(attributes, _HIDD_ATTRIBUTES.byteSize.toInt())
            if (port.getAttributes(handle, attributes) == 0.toByte()) {
                failures += Win32HidDeviceFailure(path, "attributes", port.lastError())
            } else {
                vendorId = _HIDD_ATTRIBUTES().VendorID(attributes).toInt() and 0xffff
                productId = _HIDD_ATTRIBUTES().ProductID(attributes).toInt() and 0xffff
                versionNumber = _HIDD_ATTRIBUTES().VersionNumber(attributes).toInt() and 0xffff
            }
            return Win32HidDevice(
                devicePath = path,
                usagePage = usagePage,
                usage = usage,
                vendorId = vendorId,
                productId = productId,
                versionNumber = versionNumber,
                manufacturer = readOptionalString(arena) { buffer, length ->
                    port.getManufacturerString(handle, buffer, length)
                },
                product = readOptionalString(arena) { buffer, length ->
                    port.getProductString(handle, buffer, length)
                },
                serialNumber = readOptionalString(arena) { buffer, length ->
                    port.getSerialNumberString(handle, buffer, length)
                },
            )
        } finally {
            if (preparsed != 0L && port.freePreparsedData(preparsed) == 0.toByte()) {
                failures += Win32HidDeviceFailure(path, "free-preparsed-data", port.lastError())
            }
            if (port.closeHandle(handle) == 0) {
                failures += Win32HidDeviceFailure(path, "close", port.lastError())
            }
        }
    }

    private fun readOptionalString(
        arena: Arena,
        read: (MemorySegment, Int) -> Byte,
    ): String? {
        val buffer = arena.allocate(STRING_BYTES.toLong(), 2)
        buffer.fill(0)
        if (read(buffer, STRING_BYTES) == 0.toByte()) return null
        return readWideString(buffer, STRING_BYTES / 2).ifBlank { null }
    }
}

private fun readWideString(segment: MemorySegment, capacity: Int): String {
    val content = StringBuilder(capacity)
    for (index in 0 until capacity) {
        val char = segment.get(ValueLayout.JAVA_CHAR, index * 2L)
        if (char == '\u0000') break
        content.append(char)
    }
    return content.toString()
}
