package org.graphiks.kffi.win32.managed

/** Native operations which can fail while presenting or restoring one owned HWND. */
public enum class Win32WindowPresentationOperation {
    Snapshot,
    PresentStyle,
    PresentExtendedStyle,
    PresentTopmost,
    PresentVisibility,
    PresentBounds,
    Readback,
    RestoreStyle,
    RestoreExtendedStyle,
    RestorePlacement,
    RestoreTopmost,
    RestoreVisibility,
    VerifyRestoration,
    ReleaseOwner,
}

/** Detached native failure suitable for crossing the managed API boundary. */
public data class Win32WindowPresentationFailure(
    public val operation: Win32WindowPresentationOperation,
    public val code: Int,
    public val message: String,
)

/**
 * Complete window policy supplied by the backend for one exclusive presentation.
 * [topmost] must match `WS_EX_TOPMOST` in [extendedStyle].
 */
public data class Win32WindowPresentationTarget(
    public val bounds: Win32WindowRect,
    public val style: Int,
    public val extendedStyle: Int,
    public val visible: Boolean,
    public val topmost: Boolean,
) {
    init {
        require(bounds.width > 0 && bounds.height > 0) {
            "exclusive window presentation bounds must be positive"
        }
        require(((extendedStyle and WS_EX_TOPMOST) != 0) == topmost) {
            "topmost must match WS_EX_TOPMOST in the extended style"
        }
    }
}

/** Detached state captured before the first presentation mutation. */
public data class Win32WindowPresentationSnapshot(
    public val properties: Win32WindowSnapshot,
    public val placement: Win32PlacementValue,
    public val topmost: Boolean,
)

/** Detached state read from the live HWND after a presentation or restoration attempt. */
public data class Win32WindowPresentationReadback(
    public val properties: Win32WindowSnapshot,
    public val placement: Win32PlacementValue,
    public val topmost: Boolean,
)

/** Result of opening a presentation lease without mutating the HWND. */
public sealed interface Win32WindowPresentationOpenResult {
    public data class Opened(
        public val lease: Win32ExclusiveWindowPresentationLease,
    ) : Win32WindowPresentationOpenResult

    public data object UnavailablePlatform : Win32WindowPresentationOpenResult
    public data object WrongThread : Win32WindowPresentationOpenResult
    public data object DuplicateWindowLease : Win32WindowPresentationOpenResult
    public data object WindowGone : Win32WindowPresentationOpenResult
    public data class Failed(
        public val failure: Win32WindowPresentationFailure,
    ) : Win32WindowPresentationOpenResult
}

/** Result of applying and certifying one complete presentation target. */
public sealed interface Win32WindowPresentationResult {
    public data class Presented(
        public val readback: Win32WindowPresentationReadback,
    ) : Win32WindowPresentationResult

    public data object WindowGone : Win32WindowPresentationResult
    public data object Closed : Win32WindowPresentationResult
    public data object WrongThread : Win32WindowPresentationResult
    public data class TargetReadbackMismatch(
        public val expected: Win32WindowPresentationTarget,
        public val actual: Win32WindowPresentationReadback,
    ) : Win32WindowPresentationResult
    public data class Failed(
        public val failure: Win32WindowPresentationFailure,
    ) : Win32WindowPresentationResult
}

/** Result of observing the current detached HWND state. */
public sealed interface Win32WindowPresentationReadbackResult {
    public data class Readback(
        public val value: Win32WindowPresentationReadback,
    ) : Win32WindowPresentationReadbackResult

    public data object WindowGone : Win32WindowPresentationReadbackResult
    public data object Closed : Win32WindowPresentationReadbackResult
    public data object WrongThread : Win32WindowPresentationReadbackResult
    public data class Failed(
        public val failure: Win32WindowPresentationFailure,
    ) : Win32WindowPresentationReadbackResult
}

/** Result of one retryable restoration attempt. */
public sealed interface Win32WindowPresentationRestoreResult {
    public data class Restored(
        public val readback: Win32WindowPresentationReadback,
    ) : Win32WindowPresentationRestoreResult

    public data class PartiallyRestored(
        public val readback: Win32WindowPresentationReadback?,
        public val failures: List<Win32WindowPresentationFailure>,
    ) : Win32WindowPresentationRestoreResult

    public data object WindowGone : Win32WindowPresentationRestoreResult
    public data object Closed : Win32WindowPresentationRestoreResult
    public data object WrongThread : Win32WindowPresentationRestoreResult
}

/** Restoration state cached by terminal close. */
public sealed interface Win32WindowPresentationTerminalRestoration {
    public data object NotRequired : Win32WindowPresentationTerminalRestoration
    public data class Restored(
        public val readback: Win32WindowPresentationReadback,
    ) : Win32WindowPresentationTerminalRestoration
    public data class PartiallyRestored(
        public val readback: Win32WindowPresentationReadback?,
        public val failures: List<Win32WindowPresentationFailure>,
    ) : Win32WindowPresentationTerminalRestoration
    public data object WindowGone : Win32WindowPresentationTerminalRestoration
}

/** Result of terminally closing a presentation lease and releasing its duplicate guard. */
public sealed interface Win32WindowPresentationCloseResult {
    public data class Terminated(
        public val restoration: Win32WindowPresentationTerminalRestoration,
        public val cleanupFailures: List<Win32WindowPresentationFailure>,
    ) : Win32WindowPresentationCloseResult

    public data object Closing : Win32WindowPresentationCloseResult
    public data object WrongThread : Win32WindowPresentationCloseResult
}

/**
 * Owned transaction for one exclusive HWND presentation.
 *
 * Every operation except a cached terminal [close] is confined to the HWND owner thread. [restore]
 * is retryable and keeps the duplicate guard. Restoration certifies normal placement, style,
 * extended style, visibility, client size and topmost; `showCmd` is not compared because Windows
 * does not preserve it as current visibility. [close] performs final restoration, releases the
 * guard and caches its detached result; later calls return the same result without native I/O.
 * The HWND owner must call [close] before `DestroyWindow`. Close also releases the guard when an
 * externally destroyed HWND reports `WindowGone`.
 */
public interface Win32ExclusiveWindowPresentationLease {
    public val hwnd: Long
    public val initial: Win32WindowPresentationSnapshot

    public fun present(
        target: Win32WindowPresentationTarget,
    ): Win32WindowPresentationResult

    public fun readback(): Win32WindowPresentationReadbackResult

    public fun restore(): Win32WindowPresentationRestoreResult

    public fun close(): Win32WindowPresentationCloseResult
}

private const val WS_EX_TOPMOST: Int = 0x00000008
