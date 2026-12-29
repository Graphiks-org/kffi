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

internal const val DISPLAYCONFIG_PATH_ACTIVE: Int = 0x00000001
internal const val DISPLAYCONFIG_PATH_SUPPORT_VIRTUAL_MODE: Int = 0x00000008
internal const val DISPLAYCONFIG_SOURCE_IN_USE: Int = 0x00000001
internal const val DISPLAYCONFIG_TARGET_IN_USE: Int = 0x00000001
internal const val DISPLAYCONFIG_TOPOLOGY_INTERNAL: Int = 1
internal const val DISPLAYCONFIG_TOPOLOGY_CLONE: Int = 2
internal const val DISPLAYCONFIG_TOPOLOGY_EXTEND: Int = 4
internal const val DISPLAYCONFIG_TOPOLOGY_EXTERNAL: Int = 8
internal const val DISPLAYCONFIG_PATH_CLONE_GROUP_INVALID: Int = 0xFFFF

/** One detached QueryDisplayConfig path and its optional target names. */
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
) {
    internal val sourceCloneGroupId: Int?
        get() = if (pathFlags and DISPLAYCONFIG_PATH_SUPPORT_VIRTUAL_MODE == 0) null
        else (sourceModeInfo and 0xFFFFL).toInt()

    internal val sourceModeInfoIndex: Long
        get() = if (pathFlags and DISPLAYCONFIG_PATH_SUPPORT_VIRTUAL_MODE == 0) sourceModeInfo
        else (sourceModeInfo ushr 16) and 0xFFFFL

    internal val desktopModeInfoIndex: Long
        get() = if (pathFlags and DISPLAYCONFIG_PATH_SUPPORT_VIRTUAL_MODE == 0) targetModeInfo
        else targetModeInfo and 0xFFFFL

    internal val targetModeInfoIndex: Long
        get() = if (pathFlags and DISPLAYCONFIG_PATH_SUPPORT_VIRTUAL_MODE == 0) targetModeInfo
        else (targetModeInfo ushr 16) and 0xFFFFL
}

/** One detached path joined to the optional GDI source name reported by QDC. */
public data class Win32DisplayConfigPathObservation(
    public val path: Win32DisplayConfigPath,
    public val sourceDeviceName: String?,
)

internal data class Win32DisplayConfigRead(
    val topologyId: Int,
    val paths: List<Win32DisplayConfigPathObservation>,
)

internal interface Win32DisplayConfigNativePort {
    fun bufferSizes(flags: Int, pathCount: MemorySegment, modeCount: MemorySegment): Int
    fun query(
        flags: Int,
        pathCount: MemorySegment,
        paths: MemorySegment,
        modeCount: MemorySegment,
        modes: MemorySegment,
        topologyId: MemorySegment,
    ): Int
    fun deviceInfo(request: MemorySegment): Int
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
        topologyId: MemorySegment,
    ): Int = QueryDisplayConfig(flags, pathCount, paths, modeCount, modes, topologyId)
    override fun deviceInfo(request: MemorySegment): Int = DisplayConfigGetDeviceInfo(request)
}

public object Win32DisplayConfig {
    private const val QDC_ONLY_ACTIVE_PATHS = 0x00000002
    private const val QDC_DATABASE_CURRENT = 0x00000004
    private const val ERROR_SUCCESS = 0
    private const val ERROR_INVALID_DATA = 13
    private const val ERROR_INSUFFICIENT_BUFFER = 122
    private const val ERROR_NOT_FOUND = 1168
    private const val MAX_PATHS = 4096
    private const val MAX_MODES = 65536
    private const val MAX_ATTEMPTS = 3
    private const val CCHDEVICENAME = 32
    internal val sourceDeviceNameLayout: MemoryLayout = MemoryLayout.structLayout(
        DISPLAYCONFIG_DEVICE_INFO_HEADER.layout.withByteAlignment(4).withName("header"),
        MemoryLayout.sequenceLayout(
            CCHDEVICENAME.toLong(),
            ValueLayout.JAVA_CHAR.withByteAlignment(2),
        ).withByteAlignment(2).withName("viewGdiDeviceName"),
    ).withByteAlignment(4L).withName("DISPLAYCONFIG_SOURCE_DEVICE_NAME")

    @JvmStatic
    @JvmOverloads
    public fun snapshot(activeOnly: Boolean = true): List<Win32DisplayConfigPath> {
        check(Win32ControlWindow.isSupported()) { "QueryDisplayConfig requires Windows" }
        val flags = if (activeOnly) QDC_ONLY_ACTIVE_PATHS else 0
        return snapshotInternal(flags, Win32DisplayConfigGeneratedPort, includeSourceNames = false)
            .paths.map { it.path }
    }

    /** Returns detached paths together with the GDI source name reported by QDC. */
    @JvmStatic
    @JvmOverloads
    public fun snapshotWithSourceNames(
        activeOnly: Boolean = true,
    ): List<Win32DisplayConfigPathObservation> {
        check(Win32ControlWindow.isSupported()) { "QueryDisplayConfig requires Windows" }
        val flags = if (activeOnly) QDC_ONLY_ACTIVE_PATHS else 0
        return snapshotInternal(flags, Win32DisplayConfigGeneratedPort, includeSourceNames = true).paths
    }

    internal fun snapshotForTesting(activeOnly: Boolean, port: Win32DisplayConfigNativePort) =
        snapshotInternal(
            if (activeOnly) QDC_ONLY_ACTIVE_PATHS else 0,
            port,
            includeSourceNames = false,
        ).paths.map { it.path }

    internal fun snapshotWithSourceNamesForTesting(
        activeOnly: Boolean,
        port: Win32DisplayConfigNativePort,
    ) = snapshotInternal(
        if (activeOnly) QDC_ONLY_ACTIVE_PATHS else 0,
        port,
        includeSourceNames = true,
    ).paths

    internal fun snapshotCurrentDatabase(): Win32DisplayConfigRead {
        check(Win32ControlWindow.isSupported()) { "QueryDisplayConfig requires Windows" }
        return snapshotInternal(QDC_DATABASE_CURRENT, Win32DisplayConfigGeneratedPort, includeSourceNames = true)
    }

    internal fun snapshotCurrentDatabaseForTesting(port: Win32DisplayConfigNativePort) =
        snapshotInternal(QDC_DATABASE_CURRENT, port, includeSourceNames = true)

    private fun snapshotInternal(
        flags: Int,
        port: Win32DisplayConfigNativePort,
        includeSourceNames: Boolean,
    ) =
        Arena.ofConfined().use { arena ->
            val topologyId = arena.allocate(ValueLayout.JAVA_INT)
            var retryError = ERROR_SUCCESS
            repeat(MAX_ATTEMPTS) {
                val pathCount = arena.allocate(ValueLayout.JAVA_INT)
                val modeCount = arena.allocate(ValueLayout.JAVA_INT)
                topologyId.set(ValueLayout.JAVA_INT, 0, 0)
                checkResult(port.bufferSizes(flags, pathCount, modeCount))
                val expectedPaths = pathCount.get(ValueLayout.JAVA_INT, 0)
                val expectedModes = modeCount.get(ValueLayout.JAVA_INT, 0)
                check(expectedPaths in 0..MAX_PATHS && expectedModes in 0..MAX_MODES) {
                    "QueryDisplayConfig returned unreasonable buffer counts"
                }
                if (expectedPaths == 0 && expectedModes != 0) {
                    throw Win32DisplayConfigException(ERROR_INVALID_DATA)
                }
                val paths = DISPLAYCONFIG_PATH_INFO.allocateArray(
                    maxOf(expectedPaths, 1).toLong(),
                    arena,
                )
                val modes = org.graphiks.kffi.win32.generated.DISPLAYCONFIG_MODE_INFO.allocateArray(
                    maxOf(expectedModes, 1).toLong(),
                    arena,
                )
                val readsTopology = flags and QDC_DATABASE_CURRENT != 0
                val topologyOutput = if (readsTopology) topologyId else MemorySegment.NULL
                val result = port.query(flags, pathCount, paths, modeCount, modes, topologyOutput)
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
                val pathsRead = (0 until actualPaths).map { index ->
                    readPath(
                        arena,
                        port,
                        DISPLAYCONFIG_PATH_INFO.asSlice(paths, index.toLong()),
                        includeSourceNames,
                    )
                }
                val topology = if (readsTopology) {
                    topologyId.get(ValueLayout.JAVA_INT, 0)
                } else {
                    0
                }
                return@use Win32DisplayConfigRead(topology, pathsRead)
            }
            throw Win32DisplayConfigException(retryError)
        }

    private fun readPath(
        arena: Arena,
        port: Win32DisplayConfigNativePort,
        path: MemorySegment,
        includeSourceName: Boolean,
    ): Win32DisplayConfigPathObservation {
        val source = DISPLAYCONFIG_PATH_INFO().sourceInfo(path)
        val target = DISPLAYCONFIG_PATH_INFO().targetInfo(path)
        val sourceLayout = DISPLAYCONFIG_PATH_SOURCE_INFO.layout
        val targetLayout = DISPLAYCONFIG_PATH_TARGET_INFO.layout
        val sourceAdapter = DISPLAYCONFIG_PATH_SOURCE_INFO().adapterId(source)
        val targetAdapter = DISPLAYCONFIG_PATH_TARGET_INFO().adapterId(target)
        val sourceId = intField(source, sourceLayout, "id")
        val targetId = intField(target, targetLayout, "id")
        val refresh = DISPLAYCONFIG_PATH_TARGET_INFO().refreshRate(target)
        val identity = readTargetName(arena, port, targetAdapter, targetId)
        val sourceDeviceName = if (includeSourceName) {
            readSourceName(arena, port, sourceAdapter, sourceId)
        } else {
            null
        }
        return Win32DisplayConfigPathObservation(
            path = Win32DisplayConfigPath(
            sourceAdapterId = readLuid(sourceAdapter),
            targetAdapterId = readLuid(targetAdapter),
            sourceId = sourceId,
            targetId = targetId,
            sourceModeInfo = source.get(
                ValueLayout.JAVA_INT,
                offset(sourceLayout, "statusFlags") - 4,
            ).toUInt().toLong(),
            targetModeInfo = target.get(
                ValueLayout.JAVA_INT,
                offset(targetLayout, "outputTechnology") - 4,
            ).toUInt().toLong(),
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
            ),
            sourceDeviceName = sourceDeviceName,
        )
    }

    private fun readSourceName(
        arena: Arena,
        port: Win32DisplayConfigNativePort,
        adapterId: MemorySegment,
        sourceId: Int,
    ): String? {
        val request = arena.allocate(sourceDeviceNameLayout)
        request.fill(0)
        val headerLayout = DISPLAYCONFIG_DEVICE_INFO_HEADER.layout
        request.set(ValueLayout.JAVA_INT, offset(headerLayout, "type"), 1) // GET_SOURCE_NAME
        request.set(
            ValueLayout.JAVA_INT,
            offset(headerLayout, "size"),
            sourceDeviceNameLayout.byteSize().toInt(),
        )
        MemorySegment.copy(adapterId, 0, request, offset(headerLayout, "adapterId"), _LUID.byteSize)
        request.set(ValueLayout.JAVA_INT, offset(headerLayout, "id"), sourceId)
        val result = port.deviceInfo(request)
        if (result == ERROR_NOT_FOUND) return null
        checkResult(result)
        val nameOffset = headerLayout.byteSize()
        return readWideString(
            request.asSlice(nameOffset, CCHDEVICENAME * 2L),
            CCHDEVICENAME,
        ).ifEmpty { null }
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
        header.set(
            ValueLayout.JAVA_INT,
            offset(headerLayout, "size"),
            DISPLAYCONFIG_TARGET_DEVICE_NAME.byteSize.toInt(),
        )
        MemorySegment.copy(adapterId, 0, header, offset(headerLayout, "adapterId"), _LUID.byteSize)
        header.set(ValueLayout.JAVA_INT, offset(headerLayout, "id"), targetId)
        val result = port.deviceInfo(request)
        if (result == ERROR_NOT_FOUND) return null
        checkResult(result)
        val layout = DISPLAYCONFIG_TARGET_DEVICE_NAME.layout
        val friendlyOffset = offset(layout, "monitorFriendlyDeviceName")
        val pathOffset = offset(layout, "monitorDevicePath")
        val friendly = readWideString(request.asSlice(friendlyOffset, 64 * 2L), 64)
        val devicePath = readWideString(request.asSlice(pathOffset, 128 * 2L), 128)
        return friendly to devicePath
    }

    private fun readWideString(segment: MemorySegment, capacity: Int): String {
        val content = StringBuilder(capacity)
        var terminated = false
        for (index in 0 until capacity) {
            val character = segment.get(ValueLayout.JAVA_CHAR, index * 2L)
            if (character == '\u0000') {
                terminated = true
                break
            }
            content.append(character)
        }
        if (!terminated) throw Win32DisplayConfigException(ERROR_INVALID_DATA)
        return content.toString()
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
