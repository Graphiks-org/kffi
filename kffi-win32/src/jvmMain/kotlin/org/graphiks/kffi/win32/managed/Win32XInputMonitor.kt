package org.graphiks.kffi.win32.managed

import java.util.concurrent.TimeUnit

/** One detached gamepad observation. [identity] is new for every connection. */
public data class Win32XInputGamepad(
    public val identity: Long,
    public val slot: Int,
    public val capabilities: Win32XInputCapabilitiesValue,
    public val state: Win32XInputStateValue,
)

/** FIFO observations emitted by [Win32XInputMonitor]. */
public sealed interface Win32XInputEvent {
    /** The first observation, including an empty list when no slot is connected. */
    public data class Snapshot(public val gamepads: List<Win32XInputGamepad>) : Win32XInputEvent

    /** A slot that became connected after the initial snapshot. */
    public data class Connected(public val gamepad: Win32XInputGamepad) : Win32XInputEvent

    /** A connected slot whose copied scalar state changed. */
    public data class Changed(public val gamepad: Win32XInputGamepad) : Win32XInputEvent

    /** A slot that no longer reports a connected gamepad. */
    public data class Disconnected(public val slot: Int, public val identity: Long) : Win32XInputEvent
}

/**
 * Polls the four XInput slots and publishes detached observations in FIFO order.
 *
 * The first event is always [Win32XInputEvent.Snapshot]. Later events describe
 * connections, scalar state changes and disconnections. XInput has no persistent
 * physical-device name, so [Win32XInputGamepad.identity] is deliberately opaque
 * and is never reused after a disconnection. Callbacks run on the daemon poller
 * thread, outside the monitor's wait lock. [wakeUp] coalesces requests for an
 * immediate fresh sample; [close] is idempotent and waits only a bounded time.
 */
public class Win32XInputMonitor private constructor(
    private val port: Win32XInputNativePort,
    private val pollIntervalMillis: Long,
    private val closeTimeoutMillis: Long,
    private val onFailure: (Throwable) -> Unit,
    private val onEvent: (Win32XInputEvent) -> Unit,
    startWorker: Boolean,
) : AutoCloseable {
    @Suppress("PLATFORM_CLASS_MAPPED_TO_KOTLIN")
    private val signal = Object()
    private val previous = HashMap<Int, Win32XInputGamepad>()
    private var nextIdentity = 1L
    private var initialized = false
    private var wakeRequested = false

    @Volatile
    private var closed = false

    private val worker: Thread? = if (startWorker) {
        Thread(::run, "kffi-win32-xinput-monitor").apply {
            isDaemon = true
            start()
        }
    } else {
        null
    }

    public val isClosed: Boolean get() = closed
    internal val workerAlive: Boolean get() = worker?.isAlive == true

    /** Requests a fresh sample without waiting for the next polling interval. */
    public fun wakeUp() {
        synchronized(signal) {
            if (closed) return
            wakeRequested = true
            signal.notifyAll()
        }
    }

    override fun close() {
        synchronized(signal) {
            if (closed) return
            closed = true
            wakeRequested = true
            signal.notifyAll()
        }
        val current = worker
        if (current != null && Thread.currentThread() !== current) {
            current.join(closeTimeoutMillis)
            if (current.isAlive) report(IllegalStateException("XInput monitor did not stop before the close timeout"))
        }
    }

    private fun run() {
        try {
            while (!closed) {
                pollOnce()
                awaitNextPoll()
            }
        } catch (failure: Throwable) {
            if (!closed) report(failure)
        }
    }

    private fun awaitNextPoll() {
        synchronized(signal) {
            if (closed) return
            if (wakeRequested) {
                wakeRequested = false
                return
            }
            try {
                TimeUnit.MILLISECONDS.timedWait(signal, pollIntervalMillis)
            } catch (_: InterruptedException) {
                // Closing uses the same signal; an unrelated interrupt only requests a fresh sample.
            }
            wakeRequested = false
        }
    }

    /** Runs one sample on the caller. Internal for deterministic portable tests. */
    internal fun pollOnce() {
        if (closed) return
        val initial = ArrayList<Win32XInputGamepad>()
        val pending = ArrayList<Win32XInputEvent>()
        for (slot in 0 until Win32XInput.XUSER_MAX_COUNT) {
            if (closed) return
            try {
                val state = Win32XInput.getState(slot, port)
                val old = previous[slot]
                if (state == null) {
                    if (old != null) {
                        previous.remove(slot)
                        if (initialized) pending += Win32XInputEvent.Disconnected(slot, old.identity)
                    }
                    continue
                }
                val capabilities = old?.capabilities ?: Win32XInput.getCapabilities(slot, port)
                if (capabilities == null) {
                    if (old != null) {
                        previous.remove(slot)
                        if (initialized) pending += Win32XInputEvent.Disconnected(slot, old.identity)
                    }
                    continue
                }
                if (old == null) {
                    val gamepad = Win32XInputGamepad(allocateIdentity(), slot, capabilities, state)
                    previous[slot] = gamepad
                    if (initialized) pending += Win32XInputEvent.Connected(gamepad) else initial += gamepad
                } else if (!sameState(old.state, state)) {
                    val gamepad = old.copy(state = state)
                    previous[slot] = gamepad
                    if (initialized) pending += Win32XInputEvent.Changed(gamepad)
                }
            } catch (failure: Throwable) {
                // A failed slot is unknown, not disconnected; retain its last honest observation.
                report(failure)
            }
        }
        if (!initialized) {
            initialized = true
            emit(Win32XInputEvent.Snapshot(initial.toList()))
        } else {
            for (event in pending) {
                if (closed) break
                emit(event)
            }
        }
    }

    private fun allocateIdentity(): Long {
        val identity = nextIdentity
        nextIdentity += 1
        return identity
    }

    private fun sameState(left: Win32XInputStateValue, right: Win32XInputStateValue): Boolean =
        left.packetNumber == right.packetNumber &&
            left.buttons == right.buttons &&
            left.leftTrigger == right.leftTrigger &&
            left.rightTrigger == right.rightTrigger &&
            left.thumbLX == right.thumbLX &&
            left.thumbLY == right.thumbLY &&
            left.thumbRX == right.thumbRX &&
            left.thumbRY == right.thumbRY

    private fun emit(event: Win32XInputEvent) {
        if (closed) return
        try {
            onEvent(event)
        } catch (failure: Throwable) {
            report(failure)
        }
    }

    private fun report(failure: Throwable) {
        try {
            onFailure(failure)
        } catch (_: Throwable) {
            // A failure callback cannot be allowed to kill the polling thread silently.
        }
    }

    public companion object {
        private const val DEFAULT_CLOSE_TIMEOUT_MILLIS: Long = 1_000L

        /** Starts a daemon monitor. The first callback is the initial snapshot. */
        @JvmStatic
        public fun open(
            pollIntervalMillis: Long = 16L,
            onFailure: (Throwable) -> Unit = {},
            onEvent: (Win32XInputEvent) -> Unit,
        ): Win32XInputMonitor {
            require(pollIntervalMillis > 0) { "pollIntervalMillis must be positive" }
            return Win32XInputMonitor(
                Win32XInputNativePort.native,
                pollIntervalMillis,
                DEFAULT_CLOSE_TIMEOUT_MILLIS,
                onFailure,
                onEvent,
                startWorker = true,
            )
        }

        internal fun createForTesting(
            port: Win32XInputNativePort,
            pollIntervalMillis: Long = 1_000L,
            closeTimeoutMillis: Long = DEFAULT_CLOSE_TIMEOUT_MILLIS,
            startWorker: Boolean = false,
            onFailure: (Throwable) -> Unit = {},
            onEvent: (Win32XInputEvent) -> Unit,
        ): Win32XInputMonitor {
            require(pollIntervalMillis > 0) { "pollIntervalMillis must be positive" }
            require(closeTimeoutMillis >= 0) { "closeTimeoutMillis must not be negative" }
            return Win32XInputMonitor(
                port,
                pollIntervalMillis,
                closeTimeoutMillis,
                onFailure,
                onEvent,
                startWorker,
            )
        }
    }
}
