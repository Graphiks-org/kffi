package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.win32.generated.DwmGetWindowAttribute
import org.graphiks.kffi.win32.generated.GetLastError
import org.graphiks.kffi.win32.generated.POWERBROADCAST_SETTING
import org.graphiks.kffi.win32.generated.RegisterDeviceNotificationW
import org.graphiks.kffi.win32.generated.RegisterPowerSettingNotification
import org.graphiks.kffi.win32.generated.UnregisterDeviceNotification
import org.graphiks.kffi.win32.generated.UnregisterPowerSettingNotification
import org.graphiks.kffi.win32.generated._DEV_BROADCAST_DEVICEINTERFACE_W
import org.graphiks.kffi.win32.generated.init

public class Win32DwmException(public val hresult: Int) :
    RuntimeException("DWM failure 0x${hresult.toUInt().toString(16)}")

public class Win32NotificationException(public val errorCode: Int) :
    RuntimeException("Win32 notification error $errorCode")

/** Raw DWMWA_CLOAKED flags; power state is deliberately not inferred from them. */
public data class Win32WindowCloak(public val flags: Int) {
    public val application: Boolean get() = flags and 0x1 != 0
    public val shell: Boolean get() = flags and 0x2 != 0
    public val inherited: Boolean get() = flags and 0x4 != 0
    public val isCloaked: Boolean get() = flags != 0
}

public enum class Win32PowerTransition {
    SUSPEND,
    RESUME_CRITICAL,
    RESUME_SUSPEND,
    RESUME_STANDBY,
    RESUME_AUTOMATIC,
}

/** A detached PBT_POWERSETTINGCHANGE payload. */
public class Win32PowerSettingChange internal constructor(
    public val powerSetting: String,
    private val content: ByteArray,
) {
    public val dataSize: Int get() = content.size
    public fun copyData(): ByteArray = content.copyOf()
}

public object Win32NotificationGuids {
    public const val DEVINTERFACE_MONITOR: String = "e6f07b5f-ee97-4a90-b076-33f57bf4eaa7"
    public const val DEVINTERFACE_HID: String = "4d1e55b2-f16f-11cf-88cb-001111000030"
    public const val MONITOR_POWER_ON: String = "02731015-4510-4526-99e6-e5a17ebd1aea"
    public const val CONSOLE_DISPLAY_STATE: String = "6fe69556-704a-47a0-8f24-c28d936fda47"
}

internal interface Win32DesktopNativePort {
    fun getWindowAttribute(hwnd: Long, attribute: Int, output: MemorySegment, size: Int): Int
    fun registerDevice(hwnd: Long, filter: MemorySegment, flags: Int): Long
    fun unregisterDevice(handle: Long): Int
    fun registerPower(hwnd: Long, guideline: MemorySegment, flags: Int): Long
    fun unregisterPower(handle: Long): Int
    fun lastError(): Int
}

internal object Win32DesktopGeneratedPort : Win32DesktopNativePort {
    @Suppress("unused") private val loaded = init()
    override fun getWindowAttribute(hwnd: Long, attribute: Int, output: MemorySegment, size: Int): Int =
        DwmGetWindowAttribute(MemorySegment.ofAddress(hwnd), attribute, output, size)
    override fun registerDevice(hwnd: Long, filter: MemorySegment, flags: Int): Long =
        RegisterDeviceNotificationW(MemorySegment.ofAddress(hwnd), filter, flags).address()
    override fun unregisterDevice(handle: Long): Int = UnregisterDeviceNotification(MemorySegment.ofAddress(handle))
    override fun registerPower(hwnd: Long, guideline: MemorySegment, flags: Int): Long =
        RegisterPowerSettingNotification(MemorySegment.ofAddress(hwnd), guideline, flags).address()
    override fun unregisterPower(handle: Long): Int = UnregisterPowerSettingNotification(MemorySegment.ofAddress(handle))
    override fun lastError(): Int = GetLastError()
}

public object Win32WindowCloaking {
    private const val DWMWA_CLOAKED = 14

    @JvmStatic
    public fun read(hwnd: Long): Win32WindowCloak {
        check(Win32ControlWindow.isSupported()) { "DWM cloaking requires Windows" }
        return readInternal(hwnd, Win32DesktopGeneratedPort)
    }

    internal fun readForTesting(hwnd: Long, port: Win32DesktopNativePort): Win32WindowCloak =
        readInternal(hwnd, port)

    private fun readInternal(hwnd: Long, port: Win32DesktopNativePort): Win32WindowCloak {
        require(hwnd != 0L) { "hwnd must be non-zero" }
        return Arena.ofConfined().use { arena ->
            val output = arena.allocate(ValueLayout.JAVA_INT)
            val result = port.getWindowAttribute(hwnd, DWMWA_CLOAKED, output, 4)
            if (result < 0) throw Win32DwmException(result)
            Win32WindowCloak(output.get(ValueLayout.JAVA_INT, 0))
        }
    }
}

public object Win32PowerNotifications {
    public const val WM_POWERBROADCAST: Int = 0x0218
    public const val PBT_APMSUSPEND: Long = 0x0004L
    public const val PBT_APMRESUMECRITICAL: Long = 0x0006L
    public const val PBT_APMRESUMESUSPEND: Long = 0x0007L
    public const val PBT_APMRESUMESTANDBY: Long = 0x0008L
    public const val PBT_APMRESUMEAUTOMATIC: Long = 0x0012L
    public const val PBT_POWERSETTINGCHANGE: Long = 0x8013L
    private const val MAX_SETTING_BYTES = 4096

    /** Classifies actual suspend/resume transitions, not queries or occlusion. */
    @JvmStatic
    public fun classify(message: Int, wParam: Long): Win32PowerTransition? {
        if (message != WM_POWERBROADCAST) return null
        return when (wParam) {
            PBT_APMSUSPEND -> Win32PowerTransition.SUSPEND
            PBT_APMRESUMECRITICAL -> Win32PowerTransition.RESUME_CRITICAL
            PBT_APMRESUMESUSPEND -> Win32PowerTransition.RESUME_SUSPEND
            PBT_APMRESUMESTANDBY -> Win32PowerTransition.RESUME_STANDBY
            PBT_APMRESUMEAUTOMATIC -> Win32PowerTransition.RESUME_AUTOMATIC
            else -> null
        }
    }

    /** Reads the current message payload on the receiving window thread. */
    @JvmStatic
    public fun readSettingChange(lParam: Long): Win32PowerSettingChange {
        require(lParam != 0L) { "lParam must point to a current POWERBROADCAST_SETTING" }
        val layout = POWERBROADCAST_SETTING.layout
        val dataOffset = layout.byteOffset(MemoryLayout.PathElement.groupElement("Data"))
        val header = MemorySegment.ofAddress(lParam).reinterpret(dataOffset + 1)
        val length = header.get(ValueLayout.JAVA_INT,
            layout.byteOffset(MemoryLayout.PathElement.groupElement("DataLength")))
        require(length in 0..MAX_SETTING_BYTES) { "power setting payload is unreasonably large" }
        val payload = MemorySegment.ofAddress(lParam).reinterpret(dataOffset + length)
        val content = ByteArray(length)
        if (length > 0) MemorySegment.copy(payload, dataOffset, MemorySegment.ofArray(content), 0, length.toLong())
        return Win32PowerSettingChange(Win32TextComAbi.guidText(payload), content)
    }
}

/** One owned HDEVNOTIFY for a device-interface class on a caller-owned HWND. */
public class Win32DeviceNotificationRegistration private constructor(
    private val handle: Long,
    private val port: Win32DesktopNativePort,
) : AutoCloseable {
    private val thread = Thread.currentThread()
    public var isClosed: Boolean = false
        private set

    override fun close() {
        check(thread === Thread.currentThread()) { "device notification close is thread-confined" }
        if (isClosed) return
        isClosed = true
        if (port.unregisterDevice(handle) == 0) throw Win32NotificationException(port.lastError())
    }

    public companion object {
        @JvmStatic
        public fun open(hwnd: Long, interfaceClassGuid: String): Win32DeviceNotificationRegistration {
            check(Win32ControlWindow.isSupported()) { "device notifications require Windows" }
            return openInternal(hwnd, interfaceClassGuid, Win32DesktopGeneratedPort)
        }

        internal fun openForTesting(hwnd: Long, interfaceClassGuid: String, port: Win32DesktopNativePort) =
            openInternal(hwnd, interfaceClassGuid, port)

        private fun openInternal(hwnd: Long, interfaceClassGuid: String, port: Win32DesktopNativePort) =
            Arena.ofConfined().use { arena ->
                require(hwnd != 0L) { "hwnd must be non-zero" }
                val filter = _DEV_BROADCAST_DEVICEINTERFACE_W.allocate(arena)
                filter.fill(0)
                filter.set(ValueLayout.JAVA_INT, 0, _DEV_BROADCAST_DEVICEINTERFACE_W.byteSize.toInt())
                filter.set(ValueLayout.JAVA_INT, 4, 5) // DBT_DEVTYP_DEVICEINTERFACE
                MemorySegment.copy(Win32TextComAbi.guid(arena, interfaceClassGuid), 0, filter, 12, 16)
                val handle = port.registerDevice(hwnd, filter, 0) // DEVICE_NOTIFY_WINDOW_HANDLE
                if (handle == 0L) throw Win32NotificationException(port.lastError())
                Win32DeviceNotificationRegistration(handle, port)
            }
    }
}

/** One owned HPOWERNOTIFY for a caller-selected power-setting GUID. */
public class Win32PowerSettingRegistration private constructor(
    private val handle: Long,
    private val port: Win32DesktopNativePort,
) : AutoCloseable {
    private val thread = Thread.currentThread()
    public var isClosed: Boolean = false
        private set

    override fun close() {
        check(thread === Thread.currentThread()) { "power notification close is thread-confined" }
        if (isClosed) return
        isClosed = true
        if (port.unregisterPower(handle) == 0) throw Win32NotificationException(port.lastError())
    }

    public companion object {
        @JvmStatic
        public fun open(hwnd: Long, powerSettingGuid: String): Win32PowerSettingRegistration {
            check(Win32ControlWindow.isSupported()) { "power notifications require Windows" }
            return openInternal(hwnd, powerSettingGuid, Win32DesktopGeneratedPort)
        }

        internal fun openForTesting(hwnd: Long, powerSettingGuid: String, port: Win32DesktopNativePort) =
            openInternal(hwnd, powerSettingGuid, port)

        private fun openInternal(hwnd: Long, powerSettingGuid: String, port: Win32DesktopNativePort) =
            Arena.ofConfined().use { arena ->
                require(hwnd != 0L) { "hwnd must be non-zero" }
                val handle = port.registerPower(hwnd, Win32TextComAbi.guid(arena, powerSettingGuid), 0)
                if (handle == 0L) throw Win32NotificationException(port.lastError())
                Win32PowerSettingRegistration(handle, port)
            }
    }
}
