package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.util.concurrent.atomic.AtomicInteger
import org.graphiks.kffi.win32.generated._devicemodeW
import kotlin.test.*

class Win32DisplaysTest {
    private val devmodePelsWidth: Long =
        _devicemodeW.layout.byteOffset(MemoryLayout.PathElement.groupElement("dmPelsWidth"))
    private val devmodePelsHeight: Long =
        _devicemodeW.layout.byteOffset(MemoryLayout.PathElement.groupElement("dmPelsHeight"))
    private val devmodeFrequency: Long =
        _devicemodeW.layout.byteOffset(MemoryLayout.PathElement.groupElement("dmDisplayFrequency"))
    private val devmodeBitsPerPel: Long =
        _devicemodeW.layout.byteOffset(MemoryLayout.PathElement.groupElement("dmBitsPerPel"))

    private class FakePort(
        var monitors: List<Long> = emptyList(),
        var dpiAnswer: Int? = 96,
        var modes: Map<String, List<Triple<Int, Int, Int>>> = emptyMap(), // (w, h, hz)
        var currentMode: Map<String, Triple<Int, Int, Int>> = emptyMap(),
        var flags: Int = 0,
        var device: String = "\\\\.\\DISPLAY1",
        var terminateDeviceName: Boolean = true,
        var lastErrorValue: Int = 0,
    ) : Win32DisplayNativePort {
        val enumCalls = AtomicInteger()
        val devicesRequested = mutableListOf<String>()

        override fun enumMonitors(onMonitor: (Long) -> Unit): Boolean {
            enumCalls.incrementAndGet()
            monitors.forEach(onMonitor)
            return true
        }

        override fun monitorInfo(hmonitor: Long, buffer: MemorySegment, cbSize: Int): Boolean {
            if (cbSize != 104) return false
            // MONITORINFOEXW: cbSize(4) rcMonitor(16) rcWork(16) dwFlags(4) szDevice[32](64)
            buffer.set(ValueLayout.JAVA_INT, 4, 0)
            buffer.set(ValueLayout.JAVA_INT, 8, 0)
            buffer.set(ValueLayout.JAVA_INT, 12, 1920)
            buffer.set(ValueLayout.JAVA_INT, 16, 1080)
            buffer.set(ValueLayout.JAVA_INT, 20, 0)
            buffer.set(ValueLayout.JAVA_INT, 24, 0)
            buffer.set(ValueLayout.JAVA_INT, 28, 1920)
            buffer.set(ValueLayout.JAVA_INT, 32, 1040)
            buffer.set(ValueLayout.JAVA_INT, 36, flags)
            val device = this.device
            if (terminateDeviceName) {
                device.forEachIndexed { index, character ->
                    buffer.set(ValueLayout.JAVA_CHAR, 40 + index * 2L, character)
                }
                buffer.set(ValueLayout.JAVA_CHAR, 40 + device.length * 2L, '\u0000')
            } else {
                for (index in 0 until Win32Displays.CCHDEVICENAME) {
                    buffer.set(ValueLayout.JAVA_CHAR, 40 + index * 2L, 'X')
                }
            }
            return true
        }

        override fun dpiForMonitor(hmonitor: Long, dpiOut: MemorySegment): Boolean {
            val dpi = dpiAnswer ?: return false
            dpiOut.set(ValueLayout.JAVA_INT, 0, dpi)
            dpiOut.set(ValueLayout.JAVA_INT, 4, dpi)
            return true
        }

        override fun enumSettings(
            device: String,
            indexOrCurrent: Int,
            devmode: MemorySegment,
        ): Win32DisplayEnumerationResult {
            devicesRequested += "$device:$indexOrCurrent"
            val triple = if (indexOrCurrent == Win32DisplayFlags.ENUM_CURRENT_SETTINGS) {
                currentMode[device]
            } else {
                modes[device]?.getOrNull(indexOrCurrent)
            }
            if (triple == null) {
                return if (lastErrorValue == 0 || lastErrorValue == 259) {
                    Win32DisplayEnumerationResult.End
                } else {
                    Win32DisplayEnumerationResult.Error(lastErrorValue)
                }
            }
            fun offset(field: String): Long = _devicemodeW.layout.byteOffset(MemoryLayout.PathElement.groupElement(field))
            devmode.set(ValueLayout.JAVA_INT, offset("dmPelsWidth"), triple.first)
            devmode.set(ValueLayout.JAVA_INT, offset("dmPelsHeight"), triple.second)
            devmode.set(ValueLayout.JAVA_INT, offset("dmDisplayFrequency"), triple.third)
            devmode.set(ValueLayout.JAVA_INT, offset("dmBitsPerPel"), 32)
            return Win32DisplayEnumerationResult.Mode
        }

        override fun lastError(): Int = lastErrorValue
    }

    @Test fun snapshotAssemblesMonitorsWithBoundsWorkScaleAndModes() {
        val port = FakePort(
            monitors = listOf(100L),
            modes = mapOf("\\\\.\\DISPLAY1" to listOf(Triple(1920, 1080, 60), Triple(1280, 720, 59))),
            currentMode = mapOf("\\\\.\\DISPLAY1" to Triple(1920, 1080, 60)),
            flags = Win32DisplayFlags.MONITORINFOF_PRIMARY,
        )
        val snapshot = Win32Displays.snapshot(port)
        assertEquals(1, snapshot.size)
        val display = snapshot.single()
        assertEquals(100L, display.monitor)
        assertEquals("\\\\.\\DISPLAY1", display.deviceName)
        assertTrue(display.primary)
        assertEquals(1920, display.right - display.left)
        assertEquals(1040, display.workBottom - display.workTop)
        assertEquals(1.0, display.scale)
        assertEquals(2, display.modes.size)
        val current = assertNotNull(display.current)
        assertEquals(1920, current.width)
        assertEquals(1080, current.height)
        assertEquals(60, current.hz)
        assertEquals(32, current.bits)
        assertEquals(
            listOf("\\\\.\\DISPLAY1:-1") + (0..1).map { "\\\\.\\DISPLAY1:$it" }.take(2),
            port.devicesRequested.take(3),
        )
    }

    @Test fun snapshotReturnsEmptyListAfterSuccessfulEmptyEnumeration() {
        val port = FakePort(monitors = emptyList())

        assertTrue(Win32Displays.snapshot(port).isEmpty())
        assertEquals(1, port.enumCalls.get())
    }

    @Test fun snapshotFailsTypedWhenScaleIsUnreadable() {
        val port = FakePort(monitors = listOf(100L), dpiAnswer = null)
        val failure = assertFailsWith<Win32DisplayException> { Win32Displays.snapshot(port) }
        assertEquals(Win32Displays.E_SCALE_UNAVAILABLE, failure.code)
    }

    @Test fun modeEnumerationStopsAtTheFirstMissingIndex() {
        val port = FakePort(
            monitors = listOf(100L),
            modes = mapOf("\\\\.\\DISPLAY1" to (1..200).map { Triple(640, 480, it) }),
            currentMode = mapOf("\\\\.\\DISPLAY1" to Triple(640, 480, 60)),
        )
        val snapshot = Win32Displays.snapshot(port)
        assertEquals(200, snapshot.single().modes.size)
        assertEquals("\\\\.\\DISPLAY1:200", port.devicesRequested.last())
    }

    @Test fun modeEnumerationRejectsNativeErrorAfterFirstMode() {
        val port = FakePort(
            monitors = listOf(100L),
            modes = mapOf(
                "\\\\.\\DISPLAY1" to listOf(
                    Triple(640, 480, 60),
                    Triple(800, 600, 60),
                ),
            ),
            currentMode = mapOf("\\\\.\\DISPLAY1" to Triple(640, 480, 60)),
            lastErrorValue = 1168,
        )

        val failure = assertFailsWith<Win32DisplayException> {
            Win32Displays.snapshot(port)
        }

        assertEquals(1168, failure.code)
    }

    @Test fun modeEnumerationAcceptsNoMoreItemsAsNormalEnd() {
        val port = FakePort(
            monitors = listOf(100L),
            modes = mapOf(
                "\\\\.\\DISPLAY1" to listOf(
                    Triple(640, 480, 60),
                    Triple(800, 600, 60),
                ),
            ),
            currentMode = mapOf("\\\\.\\DISPLAY1" to Triple(640, 480, 60)),
            lastErrorValue = 259,
        )

        val display = Win32Displays.snapshot(port).single()

        assertEquals(2, display.modes.size)
        assertEquals("\\\\.\\DISPLAY1:2", port.devicesRequested.last())
    }

    @Test fun modeEnumerationKeepsCurrentModeBeyondLegacyByteIndices() {
        val modes = (0..286).map { index -> Triple(800 + index, 600 + index, 60) }
        val port = FakePort(
            monitors = listOf(65537L),
            modes = mapOf("\\\\.\\DISPLAY1" to modes),
            currentMode = mapOf("\\\\.\\DISPLAY1" to modes[271]),
        )

        val display = Win32Displays.snapshot(port).single()

        assertEquals(287, display.modes.size)
        val current = assertNotNull(display.current)
        assertEquals(display.modes[271].width, current.width)
        assertEquals(display.modes[271].height, current.height)
        assertEquals(display.modes[271].hz, current.hz)
        assertEquals(display.modes[271].bits, current.bits)
        assertTrue(display.modes[271].key != current.key)
        assertEquals(288, (display.modes + current).map { it.key }.toSet().size)
    }

    @Test fun modeKeysStayUniqueBeyondLegacyByteIndices() {
        val indices = listOf(-1, 0, 1, 255, 256, 271, 286, Int.MAX_VALUE)

        val keys = indices.map { index -> Win32Displays.modeKey(0x1234L, index) }

        assertEquals(indices.size, keys.toSet().size)
    }

    @Test fun modeKeysPackCanonicalMonitorAndFullIndex() {
        val first = Win32Displays.modeKey(1L, 271)
        val second = Win32Displays.modeKey(2L, 271)

        assertEquals(1L, first shr 32)
        assertEquals(2L, second shr 32)
        assertEquals(271L, first and 0xffffffffL)
        assertTrue(first != second)
        assertEquals(0xffffffffL, Win32Displays.modeKey(1L, -1) and 0xffffffffL)
        assertEquals(
            Win32Displays.modeKey(-1L, 271),
            Win32Displays.modeKey(0xffffffffL, 271),
        )
    }

    @Test fun modeKeyRejectsNonCanonicalMonitorHandle() {
        val failure = assertFailsWith<Win32DisplayException> {
            Win32Displays.modeKey(0x1_0000_0000L, 0)
        }

        assertEquals(13, failure.code)
    }

    @Test fun currentModeMissingFromEnumerationIsRejected() {
        val port = FakePort(
            monitors = listOf(100L),
            modes = mapOf("\\\\.\\DISPLAY1" to listOf(Triple(640, 480, 60))),
            currentMode = mapOf("\\\\.\\DISPLAY1" to Triple(1920, 1080, 60)),
        )

        val failure = assertFailsWith<Win32DisplayException> {
            Win32Displays.snapshot(port)
        }

        assertEquals(31, failure.code)
    }

    @Test fun snapshotRejectsDuplicateModeKeys() {
        val port = FakePort(
            monitors = listOf(100L, 100L),
            modes = mapOf("\\\\.\\DISPLAY1" to listOf(Triple(1920, 1080, 60))),
            currentMode = mapOf("\\\\.\\DISPLAY1" to Triple(1920, 1080, 60)),
        )

        val failure = assertFailsWith<Win32DisplayException> {
            Win32Displays.snapshot(port)
        }

        assertEquals(13, failure.code)
    }

    @Test fun modeEnumerationOverflowIsRejectedInsteadOfTruncated() {
        val port = FakePort(
            monitors = listOf(100L),
            modes = mapOf(
                "\\\\.\\DISPLAY1" to (0..Win32Displays.MAX_MODES).map {
                    Triple(640, 480, 60)
                },
            ),
            currentMode = mapOf("\\\\.\\DISPLAY1" to Triple(640, 480, 60)),
        )

        val failure = assertFailsWith<Win32DisplayException> {
            Win32Displays.snapshot(port)
        }

        assertEquals(31, failure.code)
        assertEquals("\\\\.\\DISPLAY1:${Win32Displays.MAX_MODES}", port.devicesRequested.last())
    }

    @Test fun deviceNameIsParsedFromTheInfoBufferForTheModeWalk() {
        val port = FakePort(
            monitors = listOf(100L),
            modes = mapOf("\\\\.\\DISPLAY1" to listOf(Triple(1920, 1080, 60))),
            currentMode = mapOf("\\\\.\\DISPLAY1" to Triple(1920, 1080, 60)),
        )
        val display = Win32Displays.snapshot(port).single()
        assertEquals("\\\\.\\DISPLAY1", display.deviceName)
        assertFalse(display.primary)
        assertTrue(port.devicesRequested.contains("\\\\.\\DISPLAY1:-1"), "devices: ${port.devicesRequested}")
        assertTrue(port.devicesRequested.contains("\\\\.\\DISPLAY1:0"), "devices: ${port.devicesRequested}")
    }

    @Test fun currentModeFailureDoesNotPublishAPartialSnapshot() {
        val port = FakePort(
            monitors = listOf(100L),
            modes = mapOf("\\\\.\\DISPLAY1" to listOf(Triple(1920, 1080, 60))),
            lastErrorValue = 1168,
        )

        val failure = assertFailsWith<Win32DisplayException> { Win32Displays.snapshot(port) }

        assertEquals(1168, failure.code)
    }

    @Test fun missingFirstModeDoesNotPublishAnEmptyModeList() {
        val port = FakePort(
            monitors = listOf(100L),
            currentMode = mapOf("\\\\.\\DISPLAY1" to Triple(1920, 1080, 60)),
            lastErrorValue = 1168,
        )

        val failure = assertFailsWith<Win32DisplayException> { Win32Displays.snapshot(port) }

        assertEquals(1168, failure.code)
    }

    @Test fun unterminatedDeviceNameIsRejected() {
        val port = FakePort(
            monitors = listOf(100L),
            terminateDeviceName = false,
        )

        val failure = assertFailsWith<Win32DisplayException> { Win32Displays.snapshot(port) }

        assertEquals(13, failure.code)
    }
}
