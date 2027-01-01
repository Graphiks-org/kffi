package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

class Win32DisplayModeLeaseTest {
    @Test
    fun openAppliesExactTargetAndReleaseRestoresEveryTouchedField() {
        val port = FakeDisplayModePort()
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()
        val target = display.modes[TARGET_INDEX]

        val lease = assertOpened(broker.open(display, target, Thread.currentThread()))

        assertEquals(listOf(Win32DisplaySettings.CDS_TEST, Win32DisplaySettings.CDS_FULLSCREEN), port.flags())
        assertEquals(Win32DisplayModeTerminal.Applied(target.key), lease.readback().terminal)
        assertEquals(target.key, lease.target.key)
        assertEquals(Win32Displays.modeKey(MONITOR, Win32DisplayFlags.ENUM_CURRENT_SETTINGS), lease.initial.key)

        val released = lease.release()

        assertEquals(Win32DisplayModeTerminal.Restored(lease.initial.key), released.terminal)
        assertTrue(released.failures.isEmpty())
        assertEquals(
            listOf(
                Win32DisplaySettings.CDS_TEST,
                Win32DisplaySettings.CDS_FULLSCREEN,
                0,
            ),
            port.flags(),
        )
        val restoration = port.changes.last().mode
        assertEquals(port.initial.fields or port.target.fields, restoration.fields)
        assertEquals(port.initial.positionX, restoration.positionX)
        assertEquals(port.initial.logPixels, restoration.logPixels)
        assertEquals(port.initial.width, restoration.width)
        assertEquals(port.initial.height, restoration.height)
        assertEquals(port.initial.hz, restoration.hz)
        val enumReads = port.enumCalls.size
        assertEquals(released, lease.release())
        assertEquals(Win32DisplayModeTerminal.Restored(lease.initial.key), lease.readback().terminal)
        assertEquals(3, port.changes.size, "cached release must not write")
        assertEquals(enumReads, port.enumCalls.size, "cached release and readback must not enumerate")
    }

    @Test
    fun simultaneousLeaseIsRefusedWithoutAnotherNativeWrite() {
        val port = FakeDisplayModePort()
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()
        val lease = assertOpened(broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()))
        val changes = port.changes.size

        val second = assertIs<Win32DisplayModeLeaseOpenResult.FailedBeforeApply>(
            broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()),
        )

        assertEquals(Win32DisplayModeOperation.ResolveTargetMode, second.failure.operation)
        assertEquals(changes, port.changes.size)
        lease.release()
        assertOpened(broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread())).release()
    }

    @Test
    fun staleTargetScalarsAreRefusedBeforeProbe() {
        val port = FakeDisplayModePort()
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()
        val target = display.modes[TARGET_INDEX]
        val stale = Win32DisplayModeValue(
            key = target.key,
            width = target.width + 1,
            height = target.height,
            hz = target.hz,
            bits = target.bits,
        )

        val result = assertIs<Win32DisplayModeLeaseOpenResult.FailedBeforeApply>(
            broker.open(display, stale, Thread.currentThread()),
        )

        assertEquals(Win32DisplayModeOperation.ResolveTargetMode, result.failure.operation)
        assertTrue(port.changes.isEmpty())
    }

    @Test
    fun driverPrivateDataIsRefusedBeforeProbe() {
        val port = FakeDisplayModePort(initialExtra = 4)
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()

        val result = assertIs<Win32DisplayModeLeaseOpenResult.FailedBeforeApply>(
            broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()),
        )

        assertEquals(Win32DisplayModeOperation.ReadInitialMode, result.failure.operation)
        assertEquals(50, result.failure.code)
        assertTrue(port.changes.isEmpty())
    }

    @Test
    fun probeRefusalDoesNotApplyOrRetainTheDevice() {
        val port = FakeDisplayModePort().apply { probeResult = -1 }
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()

        val refused = assertIs<Win32DisplayModeLeaseOpenResult.FailedBeforeApply>(
            broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()),
        )

        assertEquals(Win32DisplayModeOperation.ProbeTargetMode, refused.failure.operation)
        assertEquals(listOf(Win32DisplaySettings.CDS_TEST), port.flags())
        port.probeResult = 0
        assertOpened(broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread())).release()
    }

    @Test
    fun currentModeChangeDuringProbePreventsApply() {
        val port = FakeDisplayModePort()
        val foreign = port.foreign
        port.onChange = { flags, _ ->
            if (flags == Win32DisplaySettings.CDS_TEST) port.current = foreign
        }
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()

        val result = assertIs<Win32DisplayModeLeaseOpenResult.FailedBeforeApply>(
            broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()),
        )

        assertEquals(Win32DisplayModeOperation.ReadInitialMode, result.failure.operation)
        assertEquals(listOf(Win32DisplaySettings.CDS_TEST), port.flags())
        assertSame(foreign, port.current)
    }

    @Test
    fun applyFailureCleansUpAndReturnsNoRecoveryWhenRestorationIsCertified() {
        val port = FakeDisplayModePort().apply { applyResult = -1 }
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()

        val result = assertIs<Win32DisplayModeLeaseOpenResult.FailedAfterApply>(
            broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()),
        )

        assertEquals(Win32DisplayModeOperation.ApplyTargetMode, result.failure.operation)
        assertEquals(result.cleanup.terminal, result.terminal)
        assertIs<Win32DisplayModeTerminal.Restored>(result.terminal)
        assertNull(result.recovery)
        assertEquals(
            listOf(Win32DisplaySettings.CDS_TEST, Win32DisplaySettings.CDS_FULLSCREEN, 0),
            port.flags(),
        )
        port.applyResult = 0
        assertOpened(broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread())).release()
    }

    @Test
    fun applyDivergenceRetainsRecoveryWithoutOverwritingForeignMode() {
        val port = FakeDisplayModePort()
        val foreign = port.foreign
        port.onChange = { flags, _ ->
            if (flags == Win32DisplaySettings.CDS_FULLSCREEN) port.current = foreign
        }
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()

        val result = assertIs<Win32DisplayModeLeaseOpenResult.FailedAfterApply>(
            broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()),
        )

        assertEquals(Win32DisplayModeTerminal.Unknown, result.terminal)
        val recovery = assertNotNull(result.recovery)
        assertEquals(listOf(Win32DisplaySettings.CDS_TEST, Win32DisplaySettings.CDS_FULLSCREEN), port.flags())
        assertSame(foreign, port.current)
        assertIs<Win32DisplayModeLeaseOpenResult.FailedBeforeApply>(
            broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()),
        )

        port.onChange = { _, _ -> }
        port.current = port.target
        assertEquals(
            Win32DisplayModeTerminal.Restored(recovery.initial.key),
            recovery.release().terminal,
        )
    }

    @Test
    fun foreignDivergenceDuringReleaseIsNotOverwrittenAndCanBeRetried() {
        val port = FakeDisplayModePort()
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()
        val lease = assertOpened(broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()))
        val foreign = port.foreign
        port.current = foreign
        val changes = port.changes.size

        val diverged = lease.release()

        assertEquals(Win32DisplayModeTerminal.Unknown, diverged.terminal)
        assertEquals(changes, port.changes.size, "a foreign mode must not be overwritten")
        assertSame(foreign, port.current)
        port.current = port.target
        assertEquals(
            Win32DisplayModeTerminal.Restored(lease.initial.key),
            lease.release().terminal,
        )
        assertEquals(0, port.changes.last().flags)
    }

    @Test
    fun restoreFailureKeepsAppliedOwnerAndLaterReleaseRetries() {
        val port = FakeDisplayModePort()
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()
        val lease = assertOpened(broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()))
        port.restoreResult = -1

        val failed = lease.release()

        assertEquals(Win32DisplayModeTerminal.Applied(lease.target.key), failed.terminal)
        assertEquals(Win32DisplayModeOperation.RestoreInitialMode, failed.failures.single().operation)
        port.restoreResult = 0
        assertEquals(Win32DisplayModeTerminal.Restored(lease.initial.key), lease.release().terminal)
        assertEquals(listOf(0, 0), port.changes.takeLast(2).map { it.flags })
    }

    @Test
    fun successfulRestoreWriteStillRequiresMatchingReadback() {
        val port = FakeDisplayModePort()
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()
        val lease = assertOpened(broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()))
        port.onChange = { flags, _ ->
            if (flags == 0) port.current = port.foreign
        }

        val diverged = lease.release()

        assertEquals(Win32DisplayModeTerminal.Unknown, diverged.terminal)
        port.onChange = { _, _ -> }
        port.current = port.target
        assertEquals(Win32DisplayModeTerminal.Restored(lease.initial.key), lease.release().terminal)
    }

    @Test
    fun readFailureReturnsUnknownAndDoesNotRestoreBlindly() {
        val port = FakeDisplayModePort()
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()
        val lease = assertOpened(broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()))
        port.enumError = { index ->
            if (index == Win32DisplayFlags.ENUM_CURRENT_SETTINGS) {
                Win32DisplayException(5)
            } else {
                null
            }
        }
        val changes = port.changes.size

        assertEquals(Win32DisplayModeTerminal.Unknown, lease.readback().terminal)
        assertEquals(Win32DisplayModeTerminal.Unknown, lease.release().terminal)
        assertEquals(changes, port.changes.size)
        port.enumError = null
        assertEquals(Win32DisplayModeTerminal.Restored(lease.initial.key), lease.release().terminal)
    }

    @Test
    fun missingTargetKeyIsRefusedBeforeProbe() {
        val port = FakeDisplayModePort()
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()
        val missing = Win32DisplayModeValue(
            key = 0x777L,
            width = 1280,
            height = 720,
            hz = 59,
            bits = 32,
        )

        val result = assertIs<Win32DisplayModeLeaseOpenResult.FailedBeforeApply>(
            broker.open(display, missing, Thread.currentThread()),
        )

        assertEquals(Win32DisplayModeOperation.ResolveTargetMode, result.failure.operation)
        assertTrue(port.changes.isEmpty())
    }

    @Test
    fun identicalModeStillUsesTemporaryApplyAndRestorationWrites() {
        val port = FakeDisplayModePort()
        port.current = port.target
        val broker = Win32DisplayModeBroker(port)
        val display = port.display(port.target.toValue())
        val lease = assertOpened(broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()))

        assertEquals(listOf(Win32DisplaySettings.CDS_TEST, Win32DisplaySettings.CDS_FULLSCREEN), port.flags())
        lease.release()
        assertEquals(
            listOf(Win32DisplaySettings.CDS_TEST, Win32DisplaySettings.CDS_FULLSCREEN, 0),
            port.flags(),
        )
    }

    @Test
    fun restorationUnionIncludesFieldsSelectedOnlyByTarget() {
        val initial = nativeMode(
            key = Win32Displays.modeKey(MONITOR, Win32DisplayFlags.ENUM_CURRENT_SETTINGS),
            width = 1920,
            height = 1080,
            hz = 60,
            fields = Win32DisplayModeFieldMarks.REQUIRED_MODE_FIELDS,
            logPixels = 96,
        )
        val target = nativeMode(
            key = Win32Displays.modeKey(MONITOR, TARGET_INDEX),
            width = 1280,
            height = 720,
            hz = 59,
            fields = Win32DisplayModeFieldMarks.REQUIRED_MODE_FIELDS or
                Win32DisplayModeFieldMarks.DISPLAY_FREQUENCY or
                Win32DisplayModeFieldMarks.LOG_PIXELS,
            logPixels = 0,
        )

        val restoration = initial.withFields(initial.fields or target.fields)

        assertEquals(initial.fields or target.fields, restoration.fields)
        assertTrue(restoration.matches(initial))
        assertTrue(!restoration.matches(target))
        assertEquals(60, restoration.hz)
        assertEquals(96, restoration.logPixels)
    }

    @Test
    fun wrongThreadCannotReadbackOrRelease() {
        val port = FakeDisplayModePort()
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()
        val lease = assertOpened(broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()))
        val failures = mutableListOf<Throwable>()
        val changes = port.changes.size

        val worker = Thread {
            failures += assertFailsWith<IllegalStateException> { lease.readback() }
            failures += assertFailsWith<IllegalStateException> { lease.release() }
        }
        worker.start()
        worker.join(5_000L)

        assertTrue(!worker.isAlive)
        assertEquals(2, failures.size)
        assertEquals(changes, port.changes.size)
        lease.release()
    }

    @Test
    fun fieldMasksIgnoreNaturalEnumerationDifferencesButRestorationUnionCoversThem() {
        val initial = nativeMode(
            key = Win32Displays.modeKey(MONITOR, Win32DisplayFlags.ENUM_CURRENT_SETTINGS),
            width = 3584,
            height = 2240,
            hz = 59,
            fields = CURRENT_FIELDS,
            positionX = 100,
            logPixels = 192,
        )
        val target = nativeMode(
            key = Win32Displays.modeKey(MONITOR, TARGET_INDEX),
            width = 3584,
            height = 2240,
            hz = 59,
            fields = TARGET_FIELDS,
            positionX = 0,
            logPixels = 0,
        )

        assertTrue(target.matches(initial), "unrequested position/logPixels must not cause a false mismatch")
        assertTrue(!initial.matches(target), "the initial mask still certifies its requested position")
        assertTrue(!initial.currentSnapshotEquals(target))
        val restoration = initial.withFields(initial.fields or target.fields)
        assertTrue(restoration.matches(initial))
        assertTrue(!restoration.matches(target), "the union must include the initial position field")
        assertEquals(192, restoration.logPixels)
        assertEquals(100, restoration.positionX)
    }

    @Test
    fun resolutionFindsExactTargetBeyondLegacyByteIndices() {
        val extraModes = lateModes()
        val port = FakeDisplayModePort(extraModes = extraModes)
        val display = port.display()
        val target = display.modes[271]

        val resolution = resolveNativeDisplayMode(display, target, port)

        assertEquals(target.key, resolution.target.key)
        assertTrue(resolution.target.hasSameScalars(target))
        assertEquals((0..272).toList() + listOf(-1), port.enumCalls)
        assertTrue(port.changes.isEmpty())
    }

    @Test
    fun leaseAppliesAndRestoresTargetBeyondLegacyByteIndices() {
        val port = FakeDisplayModePort(extraModes = lateModes())
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()
        val target = display.modes[271]

        val lease = assertOpened(broker.open(display, target, Thread.currentThread()))

        assertEquals(Win32DisplayModeTerminal.Applied(target.key), lease.readback().terminal)
        val released = lease.release()
        assertEquals(Win32DisplayModeTerminal.Restored(lease.initial.key), released.terminal)
        assertTrue(released.failures.isEmpty())
        assertEquals(
            listOf(
                Win32DisplaySettings.CDS_TEST,
                Win32DisplaySettings.CDS_FULLSCREEN,
                0,
            ),
            port.flags(),
        )
        val restoration = port.changes.last().mode
        assertEquals(port.initial.fields or TARGET_FIELDS, restoration.fields)
        assertEquals(port.initial.width, restoration.width)
        assertEquals(port.initial.height, restoration.height)
        assertEquals(port.initial.hz, restoration.hz)
        assertEquals(port.initial.bits, restoration.bits)
    }

    @Test
    fun enumerationErrorIsRefusedBeforeProbe() {
        val port = FakeDisplayModePort().apply { lastErrorValue = 1168 }
        val broker = Win32DisplayModeBroker(port)
        val display = port.display()

        val result = assertIs<Win32DisplayModeLeaseOpenResult.FailedBeforeApply>(
            broker.open(display, display.modes[TARGET_INDEX], Thread.currentThread()),
        )

        assertEquals(Win32DisplayModeOperation.ResolveTargetMode, result.failure.operation)
        assertEquals(1168, result.failure.code)
        assertTrue(port.changes.isEmpty())
    }

    @Test
    fun targetFromAnotherDisplaySnapshotIsRefusedBeforeReadsOrWrites() {
        val portA = FakeDisplayModePort(monitor = 1L)
        val portB = FakeDisplayModePort(monitor = 2L)
        val brokerB = Win32DisplayModeBroker(portB)
        val displayA = portA.display()
        val displayB = portB.display()
        val targetA = displayA.modes[TARGET_INDEX]
        val targetB = displayB.modes[TARGET_INDEX]
        assertEquals(1L, targetA.key shr 32)
        assertEquals(2L, targetB.key shr 32)
        assertTrue(targetA.key != targetB.key)

        val result = assertIs<Win32DisplayModeLeaseOpenResult.FailedBeforeApply>(
            brokerB.open(displayB, targetA, Thread.currentThread()),
        )

        assertEquals(Win32DisplayModeOperation.ResolveTargetMode, result.failure.operation)
        assertTrue(portB.enumCalls.isEmpty())
        assertTrue(portB.changes.isEmpty())
    }

    @Test
    fun strictReadNormalizesMissingNativeErrorCode() {
        val results = listOf(
            Win32DisplayEnumerationResult.End,
            Win32DisplayEnumerationResult.Error(0),
        )

        for (result in results) {
            val port = FakeDisplayModePort().apply { currentEnumerationResult = result }

            val failure = assertFailsWith<Win32DisplayModeOperationException> {
                readNativeDisplayMode(
                    port,
                    DEVICE,
                    MONITOR,
                    Win32DisplayFlags.ENUM_CURRENT_SETTINGS,
                    Win32DisplayModeOperation.ReadInitialMode,
                )
            }

            assertEquals(Win32Displays.ERROR_GEN_FAILURE, failure.failure.code)
        }
    }

    private fun assertOpened(
        result: Win32DisplayModeLeaseOpenResult,
    ): Win32DisplayModeLease = assertIs<Win32DisplayModeLeaseOpenResult.Opened>(result).lease

}

private data class RecordedDisplayChange(
    val flags: Int,
    val mode: Win32NativeDisplayMode,
)

private class FakeDisplayModePort(
    initialExtra: Int = 0,
    extraModes: List<Win32NativeDisplayMode> = emptyList(),
    private val monitor: Long = MONITOR,
) : Win32DisplayModeNativePort {
    val initial = nativeMode(
        key = Win32Displays.modeKey(monitor, Win32DisplayFlags.ENUM_CURRENT_SETTINGS),
        width = 1920,
        height = 1080,
        hz = 60,
        fields = CURRENT_FIELDS,
        positionX = 20,
        logPixels = 192,
        driverExtra = initialExtra,
    )
    val target = nativeMode(
        key = Win32Displays.modeKey(monitor, TARGET_INDEX),
        width = 1280,
        height = 720,
        hz = 59,
        fields = TARGET_FIELDS,
    )
    val foreign = nativeMode(
        key = 999L,
        width = 640,
        height = 480,
        hz = 60,
        fields = CURRENT_FIELDS,
        positionX = 500,
    )
    private val other = nativeMode(
        key = Win32Displays.modeKey(monitor, 0),
        width = 1024,
        height = 768,
        hz = 60,
        fields = TARGET_FIELDS,
    )
    private val modes = listOf(other, target) + extraModes
    var current: Win32NativeDisplayMode = initial
    val changes = mutableListOf<RecordedDisplayChange>()
    val enumCalls = mutableListOf<Int>()
    var probeResult: Int = 0
    var applyResult: Int = 0
    var restoreResult: Int = 0
    var onChange: (Int, Win32NativeDisplayMode) -> Unit = { _, _ -> }
    var enumError: ((Int) -> Throwable?)? = null
    var lastErrorValue: Int = 0
    var currentEnumerationResult: Win32DisplayEnumerationResult? = null

    fun display(currentValue: Win32DisplayModeValue = initial.toValue()): Win32DisplaySnapshotValue = Win32DisplaySnapshotValue(
        monitor = monitor,
        left = 0,
        top = 0,
        right = initial.width,
        bottom = initial.height,
        workLeft = 0,
        workTop = 0,
        workRight = initial.width,
        workBottom = initial.height - 40,
        scale = 1.0,
        modes = modes.map { it.toValue() },
        current = currentValue,
    ).also {
        it.deviceName = DEVICE
        it.primary = true
    }

    fun flags(): List<Int> = changes.map { it.flags }

    override fun enumSettings(
        device: String,
        indexOrCurrent: Int,
        devmode: MemorySegment,
    ): Win32DisplayEnumerationResult {
        check(device == DEVICE)
        enumCalls += indexOrCurrent
        enumError?.invoke(indexOrCurrent)?.let { throw it }
        if (indexOrCurrent == Win32DisplayFlags.ENUM_CURRENT_SETTINGS) {
            currentEnumerationResult?.let { return it }
        }
        val mode = if (indexOrCurrent == Win32DisplayFlags.ENUM_CURRENT_SETTINGS) {
            current
        } else {
            modes.getOrNull(indexOrCurrent)
        }
        if (mode == null) {
            return if (lastErrorValue == 0 || lastErrorValue == 259) {
                Win32DisplayEnumerationResult.End
            } else {
                Win32DisplayEnumerationResult.Error(lastErrorValue)
            }
        }
        mode.copyTo(devmode)
        return Win32DisplayEnumerationResult.Mode
    }

    override fun changeSettings(device: String, devmode: MemorySegment, flags: Int): Int {
        check(device == DEVICE)
        val written = Win32NativeDisplayMode.read(
            devmode,
            Win32Displays.modeKey(monitor, Win32DisplayFlags.ENUM_CURRENT_SETTINGS),
            Win32DisplayModeOperation.Readback,
        )
        changes += RecordedDisplayChange(flags, written)
        val result = when (flags) {
            Win32DisplaySettings.CDS_TEST -> probeResult
            Win32DisplaySettings.CDS_FULLSCREEN -> applyResult
            0 -> restoreResult
            else -> error("unexpected display flags $flags")
        }
        if (result == 0 && flags != Win32DisplaySettings.CDS_TEST) current = written
        onChange(flags, written)
        return result
    }

    override fun lastError(): Int = lastErrorValue
}

private const val MONITOR: Long = 0x1234L
private const val TARGET_INDEX: Int = 1
private const val DEVICE: String = "\\\\.\\DISPLAY1"
private val TARGET_FIELDS: Int =
    Win32DisplayModeFieldMarks.REQUIRED_MODE_FIELDS or
        Win32DisplayModeFieldMarks.DISPLAY_FLAGS or
        Win32DisplayModeFieldMarks.DISPLAY_FREQUENCY or
        Win32DisplayModeFieldMarks.DISPLAY_ORIENTATION
private val CURRENT_FIELDS: Int =
    TARGET_FIELDS or Win32DisplayModeFieldMarks.POSITION or
        Win32DisplayModeFieldMarks.DISPLAY_FIXED_OUTPUT

private fun lateModes(): List<Win32NativeDisplayMode> = (2..271).map { index ->
    nativeMode(
        key = Win32Displays.modeKey(MONITOR, index),
        width = 1600 + index,
        height = 900 + index,
        hz = 60,
        fields = TARGET_FIELDS,
    )
}

private fun nativeMode(
    key: Long,
    width: Int,
    height: Int,
    hz: Int,
    bits: Int = 32,
    fields: Int = TARGET_FIELDS,
    positionX: Int = 0,
    positionY: Int = 0,
    orientation: Int = 0,
    fixedOutput: Int = 0,
    logPixels: Int = 0,
    driverExtra: Int = 0,
    displayFlags: Int = 0,
): Win32NativeDisplayMode = Arena.ofConfined().use { arena ->
    val segment = arena.allocate(220L, 4)
    for (index in 0 until 220) segment.set(ValueLayout.JAVA_BYTE, index.toLong(), 0.toByte())
    segment.set(ValueLayout.JAVA_SHORT, 68, 220.toShort())
    segment.set(ValueLayout.JAVA_SHORT, 70, driverExtra.toShort())
    segment.set(ValueLayout.JAVA_INT, 72, fields)
    segment.set(ValueLayout.JAVA_INT, 76, positionX)
    segment.set(ValueLayout.JAVA_INT, 80, positionY)
    segment.set(ValueLayout.JAVA_INT, 84, orientation)
    segment.set(ValueLayout.JAVA_INT, 88, fixedOutput)
    segment.set(ValueLayout.JAVA_SHORT, 166, logPixels.toShort())
    segment.set(ValueLayout.JAVA_INT, 168, bits)
    segment.set(ValueLayout.JAVA_INT, 172, width)
    segment.set(ValueLayout.JAVA_INT, 176, height)
    segment.set(ValueLayout.JAVA_INT, 180, displayFlags)
    segment.set(ValueLayout.JAVA_INT, 184, hz)
    Win32NativeDisplayMode.read(
        segment,
        key,
        Win32DisplayModeOperation.ResolveTargetMode,
    )
}
