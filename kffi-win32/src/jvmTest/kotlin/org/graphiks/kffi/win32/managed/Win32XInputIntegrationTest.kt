package org.graphiks.kffi.win32.managed

import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.test.Test
import kotlin.test.BeforeTest
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertTrue

class Win32XInputIntegrationTest {
    @BeforeTest fun nativeGate() {
        assumeTrue(System.getProperty("os.name").startsWith("Windows"))
        assumeTrue(System.getenv("KFFI_WIN32_INTEGRATION") == "1")
    }

    @Test fun nativeMonitorPublishesSnapshotAndStopsWithoutInventingInput() {
        val events = LinkedBlockingQueue<Win32XInputEvent>()
        val failures = LinkedBlockingQueue<Throwable>()
        val monitor = Win32XInputMonitor.open(
            pollIntervalMillis = 1_000L,
            onFailure = failures::put,
            onEvent = events::put,
        )
        try {
            val snapshot = assertIs<Win32XInputEvent.Snapshot>(events.poll(10, TimeUnit.SECONDS))
            assertEquals(snapshot.gamepads.size, snapshot.gamepads.map { it.slot }.distinct().size)
            snapshot.gamepads.forEach { gamepad ->
                assertTrue(gamepad.slot in 0 until Win32XInput.XUSER_MAX_COUNT)
                assertTrue(gamepad.identity > 0)
                assertTrue(gamepad.state.packetNumber >= 0)
                assertTrue(gamepad.state.buttons in 0..0xFFFF)
                assertEquals(1, gamepad.capabilities.type)
            }
            // An empty snapshot is honest on a runner without a physical controller.
            // This test certifies the native monitor path, not physical gamepad input.
            for (index in 0 until Win32XInput.XUSER_MAX_COUNT) {
                val state = Win32XInput.getState(index)
                val capabilities = Win32XInput.getCapabilities(index)
                if (state != null && capabilities != null) {
                    assertTrue(state.buttons in 0..0xFFFF)
                    assertEquals(1, capabilities.type)
                }
            }
            assertTrue(failures.isEmpty())
        } finally {
            monitor.close()
        }
        assertTrue(monitor.isClosed)
        assertFalse(monitor.workerAlive)
        assertTrue(failures.isEmpty())
    }
}
