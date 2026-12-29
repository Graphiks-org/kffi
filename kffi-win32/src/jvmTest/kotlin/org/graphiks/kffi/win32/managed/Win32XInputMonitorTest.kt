package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicReferenceArray
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNotEquals
import kotlin.test.assertTrue

class Win32XInputMonitorTest {
    private data class Sample(
        val state: Win32XInputStateValue,
        val capabilities: Win32XInputCapabilitiesValue,
    )

    private class FakePort : Win32XInputNativePort {
        val samples = AtomicReferenceArray<Sample?>(Win32XInput.XUSER_MAX_COUNT)
        val failures = AtomicReferenceArray<Int?>(Win32XInput.XUSER_MAX_COUNT)

        override fun getState(index: Int, state: MemorySegment): Int {
            failures.get(index)?.let { return it }
            val sample = samples.get(index) ?: return Win32XInput.ERROR_DEVICE_NOT_CONNECTED
            state.set(ValueLayout.JAVA_INT, 0, sample.state.packetNumber)
            state.set(ValueLayout.JAVA_SHORT, 4, sample.state.buttons.toShort())
            state.set(ValueLayout.JAVA_BYTE, 6, sample.state.leftTrigger.toByte())
            state.set(ValueLayout.JAVA_BYTE, 7, sample.state.rightTrigger.toByte())
            state.set(ValueLayout.JAVA_SHORT, 8, sample.state.thumbLX.toShort())
            state.set(ValueLayout.JAVA_SHORT, 10, sample.state.thumbLY.toShort())
            state.set(ValueLayout.JAVA_SHORT, 12, sample.state.thumbRX.toShort())
            state.set(ValueLayout.JAVA_SHORT, 14, sample.state.thumbRY.toShort())
            return 0
        }

        override fun getCapabilities(index: Int, caps: MemorySegment): Int {
            failures.get(index)?.let { return it }
            val sample = samples.get(index) ?: return Win32XInput.ERROR_DEVICE_NOT_CONNECTED
            val value = sample.capabilities
            caps.set(ValueLayout.JAVA_BYTE, 0, value.type.toByte())
            caps.set(ValueLayout.JAVA_BYTE, 1, value.subType.toByte())
            caps.set(ValueLayout.JAVA_SHORT, 2, value.flags.toShort())
            caps.set(ValueLayout.JAVA_SHORT, 4, value.buttons.toShort())
            caps.set(ValueLayout.JAVA_BYTE, 6, value.leftTrigger.toByte())
            caps.set(ValueLayout.JAVA_BYTE, 7, value.rightTrigger.toByte())
            caps.set(ValueLayout.JAVA_SHORT, 8, value.thumbLX.toShort())
            caps.set(ValueLayout.JAVA_SHORT, 10, value.thumbLY.toShort())
            caps.set(ValueLayout.JAVA_SHORT, 12, value.thumbRX.toShort())
            caps.set(ValueLayout.JAVA_SHORT, 14, value.thumbRY.toShort())
            caps.set(ValueLayout.JAVA_SHORT, 16, value.vibrationLeft.toShort())
            caps.set(ValueLayout.JAVA_SHORT, 18, value.vibrationRight.toShort())
            return 0
        }

        override fun setVibration(index: Int, vibration: MemorySegment): Int = 0
        override fun getBatteryInformation(index: Int, battery: MemorySegment): Int =
            Win32XInput.ERROR_DEVICE_NOT_CONNECTED
        override fun lastError(): Int = 0
    }

    @Test fun initialSnapshotContainsConnectedSlotsWithoutConnectionEvents() {
        val port = FakePort()
        port.samples.set(0, sample(packet = 4, buttons = 1))
        port.samples.set(2, sample(packet = 8, buttons = 2))
        val events = mutableListOf<Win32XInputEvent>()
        val monitor = Win32XInputMonitor.createForTesting(port, onEvent = events::add)

        monitor.pollOnce()

        val snapshot = assertIs<Win32XInputEvent.Snapshot>(events.single())
        assertEquals(listOf(0, 2), snapshot.gamepads.map { it.slot })
        assertEquals(listOf(1L, 2L), snapshot.gamepads.map { it.identity })
        assertEquals(4, snapshot.gamepads[0].state.packetNumber)
        assertEquals(1, snapshot.gamepads[0].capabilities.type)
        monitor.pollOnce()
        assertEquals(1, events.size, "unchanged samples must not produce events")
        monitor.close()
    }

    @Test fun connectionChangeDisconnectionAndReconnectionAreFifoWithFreshIdentity() {
        val port = FakePort()
        val events = mutableListOf<Win32XInputEvent>()
        val monitor = Win32XInputMonitor.createForTesting(port, onEvent = events::add)
        monitor.pollOnce()
        assertIs<Win32XInputEvent.Snapshot>(events[0])

        port.samples.set(0, sample(packet = 1, buttons = 1))
        monitor.pollOnce()
        val connected = assertIs<Win32XInputEvent.Connected>(events[1])
        assertEquals(0, connected.gamepad.slot)
        assertEquals(1, connected.gamepad.state.buttons)

        monitor.pollOnce()
        assertEquals(2, events.size, "an unchanged connected sample is suppressed")

        port.samples.set(0, sample(packet = 2, buttons = 3, leftTrigger = 99))
        monitor.pollOnce()
        val changed = assertIs<Win32XInputEvent.Changed>(events[2])
        assertEquals(connected.gamepad.identity, changed.gamepad.identity)
        assertEquals(3, changed.gamepad.state.buttons)
        assertEquals(99, changed.gamepad.state.leftTrigger)

        port.samples.set(0, null)
        monitor.pollOnce()
        val disconnected = assertIs<Win32XInputEvent.Disconnected>(events[3])
        assertEquals(0, disconnected.slot)
        assertEquals(connected.gamepad.identity, disconnected.identity)

        port.samples.set(0, sample(packet = 1, buttons = 7))
        monitor.pollOnce()
        val reconnected = assertIs<Win32XInputEvent.Connected>(events[4])
        assertNotEquals(connected.gamepad.identity, reconnected.gamepad.identity)
        assertEquals(7, reconnected.gamepad.state.buttons)
        assertEquals(5, events.size)
        monitor.close()
    }

    @Test fun callbackFailureIsReportedAndLaterSamplesContinue() {
        val port = FakePort()
        val events = mutableListOf<Win32XInputEvent>()
        val failures = mutableListOf<Throwable>()
        val monitor = Win32XInputMonitor.createForTesting(
            port,
            onFailure = failures::add,
            onEvent = {
                events += it
                if (it is Win32XInputEvent.Snapshot) throw IllegalStateException("listener failure")
            },
        )

        monitor.pollOnce()
        assertEquals(1, failures.size)
        assertIs<IllegalStateException>(failures.single())
        port.samples.set(1, sample(buttons = 4))
        monitor.pollOnce()
        assertIs<Win32XInputEvent.Connected>(events[1])
        assertEquals(1, failures.size)
        monitor.close()
    }

    @Test fun nativeFailureIsUnknownRatherThanAnInventedDisconnection() {
        val port = FakePort()
        port.samples.set(0, sample(buttons = 1))
        val events = mutableListOf<Win32XInputEvent>()
        val failures = mutableListOf<Throwable>()
        val monitor = Win32XInputMonitor.createForTesting(port, onFailure = failures::add, onEvent = events::add)
        monitor.pollOnce()
        val identity = assertIs<Win32XInputEvent.Snapshot>(events[0]).gamepads.single().identity

        port.failures.set(0, 5)
        monitor.pollOnce()
        assertEquals(1, events.size, "a failed read must not emit a disconnection")
        assertEquals(5, assertIs<Win32XInputException>(failures.single()).code)

        port.failures.set(0, null)
        port.samples.set(0, null)
        monitor.pollOnce()
        val disconnected = assertIs<Win32XInputEvent.Disconnected>(events[1])
        assertEquals(identity, disconnected.identity)
        monitor.close()
    }

    @Test fun wakeUpInterruptsLongWaitAndCloseTerminatesWorker() {
        val port = FakePort()
        val events = LinkedBlockingQueue<Win32XInputEvent>()
        val monitor = Win32XInputMonitor.createForTesting(
            port,
            pollIntervalMillis = 60_000L,
            startWorker = true,
            onEvent = events::put,
        )
        try {
            assertIs<Win32XInputEvent.Snapshot>(events.poll(5, TimeUnit.SECONDS))
            port.samples.set(0, sample(buttons = 8))
            monitor.wakeUp()
            val connected = events.poll(5, TimeUnit.SECONDS)
            assertIs<Win32XInputEvent.Connected>(connected)
            assertEquals(8, connected.gamepad.state.buttons)
        } finally {
            monitor.close()
        }
        assertTrue(monitor.isClosed)
        assertFalse(monitor.workerAlive)
        monitor.close()
    }

    private fun sample(
        packet: Int = 1,
        buttons: Int = 0,
        leftTrigger: Int = 0,
    ): Sample = Sample(
        Win32XInputStateValue(
            packetNumber = packet,
            buttons = buttons,
            leftTrigger = leftTrigger,
            rightTrigger = 0,
            thumbLX = 0,
            thumbLY = 0,
            thumbRX = 0,
            thumbRY = 0,
        ),
        Win32XInputCapabilitiesValue(
            type = 1,
            subType = 1,
            flags = 0,
            buttons = 0xFFFF,
            leftTrigger = 0xFF,
            rightTrigger = 0xFF,
            thumbLX = 0xFFFF,
            thumbLY = 0xFFFF,
            thumbRX = 0xFFFF,
            thumbRY = 0xFFFF,
            vibrationLeft = 0xFFFF,
            vibrationRight = 0xFFFF,
        ),
    )
}
