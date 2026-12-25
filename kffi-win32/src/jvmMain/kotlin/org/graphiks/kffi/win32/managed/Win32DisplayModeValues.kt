package org.graphiks.kffi.win32.managed

/** Native operations which can fail while resolving, applying or restoring one display mode. */
public enum class Win32DisplayModeOperation {
    ReadInitialMode,
    ResolveTargetMode,
    ProbeTargetMode,
    ApplyTargetMode,
    Readback,
    RestoreInitialMode,
}

/** Detached native failure suitable for crossing the managed API boundary. */
public data class Win32DisplayModeFailure(
    val operation: Win32DisplayModeOperation,
    val code: Int,
    val message: String,
)

/** The mode state certified by a native readback. */
public sealed interface Win32DisplayModeTerminal {
    /** The current mode satisfies the target fields selected by the target DEVMODE. */
    public data class Applied(val modeKey: Long) : Win32DisplayModeTerminal

    /** The current mode satisfies every field which the lease had to restore. */
    public data class Restored(val modeKey: Long) : Win32DisplayModeTerminal

    /** The current mode could not be read or matches neither certified state. */
    public data object Unknown : Win32DisplayModeTerminal
}

/** Pointer-free readback of one display-mode lease. */
public data class Win32DisplayModeReadback(val terminal: Win32DisplayModeTerminal) {
    public val modeKey: Long?
        get() = when (val current = terminal) {
            is Win32DisplayModeTerminal.Applied -> current.modeKey
            is Win32DisplayModeTerminal.Restored -> current.modeKey
            Win32DisplayModeTerminal.Unknown -> null
        }

    public val applyRetained: Boolean?
        get() = when (terminal) {
            is Win32DisplayModeTerminal.Applied -> true
            is Win32DisplayModeTerminal.Restored -> false
            Win32DisplayModeTerminal.Unknown -> null
        }
}

/** Terminal state and every failure observed during one restoration attempt. */
public data class Win32DisplayModeReleaseResult(
    val terminal: Win32DisplayModeTerminal,
    val failures: List<Win32DisplayModeFailure>,
)

/**
 * Persistent owner of one applied display mode and its restoration data.
 *
 * Operations are confined to the thread which opened the lease. [release] returns `Restored` only
 * after a successful restoration write and matching readback. For `Applied` or `Unknown`, the
 * caller must retain the lease and retry later; another lease for the same device remains refused.
 * A current mode which matches neither certified state is never overwritten by a compensating write.
 */
public interface Win32DisplayModeLease : AutoCloseable {
    public val deviceName: String
    public val initial: Win32DisplayModeValue
    public val target: Win32DisplayModeValue

    /** Returns `Unknown` when native readback fails or the current mode diverges. */
    public fun readback(): Win32DisplayModeReadback

    /** Attempts restoration and reports every observed failure without discarding retry state. */
    public fun release(): Win32DisplayModeReleaseResult

    /** Delegates to [release]; callers which need the terminal result should call [release] directly. */
    override fun close() {
        release()
    }
}

/** Result of resolving, probing and applying one exact enumerated display mode. */
public sealed interface Win32DisplayModeLeaseOpenResult {
    public data class Opened(val lease: Win32DisplayModeLease) : Win32DisplayModeLeaseOpenResult

    public data class FailedBeforeApply(
        val failure: Win32DisplayModeFailure,
    ) : Win32DisplayModeLeaseOpenResult

    @ConsistentCopyVisibility
    public data class FailedAfterApply internal constructor(
        val terminal: Win32DisplayModeTerminal,
        val cleanup: Win32DisplayModeReleaseResult,
        val recovery: Win32DisplayModeLease?,
        val failure: Win32DisplayModeFailure,
    ) : Win32DisplayModeLeaseOpenResult {
        init {
            require(terminal == cleanup.terminal) {
                "FailedAfterApply terminal must match cleanup terminal"
            }
            require(
                when (terminal) {
                    is Win32DisplayModeTerminal.Restored -> recovery == null
                    is Win32DisplayModeTerminal.Applied,
                    Win32DisplayModeTerminal.Unknown,
                    -> recovery != null
                },
            ) {
                "FailedAfterApply recovery must exist exactly while restoration is unconfirmed"
            }
        }
    }
}
