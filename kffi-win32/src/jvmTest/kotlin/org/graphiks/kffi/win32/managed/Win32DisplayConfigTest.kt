package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_DEVICE_INFO_HEADER
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_PATH_INFO
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_PATH_SOURCE_INFO
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_PATH_TARGET_INFO
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_RATIONAL
import org.graphiks.kffi.win32.generated.DISPLAYCONFIG_TARGET_DEVICE_NAME
import org.graphiks.kffi.win32.generated._LUID

class Win32DisplayConfigTest {
    @Test
    fun snapshotReturnsDetachedPathAndSourceAndTargetIdentities() {
        val port = FakePort()
        val observations = Win32DisplayConfig.snapshotWithSourceNamesForTesting(true, port)
        assertEquals(1, observations.size)
        val observation = observations.single()
        val path = observation.path
        assertEquals(2, port.flags)
        assertEquals(0x11223344L, path.sourceAdapterId and 0xffffffffL)
        assertEquals(0x55667788L, path.sourceAdapterId ushr 32)
        assertEquals(0x99AABBCCL, path.targetAdapterId and 0xffffffffL)
        assertEquals(0x11223344L, path.targetAdapterId ushr 32)
        assertEquals(path.sourceAdapterId, port.requestSourceAdapterId)
        assertEquals(path.targetAdapterId, port.requestTargetAdapterId)
        assertEquals(7, path.sourceId)
        assertEquals(9, path.targetId)
        assertEquals(3L, path.sourceModeInfo)
        assertEquals(4L, path.targetModeInfo)
        assertEquals(60L, path.refreshNumerator)
        assertEquals(1L, path.refreshDenominator)
        assertTrue(path.targetAvailable)
        assertEquals(4, path.pathFlags)
        assertEquals("Test monitor", path.friendlyName)
        assertEquals("\\\\?\\DISPLAY#TEST#1", path.monitorDevicePath)
        assertEquals("\\\\.\\DISPLAY7", observation.sourceDeviceName)
        assertEquals(7, port.requestSourceId)
        assertEquals(84, port.sourceRequestSize)
        assertEquals(9, port.requestTargetId)
        assertEquals(DISPLAYCONFIG_TARGET_DEVICE_NAME.byteSize.toInt(), port.requestSize)
        assertNull(path.sourceCloneGroupId)
        assertEquals(3L, path.sourceModeInfoIndex)
        assertEquals(4L, path.desktopModeInfoIndex)
        assertEquals(4L, path.targetModeInfoIndex)
    }

    @Test
    fun ordinarySnapshotPreservesThePathApiAndSkipsSourceNameReads() {
        val port = FakePort()

        val paths = Win32DisplayConfig.snapshotForTesting(true, port)

        assertEquals(1, paths.size)
        assertEquals("Test monitor", paths.single().friendlyName)
        assertEquals(0, port.sourceRequestSize)
        assertEquals(0, port.requestSourceId)
    }

    @Test
    fun currentDatabaseReadsTopologyAndDecodesVirtualModeUnions() {
        val port = FakePort().apply {
            pathFlags = DISPLAYCONFIG_PATH_ACTIVE or DISPLAYCONFIG_PATH_SUPPORT_VIRTUAL_MODE
            sourceModeInfo = (3L shl 16) or 2L
            targetModeInfo = (5L shl 16) or 4L
        }

        val read = Win32DisplayConfig.snapshotCurrentDatabaseForTesting(port)

        assertEquals(4, port.flags)
        assertTrue(port.topologyRequested)
        assertEquals(DISPLAYCONFIG_TOPOLOGY_EXTEND, read.topologyId)
        val observation = read.paths.single()
        val path = observation.path
        assertEquals("\\\\.\\DISPLAY7", observation.sourceDeviceName)
        assertEquals(2, path.sourceCloneGroupId)
        assertEquals(3L, path.sourceModeInfoIndex)
        assertEquals(4L, path.desktopModeInfoIndex)
        assertEquals(5L, path.targetModeInfoIndex)
    }

    @Test
    fun sourceNameAndPathLayoutsMatchIndependentSdkOffsets() {
        val header = DISPLAYCONFIG_DEVICE_INFO_HEADER.layout
        val source = DISPLAYCONFIG_PATH_SOURCE_INFO.layout
        val target = DISPLAYCONFIG_PATH_TARGET_INFO.layout
        val path = DISPLAYCONFIG_PATH_INFO.layout
        assertEquals(20L, header.byteSize())
        assertEquals(84L, Win32DisplayConfig.sourceDeviceNameLayout.byteSize())
        assertEquals(20L, offset(Win32DisplayConfig.sourceDeviceNameLayout, "viewGdiDeviceName"))
        assertEquals(20L, source.byteSize())
        assertEquals(48L, target.byteSize())
        assertEquals(72L, path.byteSize())
        assertEquals(12L, offset(source, "statusFlags") - 4L)
        assertEquals(12L, offset(target, "outputTechnology") - 4L)
        assertEquals(16L, offset(source, "statusFlags"))
        assertEquals(44L, offset(target, "statusFlags"))
        assertEquals(68L, offset(path, "flags"))
    }

    @Test
    fun unterminatedSourceNameIsRejected() {
        val port = FakePort().apply { terminateSourceName = false }
        val failure = assertFailsWith<Win32DisplayConfigException> {
            Win32DisplayConfig.snapshotWithSourceNamesForTesting(true, port)
        }
        assertEquals(13, failure.errorCode)
    }

    @Test
    fun zeroPathReadIsExecutedAndUsesTheReturnedTopology() {
        val port = FakePort().apply {
            expectedPaths = 0
            expectedModes = 0
            topologyIdValue = 0
        }

        val read = Win32DisplayConfig.snapshotCurrentDatabaseForTesting(port)

        assertEquals(1, port.queryCalls)
        assertTrue(port.topologyRequested)
        assertEquals(0, read.topologyId)
        assertTrue(read.paths.isEmpty())
    }

    @Test
    fun zeroPathsWithNonzeroModesAreRejectedBeforeQuery() {
        val port = FakePort().apply {
            expectedPaths = 0
            expectedModes = 1
        }

        val failure = assertFailsWith<Win32DisplayConfigException> {
            Win32DisplayConfig.snapshotCurrentDatabaseForTesting(port)
        }

        assertEquals(13, failure.errorCode)
        assertEquals(0, port.queryCalls)
    }

    @Test
    fun insufficientBufferIsRetriedWithFreshCounts() {
        val port = FakePort().apply { insufficientBuffers = 1 }
        assertEquals(1, Win32DisplayConfig.snapshotForTesting(true, port).size)
        assertEquals(2, port.bufferCalls)
        assertEquals(2, port.queryCalls)
    }

    @Test
    fun persistentTopologyRaceIsBounded() {
        val port = FakePort().apply { insufficientBuffers = 10 }
        val failure = assertFailsWith<Win32DisplayConfigException> {
            Win32DisplayConfig.snapshotForTesting(true, port)
        }
        assertEquals(122, failure.errorCode)
        assertEquals(3, port.queryCalls)
    }

    private class FakePort : Win32DisplayConfigNativePort {
        var insufficientBuffers = 0
        var flags = 0
        var bufferCalls = 0
        var queryCalls = 0
        var topologyRequested = false
        var requestSourceId = 0
        var requestSourceAdapterId = 0L
        var sourceRequestSize = 0
        var requestTargetId = 0
        var requestTargetAdapterId = 0L
        var requestSize = 0
        var pathFlags = 4
        var sourceModeInfo = 3L
        var targetModeInfo = 4L
        var terminateSourceName = true
        var expectedPaths = 1
        var expectedModes = 1
        var topologyIdValue = DISPLAYCONFIG_TOPOLOGY_EXTEND

        override fun bufferSizes(flags: Int, pathCount: MemorySegment, modeCount: MemorySegment): Int {
            this.flags = flags
            bufferCalls++
            pathCount.set(ValueLayout.JAVA_INT, 0, expectedPaths)
            modeCount.set(ValueLayout.JAVA_INT, 0, expectedModes)
            return 0
        }

        override fun query(
            flags: Int,
            pathCount: MemorySegment,
            paths: MemorySegment,
            modeCount: MemorySegment,
            modes: MemorySegment,
            topologyId: MemorySegment,
        ): Int {
            queryCalls++
            topologyRequested = topologyId.address() != 0L
            if (topologyRequested) topologyId.set(ValueLayout.JAVA_INT, 0, topologyIdValue)
            if (insufficientBuffers > 0) {
                insufficientBuffers--
                return 122
            }
            if (expectedPaths == 0) {
                pathCount.set(ValueLayout.JAVA_INT, 0, 0)
                modeCount.set(ValueLayout.JAVA_INT, 0, expectedModes)
                return 0
            }
            val path = DISPLAYCONFIG_PATH_INFO.asSlice(paths, 0)
            path.fill(0)
            val source = DISPLAYCONFIG_PATH_INFO().sourceInfo(path)
            val target = DISPLAYCONFIG_PATH_INFO().targetInfo(path)
            writeLuid(
                DISPLAYCONFIG_PATH_SOURCE_INFO().adapterId(source),
                0x11223344,
                0x55667788,
            )
            writeLuid(
                DISPLAYCONFIG_PATH_TARGET_INFO().adapterId(target),
                0x99AABBCC.toInt(),
                0x11223344,
            )
            val sourceLayout = DISPLAYCONFIG_PATH_SOURCE_INFO.layout
            val targetLayout = DISPLAYCONFIG_PATH_TARGET_INFO.layout
            setInt(source, sourceLayout, "id", 7)
            source.set(ValueLayout.JAVA_INT, offset(sourceLayout, "statusFlags") - 4, sourceModeInfo.toInt())
            setInt(source, sourceLayout, "statusFlags", 1)
            setInt(target, targetLayout, "id", 9)
            target.set(ValueLayout.JAVA_INT, offset(targetLayout, "outputTechnology") - 4, targetModeInfo.toInt())
            setInt(target, targetLayout, "outputTechnology", 1)
            setInt(target, targetLayout, "rotation", 2)
            setInt(target, targetLayout, "scaling", 3)
            val refresh = DISPLAYCONFIG_PATH_TARGET_INFO().refreshRate(target)
            setInt(refresh, DISPLAYCONFIG_RATIONAL.layout, "Numerator", 60)
            setInt(refresh, DISPLAYCONFIG_RATIONAL.layout, "Denominator", 1)
            setInt(target, targetLayout, "scanLineOrdering", 1)
            setInt(target, targetLayout, "targetAvailable", 1)
            setInt(target, targetLayout, "statusFlags", 1)
            setInt(path, DISPLAYCONFIG_PATH_INFO.layout, "flags", pathFlags)
            pathCount.set(ValueLayout.JAVA_INT, 0, expectedPaths)
            modeCount.set(ValueLayout.JAVA_INT, 0, expectedModes)
            return 0
        }

        override fun deviceInfo(request: MemorySegment): Int {
            val headerLayout = DISPLAYCONFIG_DEVICE_INFO_HEADER.layout
            val adapterId = readLuid(request.asSlice(offset(headerLayout, "adapterId"), _LUID.byteSize))
            when (request.get(ValueLayout.JAVA_INT, offset(headerLayout, "type"))) {
                1 -> {
                    sourceRequestSize = request.get(ValueLayout.JAVA_INT, offset(headerLayout, "size"))
                    requestSourceId = request.get(ValueLayout.JAVA_INT, offset(headerLayout, "id"))
                    requestSourceAdapterId = adapterId
                    if (terminateSourceName) {
                        writeString(request, headerLayout.byteSize(), "\\\\.\\DISPLAY7")
                    } else {
                        for (index in 0 until 32) {
                            request.set(ValueLayout.JAVA_CHAR, headerLayout.byteSize() + index * 2L, 'X')
                        }
                    }
                }
                2 -> {
                    requestSize = request.get(ValueLayout.JAVA_INT, offset(headerLayout, "size"))
                    requestTargetId = request.get(ValueLayout.JAVA_INT, offset(headerLayout, "id"))
                    requestTargetAdapterId = adapterId
                    val layout = DISPLAYCONFIG_TARGET_DEVICE_NAME.layout
                    writeString(request, offset(layout, "monitorFriendlyDeviceName"), "Test monitor")
                    writeString(request, offset(layout, "monitorDevicePath"), "\\\\?\\DISPLAY#TEST#1")
                }
                else -> error("unexpected DisplayConfigGetDeviceInfo request")
            }
            return 0
        }

        private fun writeLuid(segment: MemorySegment, low: Int, high: Int) {
            setInt(segment, _LUID.layout, "LowPart", low)
            setInt(segment, _LUID.layout, "HighPart", high)
        }

        private fun writeString(segment: MemorySegment, offset: Long, value: String) {
            value.forEachIndexed { index, char -> segment.set(ValueLayout.JAVA_CHAR, offset + index * 2L, char) }
            segment.set(ValueLayout.JAVA_CHAR, offset + value.length * 2L, '\u0000')
        }
    }
}

private fun readLuid(segment: MemorySegment): Long {
    val low = segment.get(ValueLayout.JAVA_INT, offset(_LUID.layout, "LowPart")).toUInt().toLong()
    val high = segment.get(ValueLayout.JAVA_INT, offset(_LUID.layout, "HighPart")).toLong()
    return (high shl 32) or low
}

private fun setInt(segment: MemorySegment, layout: MemoryLayout, name: String, value: Int) {
    segment.set(ValueLayout.JAVA_INT, offset(layout, name), value)
}

private fun offset(layout: MemoryLayout, name: String): Long =
    layout.byteOffset(MemoryLayout.PathElement.groupElement(name))
