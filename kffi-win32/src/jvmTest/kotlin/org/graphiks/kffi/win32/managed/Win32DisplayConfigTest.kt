package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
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
    fun snapshotReturnsDetachedPathAndTargetIdentity() {
        val port = FakePort()
        val paths = Win32DisplayConfig.snapshotForTesting(true, port)
        assertEquals(1, paths.size)
        val path = paths.single()
        assertEquals(2, port.flags)
        assertEquals(0x11223344L, path.sourceAdapterId and 0xffffffffL)
        assertEquals(0x55667788L, path.sourceAdapterId ushr 32)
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
        assertEquals(9, port.requestTargetId)
        assertEquals(DISPLAYCONFIG_TARGET_DEVICE_NAME.byteSize.toInt(), port.requestSize)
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
        var requestTargetId = 0
        var requestSize = 0

        override fun bufferSizes(flags: Int, pathCount: MemorySegment, modeCount: MemorySegment): Int {
            this.flags = flags
            bufferCalls++
            pathCount.set(ValueLayout.JAVA_INT, 0, 1)
            modeCount.set(ValueLayout.JAVA_INT, 0, 1)
            return 0
        }

        override fun query(
            flags: Int,
            pathCount: MemorySegment,
            paths: MemorySegment,
            modeCount: MemorySegment,
            modes: MemorySegment,
        ): Int {
            queryCalls++
            if (insufficientBuffers > 0) {
                insufficientBuffers--
                return 122
            }
            val path = DISPLAYCONFIG_PATH_INFO.asSlice(paths, 0)
            path.fill(0)
            val source = DISPLAYCONFIG_PATH_INFO().sourceInfo(path)
            val target = DISPLAYCONFIG_PATH_INFO().targetInfo(path)
            writeLuid(DISPLAYCONFIG_PATH_SOURCE_INFO().adapterId(source))
            writeLuid(DISPLAYCONFIG_PATH_TARGET_INFO().adapterId(target))
            val sourceLayout = DISPLAYCONFIG_PATH_SOURCE_INFO.layout
            val targetLayout = DISPLAYCONFIG_PATH_TARGET_INFO.layout
            setInt(source, sourceLayout, "id", 7)
            source.set(ValueLayout.JAVA_INT, offset(sourceLayout, "statusFlags") - 4, 3)
            setInt(source, sourceLayout, "statusFlags", 1)
            setInt(target, targetLayout, "id", 9)
            target.set(ValueLayout.JAVA_INT, offset(targetLayout, "outputTechnology") - 4, 4)
            setInt(target, targetLayout, "outputTechnology", 1)
            setInt(target, targetLayout, "rotation", 2)
            setInt(target, targetLayout, "scaling", 3)
            val refresh = DISPLAYCONFIG_PATH_TARGET_INFO().refreshRate(target)
            setInt(refresh, DISPLAYCONFIG_RATIONAL.layout, "Numerator", 60)
            setInt(refresh, DISPLAYCONFIG_RATIONAL.layout, "Denominator", 1)
            setInt(target, targetLayout, "scanLineOrdering", 1)
            setInt(target, targetLayout, "targetAvailable", 1)
            setInt(target, targetLayout, "statusFlags", 1)
            setInt(path, DISPLAYCONFIG_PATH_INFO.layout, "flags", 4)
            pathCount.set(ValueLayout.JAVA_INT, 0, 1)
            modeCount.set(ValueLayout.JAVA_INT, 0, 1)
            return 0
        }

        override fun targetName(request: MemorySegment): Int {
            val header = DISPLAYCONFIG_TARGET_DEVICE_NAME().header(request)
            val headerLayout = DISPLAYCONFIG_DEVICE_INFO_HEADER.layout
            assertEquals(2, header.get(ValueLayout.JAVA_INT, offset(headerLayout, "type")))
            requestSize = header.get(ValueLayout.JAVA_INT, offset(headerLayout, "size"))
            requestTargetId = header.get(ValueLayout.JAVA_INT, offset(headerLayout, "id"))
            val layout = DISPLAYCONFIG_TARGET_DEVICE_NAME.layout
            writeString(request, offset(layout, "monitorFriendlyDeviceName"), "Test monitor")
            writeString(request, offset(layout, "monitorDevicePath"), "\\\\?\\DISPLAY#TEST#1")
            return 0
        }

        private fun writeLuid(segment: MemorySegment) {
            setInt(segment, _LUID.layout, "LowPart", 0x11223344)
            setInt(segment, _LUID.layout, "HighPart", 0x55667788)
        }

        private fun writeString(segment: MemorySegment, offset: Long, value: String) {
            value.forEachIndexed { index, char -> segment.set(ValueLayout.JAVA_CHAR, offset + index * 2L, char) }
            segment.set(ValueLayout.JAVA_CHAR, offset + value.length * 2L, '\u0000')
        }
    }
}

private fun setInt(segment: MemorySegment, layout: MemoryLayout, name: String, value: Int) {
    segment.set(ValueLayout.JAVA_INT, offset(layout, name), value)
}

private fun offset(layout: MemoryLayout, name: String): Long =
    layout.byteOffset(MemoryLayout.PathElement.groupElement(name))
