package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.win32.generated.ChangeDisplaySettingsExW
import org.graphiks.kffi.win32.generated.GetLastError
import org.graphiks.kffi.win32.generated.GetMonitorInfoW
import org.graphiks.kffi.win32.generated._devicemodeW

/** Display-mode probing and owned apply/restore operations. */
public object Win32DisplaySettings {
    public const val CDS_TEST: Int = 0x00000002
    public const val CDS_FULLSCREEN: Int = 0x00000004
    public const val DISP_CHANGE_SUCCESSFUL: Int = 0
    public const val DISP_CHANGE_RESTART: Int = 1

    private val modeBroker = Win32DisplayModeBroker(Win32DisplayModeNativePort.native)

    /**
     * Applies an exact enumerated mode and returns its owned restoration lease.
     *
     * The target must be a member of [display]'s mode list. It is re-resolved and probed with
     * [CDS_TEST] before a real `CDS_FULLSCREEN` write.
     * Every opened or recovery lease must be released and certified `Restored` by its caller.
     */
    public fun openLease(
        display: Win32DisplaySnapshotValue,
        target: Win32DisplayModeValue,
    ): Win32DisplayModeLeaseOpenResult {
        requireWin32Input()
        return modeBroker.open(display, target, Thread.currentThread())
    }

    /** Read-only native resolution used by the integration coverage; it never applies a mode. */
    internal fun resolveModeForTesting(
        display: Win32DisplaySnapshotValue,
        target: Win32DisplayModeValue,
    ): Win32DisplayModeResolution = resolveNativeDisplayMode(
        display,
        target,
        Win32DisplayModeNativePort.native,
    )

    /**
     * Validates an enumerated mode with CDS_TEST. This never applies the mode.
     * [modeIndex] is an enumeration index or [Win32DisplayFlags.ENUM_CURRENT_SETTINGS].
     */
    public fun probe(display: Win32DisplaySnapshotValue, modeIndex: Int): Int {
        require(modeIndex >= 0 || modeIndex == Win32DisplayFlags.ENUM_CURRENT_SETTINGS) {
            "modeIndex must be nonnegative or ENUM_CURRENT_SETTINGS"
        }
        requireWin32Input()
        return Arena.ofConfined().use { arena ->
            val deviceName = readDeviceName(arena, display.monitor)
            val device = wideString(arena, deviceName)
            val devmode = _devicemodeW.allocate(arena)
            devmode.set(
                ValueLayout.JAVA_SHORT,
                Win32Displays.DEVMODE_SIZE_OFFSET,
                _devicemodeW.byteSize.toShort(),
            )
            probeDisplayMode(
                deviceName = deviceName,
                devmode = devmode,
                modeIndex = modeIndex,
                port = Win32DisplayModeNativePort.native,
            ) {
                ChangeDisplaySettingsExW(
                    device,
                    devmode,
                    MemorySegment.NULL,
                    CDS_TEST,
                    MemorySegment.NULL,
                )
            }
        }
    }

    private fun readDeviceName(arena: Arena, monitor: Long): String {
        val info = arena.allocate(Win32Displays.MONITORINFOEXW_BYTE_SIZE, 4)
        info.set(ValueLayout.JAVA_INT, 0, Win32Displays.MONITORINFOEXW_BYTE_SIZE.toInt())
        if (GetMonitorInfoW(MemorySegment.ofAddress(monitor), info) == 0) {
            throw Win32DisplayException(GetLastError())
        }
        val characters = ArrayList<Char>(Win32Displays.CCHDEVICENAME)
        for (index in 0 until Win32Displays.CCHDEVICENAME) {
            val character = info.get(
                ValueLayout.JAVA_CHAR,
                Win32Displays.SZ_DEVICE_OFFSET + index * 2L,
            )
            if (character == '\u0000') break
            characters += character
        }
        check(characters.isNotEmpty()) { "monitor device name is empty" }
        return characters.joinToString("")
    }

    private fun wideString(arena: Arena, value: String): MemorySegment {
        val result = arena.allocate((value.length + 1L) * 2L, 2)
        value.forEachIndexed { index, character ->
            result.set(ValueLayout.JAVA_CHAR, index * 2L, character)
        }
        result.set(ValueLayout.JAVA_CHAR, value.length * 2L, '\u0000')
        return result
    }
}

internal fun probeDisplayMode(
    deviceName: String,
    devmode: MemorySegment,
    modeIndex: Int,
    port: Win32DisplayModeNativePort,
    change: () -> Int,
): Int {
    when (val result = port.enumSettings(deviceName, modeIndex, devmode)) {
        Win32DisplayEnumerationResult.Mode -> Unit
        Win32DisplayEnumerationResult.End -> {
            throw Win32DisplayException(Win32Displays.ERROR_GEN_FAILURE)
        }
        is Win32DisplayEnumerationResult.Error -> {
            throw Win32DisplayException(
                result.code.takeIf { it != 0 } ?: Win32Displays.ERROR_GEN_FAILURE,
            )
        }
    }
    val result = change()
    return when (result) {
        Win32DisplaySettings.DISP_CHANGE_SUCCESSFUL,
        Win32DisplaySettings.DISP_CHANGE_RESTART,
        -> result
        else -> throw Win32DisplayException(result)
    }
}
