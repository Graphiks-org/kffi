package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.win32.generated.init
import org.graphiks.kffi.win32.generated.tagRAWINPUTDEVICE

/** The scalar fields of one native raw-input registration. */
internal data class Win32RawInputRegistration(
    val usagePage: Int,
    val usage: Int,
    val flags: Int,
    val hwnd: Long,
)

/**
 * One thread-confined handle to the process-brokered relative-mouse registration.
 *
 * The broker preserves foreign registrations and proves ownership through native readback before
 * every retarget. Closing a handle never removes the native registration: the observed hosts refuse
 * RIDEV_REMOVE for this usage, so the registration remains process-lifetime and a later handle can
 * acquire it only when its readback still matches the broker's owned fields.
 */
public class Win32RawInputRouter internal constructor(
    private val broker: Win32RawInputBroker,
    internal val ownerThread: Thread,
) : AutoCloseable {
    internal var generation: Long = 0L
    internal var closed: Boolean = false

    /** Moves this handle's owned registration to [hwnd] and certifies the native readback. */
    public fun retarget(hwnd: Long): Unit {
        checkThread()
        require(hwnd != 0L)
        broker.retarget(this, hwnd)
    }

    /**
     * Copies one payload for the current target. Late, closed, stale-HWND and non-relative payloads
     * return null; native copy failures throw [Win32RawInputException] on this owner thread.
     */
    public fun read(hwnd: Long, lParam: Long): Win32RawMotion? {
        checkThread()
        return broker.read(this, hwnd, lParam)
    }

    /** Invalidates this handle without changing the process-lifetime native registration. */
    override fun close() {
        checkThread()
        if (closed) return
        broker.close(this)
    }

    private fun checkThread() {
        if (Thread.currentThread() !== ownerThread) {
            throw Win32RawInputException(Win32RawInput.WRONG_THREAD)
        }
    }

    public companion object {
        private val processBroker = Win32RawInputBroker(Win32RawInputNativePort.native)

        /**
         * Acquires the process registration on [hwnd]. A simultaneously active handle or any
         * foreign preexisting registration is refused rather than overwritten.
         */
        public fun acquire(hwnd: Long): Win32RawInputRouter {
            check(Win32ControlWindow.isSupported()) {
                "Win32 raw input requires Windows; this platform (" +
                    System.getProperty("os.name") + ") is unsupported — no native library was loaded."
            }
            init()
            return acquireOwned(hwnd, processBroker)
        }

        internal fun acquireForTesting(
            hwnd: Long,
            broker: Win32RawInputBroker,
        ): Win32RawInputRouter = acquireOwned(hwnd, broker)

        private fun acquireOwned(
            hwnd: Long,
            broker: Win32RawInputBroker,
        ): Win32RawInputRouter {
            require(hwnd != 0L)
            val router = Win32RawInputRouter(broker, Thread.currentThread())
            try {
                broker.acquire(router, hwnd)
                return router
            } catch (failure: Throwable) {
                router.closed = true
                throw failure
            }
        }
    }
}

/** Owns the proof and current target of one process-lifetime native registration. */
internal class Win32RawInputBroker(
    private val port: Win32RawInputNativePort,
) {
    private val lock = Any()
    private var owned: Win32RawInputRegistration? = null
    private var active: Win32RawInputRouter? = null
    private var targetHwnd: Long = 0L
    private var targetThread: Thread? = null
    private var generation: Long = 0L

    fun acquire(router: Win32RawInputRouter, hwnd: Long): Unit = synchronized(lock) {
        if (router.closed) throw Win32RawInputException(Win32RawInput.DISCONNECTED)
        val current = active
        if (current != null && current !== router) {
            throw Win32RawInputException(Win32RawInput.FOREIGN_REGISTERED)
        }
        activateLocked(router, hwnd)
        active = router
    }

    fun retarget(router: Win32RawInputRouter, hwnd: Long): Unit = synchronized(lock) {
        if (router.closed) throw Win32RawInputException(Win32RawInput.DISCONNECTED)
        if (active !== router) throw Win32RawInputException(Win32RawInput.FOREIGN_REGISTERED)
        activateLocked(router, hwnd)
    }

    fun read(router: Win32RawInputRouter, hwnd: Long, lParam: Long): Win32RawMotion? =
        synchronized(lock) {
            if (router.closed || active !== router || router.generation != generation ||
                targetHwnd != hwnd || targetThread !== router.ownerThread
            ) {
                return@synchronized null
            }
            readWin32RawMotion(port, lParam) { failure -> throw failure }
        }

    fun close(router: Win32RawInputRouter): Unit = synchronized(lock) {
        if (router.closed) return@synchronized
        router.closed = true
        if (active === router) {
            active = null
            targetHwnd = 0L
            targetThread = null
            generation += 1L
        }
    }

    /** Called with [lock] held. Every native mutation is followed by an exact readback. */
    private fun activateLocked(router: Win32RawInputRouter, hwnd: Long) {
        proveOwnershipLocked()
        val next = Win32RawInputRegistration(
            usagePage = Win32RawInputFlags.USAGE_PAGE_GENERIC,
            usage = Win32RawInputFlags.USAGE_MOUSE,
            flags = 0,
            hwnd = hwnd,
        )
        if (owned != next) {
            try {
                writeRegistration(port, next)
                val readback = readRegistrations(port)
                if (readback != listOf(next)) {
                    invalidateLocked()
                    throw Win32RawInputException(Win32RawInput.OWNERSHIP_UNPROVEN)
                }
            } catch (failure: Throwable) {
                if (owned != null || active != null) invalidateLocked()
                throw failure
            }
        }
        owned = next
        targetHwnd = hwnd
        targetThread = router.ownerThread
        generation += 1L
        router.generation = generation
    }

    /** Called with [lock] held. Any mismatch revokes admission before another write can occur. */
    private fun proveOwnershipLocked() {
        val expected = owned
        val registrations = try {
            readRegistrations(port)
        } catch (failure: Throwable) {
            invalidateLocked()
            throw failure
        }
        if (expected == null) {
            if (registrations.isNotEmpty()) {
                throw Win32RawInputException(Win32RawInput.FOREIGN_REGISTERED)
            }
        } else if (registrations != listOf(expected)) {
            invalidateLocked()
            throw Win32RawInputException(Win32RawInput.OWNERSHIP_UNPROVEN)
        }
    }

    /** Called with [lock] held. No compensating native write is attempted after ownership is lost. */
    private fun invalidateLocked() {
        active?.closed = true
        active = null
        owned = null
        targetHwnd = 0L
        targetThread = null
        generation += 1L
    }
}

private fun readRegistrations(
    port: Win32RawInputNativePort,
): List<Win32RawInputRegistration> = Arena.ofConfined().use { arena ->
    val structSize = tagRAWINPUTDEVICE.byteSize
    val buffer = arena.allocate(structSize * Win32RawInput.DEVICE_PROBE_COUNT, 8)
    val countPointer = arena.allocate(ValueLayout.JAVA_INT)
    countPointer.set(ValueLayout.JAVA_INT, 0, Win32RawInput.DEVICE_PROBE_COUNT)
    val count = port.registeredDevices(buffer, countPointer, structSize.toInt())
    // The native return value is the number written. With zero registrations, the output count can
    // remain at its input capacity, so it must not be used as the successful result count.
    if (count < 0) throw Win32RawInputException(port.lastError())
    if (count !in 0..Win32RawInput.DEVICE_PROBE_COUNT) {
        throw Win32RawInputException(Win32RawInput.OWNERSHIP_UNPROVEN)
    }
    List(count) { index ->
        val base = structSize * index
        Win32RawInputRegistration(
            usagePage = buffer.get(
                ValueLayout.JAVA_SHORT,
                base + Win32RawInput.DEVICE_USAGE_PAGE_OFFSET,
            ).toInt() and 0xFFFF,
            usage = buffer.get(
                ValueLayout.JAVA_SHORT,
                base + Win32RawInput.DEVICE_USAGE_OFFSET,
            ).toInt() and 0xFFFF,
            flags = buffer.get(ValueLayout.JAVA_INT, base + Win32RawInput.DEVICE_FLAGS_OFFSET),
            hwnd = buffer.get(ValueLayout.ADDRESS, base + Win32RawInput.DEVICE_HWND_OFFSET).address(),
        )
    }
}

private fun writeRegistration(
    port: Win32RawInputNativePort,
    registration: Win32RawInputRegistration,
): Unit = Arena.ofConfined().use { arena ->
    val device = tagRAWINPUTDEVICE.allocate(arena)
    device.set(
        ValueLayout.JAVA_SHORT,
        Win32RawInput.DEVICE_USAGE_PAGE_OFFSET,
        registration.usagePage.toShort(),
    )
    device.set(
        ValueLayout.JAVA_SHORT,
        Win32RawInput.DEVICE_USAGE_OFFSET,
        registration.usage.toShort(),
    )
    device.set(ValueLayout.JAVA_INT, Win32RawInput.DEVICE_FLAGS_OFFSET, registration.flags)
    device.set(
        ValueLayout.ADDRESS,
        Win32RawInput.DEVICE_HWND_OFFSET,
        java.lang.foreign.MemorySegment.ofAddress(registration.hwnd),
    )
    if (port.registerDevices(device, 1, tagRAWINPUTDEVICE.byteSize.toInt()) == 0) {
        throw Win32RawInputException(port.lastError())
    }
}
