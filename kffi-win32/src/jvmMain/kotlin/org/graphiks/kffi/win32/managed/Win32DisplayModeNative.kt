package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.nio.ByteBuffer
import java.nio.ByteOrder
import org.graphiks.kffi.win32.generated.ChangeDisplaySettingsExW
import org.graphiks.kffi.win32.generated._devicemodeW

internal object Win32DisplayModeFieldMarks {
    const val POSITION: Int = 0x00000020
    const val DISPLAY_ORIENTATION: Int = 0x00000080
    const val FORM_NAME: Int = 0x00010000
    const val LOG_PIXELS: Int = 0x00020000
    const val BITS_PER_PEL: Int = 0x00040000
    const val PELS_WIDTH: Int = 0x00080000
    const val PELS_HEIGHT: Int = 0x00100000
    const val DISPLAY_FLAGS: Int = 0x00200000
    const val DISPLAY_FREQUENCY: Int = 0x00400000
    const val ICM_METHOD: Int = 0x00800000
    const val ICM_INTENT: Int = 0x01000000
    const val MEDIA_TYPE: Int = 0x02000000
    const val DITHER_TYPE: Int = 0x04000000
    const val PANNING_WIDTH: Int = 0x08000000
    const val PANNING_HEIGHT: Int = 0x10000000
    const val DISPLAY_FIXED_OUTPUT: Int = 0x20000000

    val REQUIRED_MODE_FIELDS: Int = BITS_PER_PEL or PELS_WIDTH or PELS_HEIGHT
}

private const val DEVMODE_FIELDS_OFFSET: Int = 72
private const val DEVMODE_DRIVER_EXTRA_OFFSET: Int = 70
private const val DEVMODE_POSITION_X_OFFSET: Int = 76
private const val DEVMODE_POSITION_Y_OFFSET: Int = 80
private const val DEVMODE_ORIENTATION_OFFSET: Int = 84
private const val DEVMODE_FIXED_OUTPUT_OFFSET: Int = 88
private const val DEVMODE_FORM_NAME_OFFSET: Int = 102
private const val DEVMODE_FORM_NAME_CHARACTERS: Int = 32
private const val DEVMODE_LOG_PIXELS_OFFSET: Int = 166
private const val DEVMODE_DISPLAY_FLAGS_OFFSET: Int = 180
private const val DEVMODE_ICM_METHOD_OFFSET: Int = 188
private const val DEVMODE_ICM_INTENT_OFFSET: Int = 192
private const val DEVMODE_MEDIA_TYPE_OFFSET: Int = 196
private const val DEVMODE_DITHER_TYPE_OFFSET: Int = 200
private const val DEVMODE_PANNING_WIDTH_OFFSET: Int = 212
private const val DEVMODE_PANNING_HEIGHT_OFFSET: Int = 216
private const val ERROR_INVALID_PARAMETER: Int = 87

private val DEVMODE_BYTE_SIZE: Int = _devicemodeW.byteSize.toInt()
private val DEVMODE_BITS_OFFSET: Int = Win32Displays.DEVMODE_BITS_OFFSET.toInt()
private val DEVMODE_WIDTH_OFFSET: Int = Win32Displays.DEVMODE_PELSW_OFFSET.toInt()
private val DEVMODE_HEIGHT_OFFSET: Int = Win32Displays.DEVMODE_PELSH_OFFSET.toInt()
private val DEVMODE_FREQUENCY_OFFSET: Int = Win32Displays.DEVMODE_HZ_OFFSET.toInt()

/** An owned DEVMODEW copy. Native memory never escapes this value. */
internal class Win32NativeDisplayMode private constructor(
    val key: Long,
    private val bytes: ByteArray,
) {
    val size: Int get() = unsignedShort(Win32Displays.DEVMODE_SIZE_OFFSET.toInt())
    val driverExtra: Int get() = unsignedShort(DEVMODE_DRIVER_EXTRA_OFFSET)
    val fields: Int get() = int(DEVMODE_FIELDS_OFFSET)
    val positionX: Int get() = int(DEVMODE_POSITION_X_OFFSET)
    val positionY: Int get() = int(DEVMODE_POSITION_Y_OFFSET)
    val orientation: Int get() = int(DEVMODE_ORIENTATION_OFFSET)
    val fixedOutput: Int get() = int(DEVMODE_FIXED_OUTPUT_OFFSET)
    val logPixels: Int get() = unsignedShort(DEVMODE_LOG_PIXELS_OFFSET)
    val bits: Int get() = int(DEVMODE_BITS_OFFSET)
    val width: Int get() = int(DEVMODE_WIDTH_OFFSET)
    val height: Int get() = int(DEVMODE_HEIGHT_OFFSET)
    val displayFlags: Int get() = int(DEVMODE_DISPLAY_FLAGS_OFFSET)
    val hz: Int get() = int(DEVMODE_FREQUENCY_OFFSET)
    val icmMethod: Int get() = int(DEVMODE_ICM_METHOD_OFFSET)
    val icmIntent: Int get() = int(DEVMODE_ICM_INTENT_OFFSET)
    val mediaType: Int get() = int(DEVMODE_MEDIA_TYPE_OFFSET)
    val ditherType: Int get() = int(DEVMODE_DITHER_TYPE_OFFSET)
    val panningWidth: Int get() = int(DEVMODE_PANNING_WIDTH_OFFSET)
    val panningHeight: Int get() = int(DEVMODE_PANNING_HEIGHT_OFFSET)

    val formName: String
        get() {
            val characters = ArrayList<Char>(DEVMODE_FORM_NAME_CHARACTERS)
            for (index in 0 until DEVMODE_FORM_NAME_CHARACTERS) {
                val character = unsignedShort(DEVMODE_FORM_NAME_OFFSET + index * 2).toChar()
                if (character == '\u0000') break
                characters += character
            }
            return characters.joinToString("")
        }

    fun toValue(): Win32DisplayModeValue = Win32DisplayModeValue(
        key = key,
        width = width,
        height = height,
        hz = hz,
        bits = bits,
    )

    fun hasSameScalars(value: Win32DisplayModeValue): Boolean =
        width == value.width && height == value.height && hz == value.hz && bits == value.bits

    fun hasRequiredFields(): Boolean =
        fields and Win32DisplayModeFieldMarks.REQUIRED_MODE_FIELDS ==
            Win32DisplayModeFieldMarks.REQUIRED_MODE_FIELDS &&
            width > 0 && height > 0 && bits > 0 && hz >= 0

    /** True when the current value satisfies every field selected by this expected DEVMODE. */
    fun matches(current: Win32NativeDisplayMode): Boolean {
        fun selected(mark: Int): Boolean = fields and mark == mark
        return (!selected(Win32DisplayModeFieldMarks.POSITION) ||
            (positionX == current.positionX && positionY == current.positionY)) &&
            (!selected(Win32DisplayModeFieldMarks.DISPLAY_ORIENTATION) ||
                orientation == current.orientation) &&
            (!selected(Win32DisplayModeFieldMarks.FORM_NAME) || formName == current.formName) &&
            (!selected(Win32DisplayModeFieldMarks.LOG_PIXELS) || logPixels == current.logPixels) &&
            (!selected(Win32DisplayModeFieldMarks.BITS_PER_PEL) || bits == current.bits) &&
            (!selected(Win32DisplayModeFieldMarks.PELS_WIDTH) || width == current.width) &&
            (!selected(Win32DisplayModeFieldMarks.PELS_HEIGHT) || height == current.height) &&
            (!selected(Win32DisplayModeFieldMarks.DISPLAY_FLAGS) ||
                displayFlags == current.displayFlags) &&
            (!selected(Win32DisplayModeFieldMarks.DISPLAY_FREQUENCY) || hz == current.hz) &&
            (!selected(Win32DisplayModeFieldMarks.ICM_METHOD) || icmMethod == current.icmMethod) &&
            (!selected(Win32DisplayModeFieldMarks.ICM_INTENT) || icmIntent == current.icmIntent) &&
            (!selected(Win32DisplayModeFieldMarks.MEDIA_TYPE) || mediaType == current.mediaType) &&
            (!selected(Win32DisplayModeFieldMarks.DITHER_TYPE) || ditherType == current.ditherType) &&
            (!selected(Win32DisplayModeFieldMarks.PANNING_WIDTH) ||
                panningWidth == current.panningWidth) &&
            (!selected(Win32DisplayModeFieldMarks.PANNING_HEIGHT) ||
                panningHeight == current.panningHeight) &&
            (!selected(Win32DisplayModeFieldMarks.DISPLAY_FIXED_OUTPUT) ||
                fixedOutput == current.fixedOutput)
    }

    fun equivalentInBothDirections(other: Win32NativeDisplayMode): Boolean =
        matches(other) && other.matches(this)

    /** Detects any copied current-mode change before a mutation, independently of field masks. */
    fun currentSnapshotEquals(other: Win32NativeDisplayMode): Boolean =
        size == other.size && driverExtra == other.driverExtra && fields == other.fields &&
            positionX == other.positionX && positionY == other.positionY &&
            orientation == other.orientation && fixedOutput == other.fixedOutput &&
            logPixels == other.logPixels && bits == other.bits && width == other.width &&
            height == other.height && displayFlags == other.displayFlags && hz == other.hz &&
            icmMethod == other.icmMethod && icmIntent == other.icmIntent &&
            mediaType == other.mediaType && ditherType == other.ditherType &&
            panningWidth == other.panningWidth && panningHeight == other.panningHeight &&
            formName == other.formName

    /** Returns a copy whose restoration mask also covers every field selected by the target. */
    fun withFields(mask: Int): Win32NativeDisplayMode {
        val copy = bytes.copyOf()
        ByteBuffer.wrap(copy).order(ByteOrder.LITTLE_ENDIAN).putInt(DEVMODE_FIELDS_OFFSET, mask)
        return Win32NativeDisplayMode(key, copy)
    }

    fun copyTo(segment: MemorySegment) {
        check(segment.byteSize() >= DEVMODE_BYTE_SIZE) { "DEVMODE output segment is too small" }
        for (index in 0 until DEVMODE_BYTE_SIZE) {
            segment.set(ValueLayout.JAVA_BYTE, index.toLong(), bytes[index])
        }
    }

    private fun int(offset: Int): Int = ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN).getInt(offset)

    private fun unsignedShort(offset: Int): Int =
        ByteBuffer.wrap(bytes).order(ByteOrder.LITTLE_ENDIAN).getShort(offset).toInt() and 0xFFFF

    internal companion object {
        fun read(
            segment: MemorySegment,
            key: Long,
            operation: Win32DisplayModeOperation,
        ): Win32NativeDisplayMode {
            if (segment.byteSize() < DEVMODE_BYTE_SIZE) {
                displayModeFailure(operation, ERROR_INVALID_PARAMETER, "DEVMODE segment is too small")
            }
            val bytes = ByteArray(DEVMODE_BYTE_SIZE) { index ->
                segment.get(ValueLayout.JAVA_BYTE, index.toLong())
            }
            val mode = Win32NativeDisplayMode(key, bytes)
            if (mode.size != DEVMODE_BYTE_SIZE) {
                displayModeFailure(
                    operation,
                    ERROR_INVALID_PARAMETER,
                    "DEVMODE dmSize ${mode.size} does not match $DEVMODE_BYTE_SIZE",
                )
            }
            return mode
        }
    }
}

internal data class Win32DisplayModeResolution(
    val deviceName: String,
    val initial: Win32NativeDisplayMode,
    val target: Win32NativeDisplayMode,
)

internal class Win32DisplayModeOperationException(
    val failure: Win32DisplayModeFailure,
) : RuntimeException(failure.message)

internal fun displayModeFailure(
    operation: Win32DisplayModeOperation,
    code: Int,
    message: String,
): Nothing {
    throw Win32DisplayModeOperationException(Win32DisplayModeFailure(operation, code, message))
}

internal fun Throwable.toDisplayModeFailure(
    operation: Win32DisplayModeOperation,
): Win32DisplayModeFailure = when (this) {
    is Win32DisplayModeOperationException -> failure
    is Win32DisplayException -> Win32DisplayModeFailure(operation, code, message ?: toString())
    else -> Win32DisplayModeFailure(operation, 0, message ?: toString())
}

/** Closed native port; fakes exchange real DEVMODE bytes without loading Win32. */
internal interface Win32DisplayModeNativePort {
    fun enumSettings(
        device: String,
        indexOrCurrent: Int,
        devmode: MemorySegment,
    ): Win32DisplayEnumerationResult

    fun changeSettings(device: String, devmode: MemorySegment, flags: Int): Int

    fun lastError(): Int

    companion object {
        val native: Win32DisplayModeNativePort = object : Win32DisplayModeNativePort {
            override fun enumSettings(
                device: String,
                indexOrCurrent: Int,
                devmode: MemorySegment,
            ): Win32DisplayEnumerationResult =
                Win32DisplayNativePort.native.enumSettings(device, indexOrCurrent, devmode)

            override fun changeSettings(
                device: String,
                devmode: MemorySegment,
                flags: Int,
            ): Int = Arena.ofConfined().use { arena ->
                val wide = arena.allocate((device.length + 1L) * 2L, 2)
                device.forEachIndexed { index, character ->
                    wide.set(ValueLayout.JAVA_CHAR, index * 2L, character)
                }
                wide.set(ValueLayout.JAVA_CHAR, device.length * 2L, '\u0000')
                ChangeDisplaySettingsExW(wide, devmode, MemorySegment.NULL, flags, MemorySegment.NULL)
            }

            override fun lastError(): Int = Win32DisplayNativePort.native.lastError()
        }
    }
}

internal fun readNativeDisplayMode(
    port: Win32DisplayModeNativePort,
    device: String,
    monitor: Long,
    indexOrCurrent: Int,
    operation: Win32DisplayModeOperation,
): Win32NativeDisplayMode = Arena.ofConfined().use { arena ->
    val devmode = _devicemodeW.allocate(arena)
    devmode.set(
        ValueLayout.JAVA_SHORT,
        Win32Displays.DEVMODE_SIZE_OFFSET,
        _devicemodeW.byteSize.toShort(),
    )
    devmode.set(ValueLayout.JAVA_SHORT, DEVMODE_DRIVER_EXTRA_OFFSET.toLong(), 0.toShort())
    when (val result = port.enumSettings(device, indexOrCurrent, devmode)) {
        Win32DisplayEnumerationResult.Mode -> Unit
        Win32DisplayEnumerationResult.End -> {
            displayModeFailure(
                operation,
                Win32Displays.ERROR_GEN_FAILURE,
                "EnumDisplaySettingsExW ended before reading $device at $indexOrCurrent",
            )
        }
        is Win32DisplayEnumerationResult.Error -> {
            displayModeFailure(
                operation,
                result.code.takeIf { it != 0 } ?: Win32Displays.ERROR_GEN_FAILURE,
                "EnumDisplaySettingsExW failed for $device at $indexOrCurrent",
            )
        }
    }
    Win32NativeDisplayMode.read(
        devmode,
        Win32Displays.modeKey(monitor, indexOrCurrent),
        operation,
    )
}

private fun readEnumeratedDisplayMode(
    port: Win32DisplayModeNativePort,
    device: String,
    monitor: Long,
    index: Int,
): Win32NativeDisplayMode? = Arena.ofConfined().use { arena ->
    val devmode = _devicemodeW.allocate(arena)
    devmode.set(
        ValueLayout.JAVA_SHORT,
        Win32Displays.DEVMODE_SIZE_OFFSET,
        _devicemodeW.byteSize.toShort(),
    )
    devmode.set(ValueLayout.JAVA_SHORT, DEVMODE_DRIVER_EXTRA_OFFSET.toLong(), 0.toShort())
    when (val result = port.enumSettings(device, index, devmode)) {
        Win32DisplayEnumerationResult.Mode -> Unit
        Win32DisplayEnumerationResult.End -> {
            if (index == 0) {
                displayModeFailure(
                    Win32DisplayModeOperation.ResolveTargetMode,
                    Win32Displays.ERROR_GEN_FAILURE,
                    "EnumDisplaySettingsExW ended before the first mode of $device",
                )
            }
            return@use null
        }
        is Win32DisplayEnumerationResult.Error -> {
            displayModeFailure(
                Win32DisplayModeOperation.ResolveTargetMode,
                result.code.takeIf { it != 0 } ?: Win32Displays.ERROR_GEN_FAILURE,
                "EnumDisplaySettingsExW failed for $device at index $index",
            )
        }
    }
    Win32NativeDisplayMode.read(
        devmode,
        Win32Displays.modeKey(monitor, index),
        Win32DisplayModeOperation.ResolveTargetMode,
    )
}

/** Resolves fresh native bytes and the initial current mode without mutating the display. */
internal fun resolveNativeDisplayMode(
    display: Win32DisplaySnapshotValue,
    target: Win32DisplayModeValue,
    port: Win32DisplayModeNativePort,
): Win32DisplayModeResolution {
    val device = display.deviceName
    if (device.isNullOrBlank() || display.monitor == 0L) {
        displayModeFailure(
            Win32DisplayModeOperation.ResolveTargetMode,
            ERROR_INVALID_PARAMETER,
            "a live display device name and monitor handle are required",
        )
    }
    val listed = display.modes.firstOrNull { mode ->
        mode.key == target.key && mode.width == target.width && mode.height == target.height &&
            mode.hz == target.hz && mode.bits == target.bits
    }
    if (listed == null) {
        displayModeFailure(
            Win32DisplayModeOperation.ResolveTargetMode,
            ERROR_INVALID_PARAMETER,
            "the target mode is not part of the supplied display snapshot",
        )
    }
    val modes = Win32Displays.readEnumeratedModes { index ->
        readEnumeratedDisplayMode(port, device, display.monitor, index)
    }
    val matches = modes.filter { it.key == target.key }
    if (matches.size != 1) {
        displayModeFailure(
            Win32DisplayModeOperation.ResolveTargetMode,
            ERROR_INVALID_PARAMETER,
            "display mode key ${target.key} resolved to ${matches.size} native modes",
        )
    }
    val resolved = matches.single()
    if (!resolved.hasSameScalars(target)) {
        displayModeFailure(
            Win32DisplayModeOperation.ResolveTargetMode,
            ERROR_INVALID_PARAMETER,
            "display mode key ${target.key} changed its scalar values since enumeration",
        )
    }
    if (!resolved.hasRequiredFields()) {
        displayModeFailure(
            Win32DisplayModeOperation.ResolveTargetMode,
            ERROR_INVALID_PARAMETER,
            "display mode key ${target.key} lacks required size/depth fields",
        )
    }
    val initial = readNativeDisplayMode(
        port,
        device,
        display.monitor,
        Win32DisplayFlags.ENUM_CURRENT_SETTINGS,
        Win32DisplayModeOperation.ReadInitialMode,
    )
    if (!initial.hasRequiredFields()) {
        displayModeFailure(
            Win32DisplayModeOperation.ReadInitialMode,
            ERROR_INVALID_PARAMETER,
            "the current display mode lacks required size/depth fields",
        )
    }
    return Win32DisplayModeResolution(device, initial, resolved)
}

internal fun writeNativeDisplayMode(
    port: Win32DisplayModeNativePort,
    device: String,
    mode: Win32NativeDisplayMode,
    flags: Int,
): Int = Arena.ofConfined().use { arena ->
    val devmode = arena.allocate(DEVMODE_BYTE_SIZE.toLong(), 4)
    mode.copyTo(devmode)
    port.changeSettings(device, devmode, flags)
}
