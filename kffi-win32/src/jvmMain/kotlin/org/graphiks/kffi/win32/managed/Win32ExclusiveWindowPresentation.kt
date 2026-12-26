package org.graphiks.kffi.win32.managed

import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

/** Opens managed exclusive presentation leases for live Win32 windows. */
public object Win32ExclusiveWindowPresentationServices {
    private val broker = Win32WindowPresentationBroker(Win32WindowPresentationNativePort.native)

    public fun open(hwnd: Long): Win32WindowPresentationOpenResult =
        broker.open(hwnd, Thread.currentThread())
}

/** Serializes one opening snapshot and one duplicate guard per HWND. */
internal class Win32WindowPresentationBroker(
    private val port: Win32WindowPresentationNativePort,
) {
    private val lock = Any()
    private val active = mutableMapOf<Long, OwnedWin32WindowPresentationLease>()

    fun open(
        hwnd: Long,
        ownerThread: Thread,
    ): Win32WindowPresentationOpenResult {
        if (!port.isSupported) return Win32WindowPresentationOpenResult.UnavailablePlatform
        if (hwnd == 0L) return Win32WindowPresentationOpenResult.WindowGone
        val live = try {
            port.isWindow(hwnd)
        } catch (failure: Throwable) {
            return openFailure(failure)
        }
        if (!live) return Win32WindowPresentationOpenResult.WindowGone
        val owner = try {
            port.isOwnerThread(hwnd)
        } catch (gone: Win32WindowPresentationWindowGoneException) {
            return Win32WindowPresentationOpenResult.WindowGone
        } catch (failure: Throwable) {
            return openFailure(failure)
        }
        if (!owner) return Win32WindowPresentationOpenResult.WrongThread
        return synchronized(lock) {
            if (active.containsKey(hwnd)) {
                return@synchronized Win32WindowPresentationOpenResult.DuplicateWindowLease
            }
            val current = try {
                port.read(hwnd)
            } catch (gone: Win32WindowPresentationWindowGoneException) {
                return@synchronized Win32WindowPresentationOpenResult.WindowGone
            } catch (failure: Throwable) {
                return@synchronized openFailure(failure)
            }
            val lease = OwnedWin32WindowPresentationLease(
                hwnd = hwnd,
                initial = current.toSnapshot(),
                broker = this,
                port = port,
                ownerThread = ownerThread,
            )
            active[hwnd] = lease
            Win32WindowPresentationOpenResult.Opened(lease)
        }
    }

    fun completeClose(lease: OwnedWin32WindowPresentationLease): Unit = synchronized(lock) {
        if (active[lease.hwnd] === lease) active.remove(lease.hwnd)
    }

    private fun openFailure(
        failure: Throwable,
    ): Win32WindowPresentationOpenResult.Failed =
        Win32WindowPresentationOpenResult.Failed(
            failure.toWindowPresentationFailure(Win32WindowPresentationOperation.Snapshot),
        )
}

internal class OwnedWin32WindowPresentationLease(
    override val hwnd: Long,
    override val initial: Win32WindowPresentationSnapshot,
    private val broker: Win32WindowPresentationBroker,
    private val port: Win32WindowPresentationNativePort,
    private val ownerThread: Thread,
) : Win32ExclusiveWindowPresentationLease {
    private val lock = ReentrantLock()
    private var terminated: Win32WindowPresentationCloseResult.Terminated? = null
    private var closing: Boolean = false
    private var attemptedTarget: Win32WindowPresentationTarget? = null
    private var presentationTouched: Boolean = false
    private var presentationCertified: Boolean = false

    override fun present(
        target: Win32WindowPresentationTarget,
    ): Win32WindowPresentationResult = lock.withLock {
        if (terminated != null || closing) return@withLock Win32WindowPresentationResult.Closed
        if (!isOwnerThread()) return@withLock Win32WindowPresentationResult.WrongThread
        attemptedTarget = target
        presentationTouched = true
        presentationCertified = false
        try {
            call(Win32WindowPresentationOperation.PresentStyle) {
                port.setStyle(hwnd, target.style)
            }
            call(Win32WindowPresentationOperation.PresentBounds) {
                port.setBounds(hwnd, target.bounds)
            }
            call(Win32WindowPresentationOperation.PresentExtendedStyle) {
                port.setExtendedStyle(hwnd, target.extendedStyle)
            }
            call(Win32WindowPresentationOperation.PresentTopmost) {
                port.setTopmost(hwnd, target.topmost)
            }
            call(Win32WindowPresentationOperation.PresentVisibility) {
                port.setVisible(hwnd, target.visible)
            }
            val readback = call(Win32WindowPresentationOperation.Readback) { port.read(hwnd) }
            if (!readback.matches(target)) {
                Win32WindowPresentationResult.TargetReadbackMismatch(target, readback)
            } else {
                presentationCertified = true
                Win32WindowPresentationResult.Presented(readback)
            }
        } catch (gone: Win32WindowPresentationWindowGoneException) {
            Win32WindowPresentationResult.WindowGone
        } catch (failure: Win32WindowPresentationOperationException) {
            Win32WindowPresentationResult.Failed(failure.failure)
        }
    }

    override fun readback(): Win32WindowPresentationReadbackResult = lock.withLock {
        if (terminated != null || closing) return@withLock Win32WindowPresentationReadbackResult.Closed
        if (!isOwnerThread()) return@withLock Win32WindowPresentationReadbackResult.WrongThread
        try {
            Win32WindowPresentationReadbackResult.Readback(
                call(Win32WindowPresentationOperation.Readback) { port.read(hwnd) },
            )
        } catch (gone: Win32WindowPresentationWindowGoneException) {
            Win32WindowPresentationReadbackResult.WindowGone
        } catch (failure: Win32WindowPresentationOperationException) {
            Win32WindowPresentationReadbackResult.Failed(failure.failure)
        }
    }

    override fun restore(): Win32WindowPresentationRestoreResult = lock.withLock {
        if (terminated != null) return@withLock Win32WindowPresentationRestoreResult.Closed
        if (!isOwnerThread()) return@withLock Win32WindowPresentationRestoreResult.WrongThread
        if (closing) {
            return@withLock Win32WindowPresentationRestoreResult.PartiallyRestored(
                null,
                listOf(
                    Win32WindowPresentationFailure(
                        Win32WindowPresentationOperation.VerifyRestoration,
                        0,
                        "window restoration is already in progress",
                    ),
                ),
            )
        }
        restoreLocked()
    }

    override fun close(): Win32WindowPresentationCloseResult = lock.withLock {
        terminated?.let { return@withLock it }
        if (!isOwnerThread()) return@withLock Win32WindowPresentationCloseResult.WrongThread
        if (closing) return@withLock Win32WindowPresentationCloseResult.Closing
        closing = true
        val restoration = when (val result = restoreLocked()) {
            is Win32WindowPresentationRestoreResult.Restored ->
                Win32WindowPresentationTerminalRestoration.Restored(result.readback)
            is Win32WindowPresentationRestoreResult.PartiallyRestored ->
                Win32WindowPresentationTerminalRestoration.PartiallyRestored(
                    result.readback,
                    result.failures,
                )
            Win32WindowPresentationRestoreResult.WindowGone ->
                Win32WindowPresentationTerminalRestoration.WindowGone
            Win32WindowPresentationRestoreResult.Closed,
            Win32WindowPresentationRestoreResult.WrongThread,
            -> Win32WindowPresentationTerminalRestoration.PartiallyRestored(
                null,
                listOf(
                    Win32WindowPresentationFailure(
                        Win32WindowPresentationOperation.ReleaseOwner,
                        0,
                        "window restoration could not start during terminal close: $result",
                    ),
                ),
            )
        }
        broker.completeClose(this)
        val result = Win32WindowPresentationCloseResult.Terminated(
            restoration = restoration,
            cleanupFailures = emptyList(),
        )
        terminated = result
        closing = false
        result
    }

    /** Called with [lock] held and the owner thread already checked. */
    private fun restoreLocked(): Win32WindowPresentationRestoreResult {
        val before = try {
            call(Win32WindowPresentationOperation.Readback) { port.read(hwnd) }
        } catch (gone: Win32WindowPresentationWindowGoneException) {
            return Win32WindowPresentationRestoreResult.WindowGone
        } catch (failure: Win32WindowPresentationOperationException) {
            return Win32WindowPresentationRestoreResult.PartiallyRestored(
                null,
                listOf(failure.failure),
            )
        }
        if (before.matchesRestoration(initial)) {
            clearPresentation()
            return Win32WindowPresentationRestoreResult.Restored(before)
        }
        val target = attemptedTarget
        val mayRestore = presentationTouched && (
            !presentationCertified || (target != null && before.matches(target))
            )
        if (!mayRestore) {
            return Win32WindowPresentationRestoreResult.PartiallyRestored(
                before,
                listOf(
                    Win32WindowPresentationFailure(
                        Win32WindowPresentationOperation.Readback,
                        0,
                        "the current HWND state matches neither the presented target nor the " +
                            "opening snapshot; no compensating write was attempted",
                    ),
                ),
            )
        }

        // A partial restoration may match neither endpoint; its retry must remain cleanup-eligible.
        presentationCertified = false
        val failures = mutableListOf<Win32WindowPresentationFailure>()
        fun attempt(
            operation: Win32WindowPresentationOperation,
            block: () -> Unit,
        ) {
            try {
                call(operation, block)
            } catch (failure: Win32WindowPresentationOperationException) {
                failures += failure.failure
            }
        }
        try {
            attempt(Win32WindowPresentationOperation.RestoreStyle) {
                port.setStyle(hwnd, initial.properties.style)
            }
            attempt(Win32WindowPresentationOperation.RestorePlacement) {
                port.writePlacement(hwnd, initial.placement)
            }
            attempt(Win32WindowPresentationOperation.RestoreExtendedStyle) {
                port.setExtendedStyle(hwnd, initial.properties.extendedStyle)
            }
            attempt(Win32WindowPresentationOperation.RestoreTopmost) {
                port.setTopmost(hwnd, initial.topmost)
            }
            attempt(Win32WindowPresentationOperation.RestoreVisibility) {
                port.setVisible(hwnd, initial.properties.visible)
            }
        } catch (gone: Win32WindowPresentationWindowGoneException) {
            return Win32WindowPresentationRestoreResult.WindowGone
        }
        val after = try {
            call(Win32WindowPresentationOperation.Readback) { port.read(hwnd) }
        } catch (gone: Win32WindowPresentationWindowGoneException) {
            return Win32WindowPresentationRestoreResult.WindowGone
        } catch (failure: Win32WindowPresentationOperationException) {
            failures += failure.failure
            null
        }
        if (after != null && after.matchesRestoration(initial) && failures.isEmpty()) {
            clearPresentation()
            return Win32WindowPresentationRestoreResult.Restored(after)
        }
        if (after != null && !after.matchesRestoration(initial) && failures.isEmpty()) {
            failures += Win32WindowPresentationFailure(
                Win32WindowPresentationOperation.VerifyRestoration,
                0,
                "the restored HWND readback does not match the opening snapshot",
            )
        }
        return Win32WindowPresentationRestoreResult.PartiallyRestored(after, failures.toList())
    }

    private fun clearPresentation() {
        attemptedTarget = null
        presentationTouched = false
        presentationCertified = false
    }

    private fun isOwnerThread(): Boolean = Thread.currentThread() === ownerThread

    private fun <T> call(
        operation: Win32WindowPresentationOperation,
        block: () -> T,
    ): T = try {
        block()
    } catch (gone: Win32WindowPresentationWindowGoneException) {
        throw gone
    } catch (failure: Throwable) {
        throw Win32WindowPresentationOperationException(
            failure.toWindowPresentationFailure(operation),
        )
    }
}

private class Win32WindowPresentationOperationException(
    val failure: Win32WindowPresentationFailure,
) : RuntimeException(failure.message)

private fun Win32WindowPresentationReadback.toSnapshot(): Win32WindowPresentationSnapshot =
    Win32WindowPresentationSnapshot(
        properties = properties,
        placement = placement,
        topmost = topmost,
    )

private fun Win32WindowPresentationReadback.matches(
    target: Win32WindowPresentationTarget,
): Boolean = properties.outer == target.bounds &&
    properties.style == target.style &&
    properties.extendedStyle == target.extendedStyle &&
    properties.visible == target.visible &&
    topmost == target.topmost

private fun Win32WindowPresentationReadback.matchesRestoration(
    initial: Win32WindowPresentationSnapshot,
): Boolean = placement.normalPosition == initial.placement.normalPosition &&
    properties.style == initial.properties.style &&
    properties.extendedStyle == initial.properties.extendedStyle &&
    properties.visible == initial.properties.visible &&
    properties.clientWidth == initial.properties.clientWidth &&
    properties.clientHeight == initial.properties.clientHeight &&
    topmost == initial.topmost
