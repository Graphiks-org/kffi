package org.graphiks.kffi.win32.managed

import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

private const val ERROR_INVALID_PARAMETER: Int = 87
private const val ERROR_NOT_SUPPORTED: Int = 50

/** Serializes native mutation per device and retains every unconfirmed restoration. */
internal class Win32DisplayModeBroker(
    private val port: Win32DisplayModeNativePort,
) {
    private val lock = Any()
    private val active = mutableMapOf<String, OwnedWin32DisplayModeLease>()

    fun open(
        display: Win32DisplaySnapshotValue,
        target: Win32DisplayModeValue,
        ownerThread: Thread,
    ): Win32DisplayModeLeaseOpenResult = synchronized(lock) {
        val device = display.deviceName
        if (device.isNullOrBlank() || display.monitor == 0L) {
            return@synchronized beforeApply(
                Win32DisplayModeOperation.ResolveTargetMode,
                ERROR_INVALID_PARAMETER,
                "a live display device name and monitor handle are required",
            )
        }
        if (active.containsKey(device)) {
            return@synchronized beforeApply(
                Win32DisplayModeOperation.ResolveTargetMode,
                0,
                "another display-mode lease is already active for $device",
            )
        }

        val resolution = try {
            resolveNativeDisplayMode(display, target, port)
        } catch (failure: Throwable) {
            return@synchronized Win32DisplayModeLeaseOpenResult.FailedBeforeApply(
                failure.toDisplayModeFailure(Win32DisplayModeOperation.ResolveTargetMode),
            )
        }
        if (resolution.initial.driverExtra != 0) {
            return@synchronized beforeApply(
                Win32DisplayModeOperation.ReadInitialMode,
                ERROR_NOT_SUPPORTED,
                "DEVMODE driver-private data is not supported by this lease",
            )
        }
        if (resolution.target.driverExtra != 0) {
            return@synchronized beforeApply(
                Win32DisplayModeOperation.ResolveTargetMode,
                ERROR_NOT_SUPPORTED,
                "DEVMODE driver-private data is not supported by this lease",
            )
        }

        val probe = try {
            writeNativeDisplayMode(port, device, resolution.target, Win32DisplaySettings.CDS_TEST)
        } catch (failure: Throwable) {
            return@synchronized Win32DisplayModeLeaseOpenResult.FailedBeforeApply(
                failure.toDisplayModeFailure(Win32DisplayModeOperation.ProbeTargetMode),
            )
        }
        if (probe != Win32DisplaySettings.DISP_CHANGE_SUCCESSFUL) {
            return@synchronized beforeApply(
                Win32DisplayModeOperation.ProbeTargetMode,
                probe,
                "CDS_TEST refused display mode ${resolution.target.key} with result $probe",
            )
        }

        val proof = try {
            readNativeDisplayMode(
                port,
                device,
                display.monitor,
                Win32DisplayFlags.ENUM_CURRENT_SETTINGS,
                Win32DisplayModeOperation.ReadInitialMode,
            )
        } catch (failure: Throwable) {
            return@synchronized Win32DisplayModeLeaseOpenResult.FailedBeforeApply(
                failure.toDisplayModeFailure(Win32DisplayModeOperation.ReadInitialMode),
            )
        }
        if (!resolution.initial.currentSnapshotEquals(proof)) {
            return@synchronized beforeApply(
                Win32DisplayModeOperation.ReadInitialMode,
                0,
                "the current display mode changed while the target was being probed",
            )
        }

        val restoration = resolution.initial.withFields(
            resolution.initial.fields or resolution.target.fields,
        )
        val lease = OwnedWin32DisplayModeLease(
            deviceName = device,
            monitor = display.monitor,
            initialMode = resolution.initial,
            targetMode = resolution.target,
            restoration = restoration,
            broker = this,
            port = port,
            ownerThread = ownerThread,
        )
        active[device] = lease
        return@synchronized applyAndFinishLocked(lease)
    }

    fun completeRelease(lease: OwnedWin32DisplayModeLease): Unit = synchronized(lock) {
        if (active[lease.deviceName] === lease) active.remove(lease.deviceName)
    }

    private fun applyAndFinishLocked(
        lease: OwnedWin32DisplayModeLease,
    ): Win32DisplayModeLeaseOpenResult {
        var failure: Win32DisplayModeFailure? = try {
            val result = writeNativeDisplayMode(
                port,
                lease.deviceName,
                lease.targetMode,
                Win32DisplaySettings.CDS_FULLSCREEN,
            )
            if (result == Win32DisplaySettings.DISP_CHANGE_SUCCESSFUL) {
                null
            } else {
                Win32DisplayModeFailure(
                    Win32DisplayModeOperation.ApplyTargetMode,
                    result,
                    "ChangeDisplaySettingsExW refused target ${lease.targetMode.key} with result $result",
                )
            }
        } catch (error: Throwable) {
            error.toDisplayModeFailure(Win32DisplayModeOperation.ApplyTargetMode)
        }

        if (failure == null) {
            val readbackFailures = mutableListOf<Win32DisplayModeFailure>()
            val terminal = try {
                lease.readTerminal(readbackFailures)
            } catch (error: Throwable) {
                readbackFailures += error.toDisplayModeFailure(Win32DisplayModeOperation.Readback)
                Win32DisplayModeTerminal.Unknown
            }
            if (terminal == Win32DisplayModeTerminal.Applied(lease.targetMode.key)) {
                return Win32DisplayModeLeaseOpenResult.Opened(lease)
            }
            failure = Win32DisplayModeFailure(
                Win32DisplayModeOperation.Readback,
                0,
                "target ${lease.targetMode.key} was not certified after apply: " +
                    "$terminal; $readbackFailures",
            )
        }

        val cleanup = lease.release()
        val openFailure = checkNotNull(failure)
        return Win32DisplayModeLeaseOpenResult.FailedAfterApply(
            terminal = cleanup.terminal,
            cleanup = cleanup,
            recovery = lease.takeUnless { cleanup.terminal is Win32DisplayModeTerminal.Restored },
            failure = openFailure,
        )
    }

    private fun beforeApply(
        operation: Win32DisplayModeOperation,
        code: Int,
        message: String,
    ): Win32DisplayModeLeaseOpenResult.FailedBeforeApply =
        Win32DisplayModeLeaseOpenResult.FailedBeforeApply(
            Win32DisplayModeFailure(operation, code, message),
        )
}

internal class OwnedWin32DisplayModeLease(
    override val deviceName: String,
    private val monitor: Long,
    private val initialMode: Win32NativeDisplayMode,
    internal val targetMode: Win32NativeDisplayMode,
    private val restoration: Win32NativeDisplayMode,
    private val broker: Win32DisplayModeBroker,
    private val port: Win32DisplayModeNativePort,
    private val ownerThread: Thread,
) : Win32DisplayModeLease {
    private val lock = ReentrantLock()
    private var restorePending: Boolean = true
    private var released: Win32DisplayModeReleaseResult? = null

    override val initial: Win32DisplayModeValue get() = initialMode.toValue()
    override val target: Win32DisplayModeValue get() = targetMode.toValue()

    override fun readback(): Win32DisplayModeReadback = lock.withLock {
        checkOwnerThread()
        released?.let { return@withLock Win32DisplayModeReadback(it.terminal) }
        Win32DisplayModeReadback(readTerminalLocked(mutableListOf()))
    }

    override fun release(): Win32DisplayModeReleaseResult = lock.withLock {
        checkOwnerThread()
        released?.let { return@withLock it }
        val failures = mutableListOf<Win32DisplayModeFailure>()
        val before = readCurrent(failures)
        val terminal = if (before == null) {
            Win32DisplayModeTerminal.Unknown
        } else if (!targetMode.matches(before) && !restoration.matches(before)) {
            failures += Win32DisplayModeFailure(
                Win32DisplayModeOperation.Readback,
                0,
                "the current mode matches neither target ${targetMode.key} nor restoration " +
                    "${initialMode.key}; no compensating write was attempted",
            )
            Win32DisplayModeTerminal.Unknown
        } else {
            restoreCurrent(failures)
        }
        val result = Win32DisplayModeReleaseResult(terminal, failures.toList())
        if (terminal is Win32DisplayModeTerminal.Restored) {
            released = result
            broker.completeRelease(this)
        }
        result
    }

    /** Active leases certify only Applied; Restored follows a successful release write. */
    internal fun readTerminal(
        failures: MutableList<Win32DisplayModeFailure>,
    ): Win32DisplayModeTerminal = lock.withLock {
        checkOwnerThread()
        readTerminalLocked(failures)
    }

    /** Called with [lock] held. */
    private fun readTerminalLocked(
        failures: MutableList<Win32DisplayModeFailure>,
    ): Win32DisplayModeTerminal {
        val current = readCurrent(failures) ?: return Win32DisplayModeTerminal.Unknown
        if (restorePending) {
            return if (targetMode.matches(current)) {
                Win32DisplayModeTerminal.Applied(targetMode.key)
            } else {
                Win32DisplayModeTerminal.Unknown
            }
        }
        return if (restoration.matches(current)) {
            Win32DisplayModeTerminal.Restored(initialMode.key)
        } else {
            Win32DisplayModeTerminal.Unknown
        }
    }

    /** Called with [lock] held. The temporary apply flag is cleared only by a successful write. */
    private fun restoreCurrent(
        failures: MutableList<Win32DisplayModeFailure>,
    ): Win32DisplayModeTerminal {
        val result = try {
            writeNativeDisplayMode(port, deviceName, restoration, flags = 0)
        } catch (failure: Throwable) {
            failures += failure.toDisplayModeFailure(Win32DisplayModeOperation.RestoreInitialMode)
            null
        }
        if (result != Win32DisplaySettings.DISP_CHANGE_SUCCESSFUL) {
            if (result != null) {
                failures += Win32DisplayModeFailure(
                    Win32DisplayModeOperation.RestoreInitialMode,
                    result,
                    "ChangeDisplaySettingsExW refused restoration ${initialMode.key} with result $result",
                )
            }
            val current = readCurrent(failures)
            return if (current != null && targetMode.matches(current)) {
                Win32DisplayModeTerminal.Applied(targetMode.key)
            } else {
                Win32DisplayModeTerminal.Unknown
            }
        }

        val current = readCurrent(failures) ?: return Win32DisplayModeTerminal.Unknown
        return if (restoration.matches(current)) {
            restorePending = false
            Win32DisplayModeTerminal.Restored(initialMode.key)
        } else if (targetMode.matches(current)) {
            Win32DisplayModeTerminal.Applied(targetMode.key)
        } else {
            Win32DisplayModeTerminal.Unknown
        }
    }

    private fun readCurrent(
        failures: MutableList<Win32DisplayModeFailure>,
    ): Win32NativeDisplayMode? = try {
        readNativeDisplayMode(
            port,
            deviceName,
            monitor,
            Win32DisplayFlags.ENUM_CURRENT_SETTINGS,
            Win32DisplayModeOperation.Readback,
        )
    } catch (failure: Throwable) {
        failures += failure.toDisplayModeFailure(Win32DisplayModeOperation.Readback)
        null
    }

    private fun checkOwnerThread() {
        check(Thread.currentThread() === ownerThread) {
            "Win32 display-mode lease operations are confined to their owner thread"
        }
    }
}
