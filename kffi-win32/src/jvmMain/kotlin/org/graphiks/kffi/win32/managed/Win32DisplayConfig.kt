package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_DEVICE_INFO_HEADER
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_PATH_INFO
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_PATH_SOURCE_INFO
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_PATH_TARGET_INFO
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_RATIONAL
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_TARGET_DEVICE_NAME
import org.graphiks.kffi.win32.generated.DisplayConfigGetDeviceInfo
import org.graphiks.kffi.win32.generated.GetDisplayConfigBufferSizes
import org.graphiks.kffi.win32.generated.QueryDisplayConfig
import org.graphiks.kffi.win32.generated._LUID
import org.graphiks.kffi.win32.generated.init

public class Win32DisplayConfigException(public val errorCode: Int) :
    RuntimeException("QueryDisplayConfig error $errorCode")

/** One detached QueryDisplayConfig path and its optional target identity. */
public data class Win32DisplayConfigPath(
    public val sourceAdapterId: Long,
    public val targetAdapterId: Long,
    public val sourceId: Int,
    public val targetId: Int,
    public val sourceModeInfo: Long,
    public val targetModeInfo: Long,
    public val sourceStatusFlags: Int,
    public val targetStatusFlags: Int,
    public val outputTechnology: Int,
    public val rotation: Int,
    public val scaling: Int,
    public val refreshNumerator: Long,
    public val refreshDenominator: Long,
    public val scanlineOrdering: Int,
    public val targetAvailable: Boolean,
    public val pathFlags: Int,
    public val friendlyName: String?,
    public val monitorDevicePath: String?,
)

internal interface Win32DisplayConfigNativePort {
    fun bufferSizes(flags: Int, pathCount: MemorySegment, modeCount: MemorySegment): Int
    fun query(
        flags: Int,
        pathCount: MemorySegment,
        paths: MemorySegment,
        modeCount: MemorySegment,
        modes: MemorySegment,
    ): Int
    fun targetName(request: MemorySegment): Int
}

internal object Win32DisplayConfigGeneratedPort : Win32DisplayConfigNativePort {
    @Suppress("unused") private val loaded = init()
    override fun bufferSizes(flags: Int, pathCount: MemorySegment, modeCount: MemorySegment): Int =
        GetDisplayConfigBufferSizes(flags, pathCount, modeCount)
    override fun query(
        flags: Int,
        pathCount: MemorySegment,
        paths: MemorySegment,
        modeCount: MemorySegment,
        modes: MemorySegment,
    ): Int = QueryDisplayConfig(flags, pathCount, paths, modeCount, modes, MemorySegment.NULL)
    override fun targetName(request: MemorySegment): Int = DisplayConfigGetDeviceInfo(request)
}

public object Win32DisplayConfig {
    private const val QDC_ONLY_ACTIVE_PATHS = 0x00000002
    private const val ERROR_SUCCESS = 0
    private const val ERROR_INSUFFICIENT_BUFFER = 122
    private const val ERROR_NOT_FOUND = 1168
    private const val MAX_PATHS = 4096
    private const val MAX_MODES = 65536
    private const val MAX_ATTEMPTS = 3

    @JvmStatic
    @JvmOverloads
    public fun snapshot(activeOnly: Boolean = true): List<Win32DisplayConfigPath> {
        check(Win32ControlWindow.isSupported()) { "QueryDisplayConfig requires Windows" }
        return snapshotInternal(activeOnly, Win32DisplayConfigGeneratedPort)
    }

    internal fun snapshotForTesting(activeOnly: Boolean, port: Win32DisplayConfigNativePort) =
        snapshotInternal(activeOnly, port)

    private fun snapshotInternal(activeOnly: Boolean, port: Win32DisplayConfigNativePort) =
        Arena.ofConfined().use { arena ->
            val flags = if (activeOnly) QDC_ONLY_ACTIVE_PATHS else 0
            var retryError = ERROR_SUCCESS
            repeat(MAX_ATTEMPTS) {
                val pathCount = arena.allocate(ValueLayout.JAVA_INT)
                val modeCount = arena.allocate(ValueLayout.JAVA_INT)
                checkResult(port.bufferSizes(flags, pathCount, modeCount))
                val expectedPaths = pathCount.get(ValueLayout.JAVA_INT, 0)
                val expectedModes = modeCount.get(ValueLayout.JAVA_INT, 0)
                check(expectedPaths in 0..MAX_PATHS && expectedModes in 0..MAX_MODES) {
                    "QueryDisplayConfig returned unreasonable buffer counts"
                }
                if (expectedPaths == 0) return@use emptyList()
                val paths = DISPLAYCONFIG_PATH_INFO.allocateArray(expectedPaths.toLong(), arena)
                val modes = if (expectedModes == 0) MemorySegment.NULL else
                    org.graphiks.kffi.win32.generated.DISPLAYCONFIG_MODE_INFO.allocateArray(
                        expectedModes.toLong(), arena,
                    )
                val result = port.query(flags, pathCount, paths, modeCount, modes)
                if (result == ERROR_INSUFFICIENT_BUFFER) {
                    retryError = result
                    return@repeat
                }
                checkResult(result)
                val actualPaths = pathCount.get(ValueLayout.JAVA_INT, 0)
                val actualModes = modeCount.get(ValueLayout.JAVA_INT, 0)
                check(actualPaths in 0..expectedPaths && actualModes in 0..expectedModes) {
                    "QueryDisplayConfig buffers grew during readback"
                }
                return@use (0 until actualPaths).map { index ->
                    readPath(arena, port, DISPLAYCONFIG_PATH_INFO.asSlice(paths, index.toLong()))
                }
            }
            throw Win32DisplayConfigException(retryError)
        }

    private fun readPath(
        arena: Arena,
        port: Win32DisplayConfigNativePort,
        path: MemorySegment,
    ): Win32DisplayConfigPath {
        val source = DISPLAYCONFIG_PATH_INFO().sourceInfo(path)
        val target = DISPLAYCONFIG_PATH_INFO().targetInfo(path)
        val sourceLayout = DISPLAYCONFIG_PATH_SOURCE_INFO.layout
        val targetLayout = DISPLAYCONFIG_PATH_TARGET_INFO.layout
        val sourceAdapter = DISPLAYCONFIG_PATH_SOURCE_INFO().adapterId(source)
        val targetAdapter = DISPLAYCONFIG_PATH_TARGET_INFO().adapterId(target)
        val refresh = DISPLAYCONFIG_PATH_TARGET_INFO().refreshRate(target)
        val identity = readTargetName(arena, port, targetAdapter,
            intField(target, targetLayout, "id"))
        return Win32DisplayConfigPath(
            sourceAdapterId = readLuid(sourceAdapter),
            targetAdapterId = readLuid(targetAdapter),
            sourceId = intField(source, sourceLayout, "id"),
            targetId = intField(target, targetLayout, "id"),
            sourceModeInfo = source.get(ValueLayout.JAVA_INT,
                offset(sourceLayout, "statusFlags") - 4).toUInt().toLong(),
            targetModeInfo = target.get(ValueLayout.JAVA_INT,
                offset(targetLayout, "outputTechnology") - 4).toUInt().toLong(),
            sourceStatusFlags = intField(source, sourceLayout, "statusFlags"),
            targetStatusFlags = intField(target, targetLayout, "statusFlags"),
            outputTechnology = intField(target, targetLayout, "outputTechnology"),
            rotation = intField(target, targetLayout, "rotation"),
            scaling = intField(target, targetLayout, "scaling"),
            refreshNumerator = intField(refresh, DISPLAYCONFIG_RATIONAL.layout, "Numerator").toUInt().toLong(),
            refreshDenominator = intField(refresh, DISPLAYCONFIG_RATIONAL.layout, "Denominator").toUInt().toLong(),
            scanlineOrdering = intField(target, targetLayout, "scanLineOrdering"),
            targetAvailable = intField(target, targetLayout, "targetAvailable") != 0,
            pathFlags = intField(path, DISPLAYCONFIG_PATH_INFO.layout, "flags"),
            friendlyName = identity?.first,
            monitorDevicePath = identity?.second,
        )
    }

    private fun readTargetName(
        arena: Arena,
        port: Win32DisplayConfigNativePort,
        adapterId: MemorySegment,
        targetId: Int,
    ): Pair<String, String>? {
        val request = DISPLAYCONFIG_TARGET_DEVICE_NAME.allocate(arena)
        request.fill(0)
        val header = DISPLAYCONFIG_TARGET_DEVICE_NAME().header(request)
        val headerLayout = DISPLAYCONFIG_DEVICE_INFO_HEADER.layout
        header.set(ValueLayout.JAVA_INT, offset(headerLayout, "type"), 2) // GET_TARGET_NAME
        header.set(ValueLayout.JAVA_INT, offset(headerLayout, "size"),
            DISPLAYCONFIG_TARGET_DEVICE_NAME.byteSize.toInt())
        MemorySegment.copy(adapterId, 0, header, offset(headerLayout, "adapterId"), _LUID.byteSize)
        header.set(ValueLayout.JAVA_INT, offset(headerLayout, "id"), targetId)
        val result = port.targetName(request)
        if (result == ERROR_NOT_FOUND) return null
        checkResult(result)
        val layout = DISPLAYCONFIG_TARGET_DEVICE_NAME.layout
        val friendlyOffset = offset(layout, "monitorFriendlyDeviceName")
        val pathOffset = offset(layout, "monitorDevicePath")
        val friendly = readWideString(request.asSlice(friendlyOffset, 64 * 2L), 64)
        val devicePath = readWideString(request.asSlice(pathOffset, 128 * 2L), 128)
        return friendly to devicePath
    }

    private fun checkResult(result: Int) {
        if (result != ERROR_SUCCESS) throw Win32DisplayConfigException(result)
    }
}

private fun readLuid(segment: MemorySegment): Long {
    val low = intField(segment, _LUID.layout, "LowPart").toUInt().toLong()
    val high = intField(segment, _LUID.layout, "HighPart").toLong()
    return (high shl 32) or low
}

private fun intField(segment: MemorySegment, layout: MemoryLayout, name: String): Int =
    segment.get(ValueLayout.JAVA_INT, layout.byteOffset(MemoryLayout.PathElement.groupElement(name)))

private fun offset(layout: MemoryLayout, name: String): Long =
    layout.byteOffset(MemoryLayout.PathElement.groupElement(name))

private fun readWideString(segment: MemorySegment, capacity: Int): String {
    val content = StringBuilder(capacity)
    for (index in 0 until capacity) {
        val char = segment.get(ValueLayout.JAVA_CHAR, index * 2L)
        if (char == '\u0000') break
        content.append(char)
    }
    return content.toString()
}
