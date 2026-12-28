@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc.managed

import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

/** Stable identifier of a keyboard input source (for example `com.apple.keylayout.US`). */
@JvmInline
value class KeyboardInputSourceId(val value: String) {
    init {
        require(value.isNotBlank()) { "Keyboard input source id must not be blank" }
    }
}

/** Detached, pointer-free description of one keyboard input source. */
data class KeyboardInputSourceInfo(
    val id: KeyboardInputSourceId,
    val hasUnicodeLayoutData: Boolean,
)

/** Physical key action, mapped onto the Carbon `kUCKeyAction*` constants. */
enum class KeyboardKeyAction { Down, Up, AutoKey, Display }

/**
 * Carbon modifier-key state in the exact format `UCKeyTranslate` expects for `modifierKeyState`:
 * `((EventRecord.modifiers) >> 8) & 0xFF` (CarbonCore/UnicodeUtilities.h). In that low-byte format
 * command=0x01, shift=0x02, alphaLock=0x04, option=0x08 and control=0x10. The adapter passes these
 * bits through unchanged; callers map their own modifier representation onto them.
 */
@JvmInline
value class KeyboardModifierState(val carbonBits: UInt)

/**
 * Opaque caller-held dead-key state for one layout/input context.
 *
 * The raw value is produced by translation and fed back on the next request; kffi stores no
 * global dead-key state. [KeyboardDeadKeyState.Initial] is the zero state every sequence starts from.
 */
@JvmInline
value class KeyboardDeadKeyState internal constructor(
    internal val rawValue: UInt,
) {
    val isActive: Boolean get() = rawValue != 0u

    companion object {
        val Initial = KeyboardDeadKeyState(0u)
    }
}

/** One logical-key translation request against a single [UnicodeKeyboardLayout]. */
data class KeyboardTranslationRequest(
    val virtualKeyCode: UShort,
    val action: KeyboardKeyAction,
    val modifierState: KeyboardModifierState,
    val keyboardType: UInt,
    val deadKeyState: KeyboardDeadKeyState = KeyboardDeadKeyState.Initial,
    val allowDeadKeys: Boolean = true,
)

/** Raw `OSStatus` produced by `UCKeyTranslate`. */
@JvmInline
value class KeyboardStatus(val rawValue: Int) {
    val isSuccess: Boolean get() = rawValue == 0

    companion object {
        val Success = KeyboardStatus(0)
        val ParamError = KeyboardStatus(-50)
        val OutputBufferTooSmall = KeyboardStatus(-25340)
    }
}

/**
 * Result of one translation.
 *
 * On success [utf16Units] holds exactly [reportedUtf16Length] copied units and [text] is derived
 * from them. On any error [utf16Units] is empty, [reportedUtf16Length] is 0, [text] is null and
 * [deadKeyState] is the *input* state (a failed translation never advances dead-key state).
 */
data class KeyboardTranslationResult(
    val status: KeyboardStatus,
    val utf16Units: List<UShort>,
    val reportedUtf16Length: Long,
    val deadKeyState: KeyboardDeadKeyState,
) {
    val text: String?
        get() {
            if (!status.isSuccess) return null
            val chars = CharArray(utf16Units.size) { index -> utf16Units[index].toInt().toChar() }
            return String(chars)
        }
}

/** Outcome of an explicit input-source selection request. */
sealed interface KeyboardSelectionResult {
    data object Selected : KeyboardSelectionResult
    data object NotFound : KeyboardSelectionResult
    data class Rejected(val status: KeyboardStatus) : KeyboardSelectionResult
}

/**
 * Pointer-free keyboard input-source and Unicode-layout facade.
 *
 * Every operation must run on the native main thread (`NSThread.isMainThread`); Text Input Sources
 * are not thread-safe. Opening a layout never selects it. [selectKeyboardLayout] changes
 * process-global user keyboard state and its real test is separately gated.
 */
object KeyboardInputSources {
    fun currentInputSource(): KeyboardInputSourceInfo? = currentInputSource(CocoaKeyboardLayoutNative)

    fun currentKeyboardLayout(): UnicodeKeyboardLayout? = currentKeyboardLayout(CocoaKeyboardLayoutNative)

    fun keyboardLayouts(includeAllInstalled: Boolean = false): List<KeyboardInputSourceInfo> =
        keyboardLayouts(includeAllInstalled, CocoaKeyboardLayoutNative)

    fun openKeyboardLayout(
        id: KeyboardInputSourceId,
        includeAllInstalled: Boolean = false,
    ): UnicodeKeyboardLayout? = openKeyboardLayout(id, includeAllInstalled, CocoaKeyboardLayoutNative)

    fun selectKeyboardLayout(
        id: KeyboardInputSourceId,
        includeAllInstalled: Boolean = false,
    ): KeyboardSelectionResult = selectKeyboardLayout(id, includeAllInstalled, CocoaKeyboardLayoutNative)

    // ── Internal fakeable overloads ────────────────────────────────────────

    internal fun currentInputSource(native: KeyboardLayoutNative): KeyboardInputSourceInfo? {
        requireMainThread(native)
        val source = native.copyCurrentInputSource(layoutOnly = false)
        if (source == 0L) return null
        return try {
            readInputSourceInfo(native, source)
        } finally {
            native.release(source)
        }
    }

    internal fun currentKeyboardLayout(native: KeyboardLayoutNative): UnicodeKeyboardLayout? {
        requireMainThread(native)
        val source = native.copyCurrentInputSource(layoutOnly = true)
        if (source == 0L) return null
        // The +1 copy transfers its ownership to the new layout owner.
        return openOwnedSource(native, source)
    }

    internal fun keyboardLayouts(
        includeAllInstalled: Boolean = false,
        native: KeyboardLayoutNative,
    ): List<KeyboardInputSourceInfo> {
        requireMainThread(native)
        val array = native.inputSourceList(id = null, includeAllInstalled = includeAllInstalled)
        if (array == 0L) return emptyList()
        return try {
            val count = native.arrayCount(array)
            val result = mutableListOf<KeyboardInputSourceInfo>()
            for (index in 0L until count) {
                val element = native.arrayValueAtIndex(array, index)
                if (element == 0L) continue
                // Detached info is read while the source/array is still alive.
                readInputSourceInfo(native, element)?.let(result::add)
            }
            result
        } finally {
            native.release(array)
        }
    }

    internal fun openKeyboardLayout(
        id: KeyboardInputSourceId,
        includeAllInstalled: Boolean = false,
        native: KeyboardLayoutNative,
    ): UnicodeKeyboardLayout? {
        requireMainThread(native)
        val array = native.inputSourceList(id = id, includeAllInstalled = includeAllInstalled)
        if (array == 0L) return null
        try {
            val count = native.arrayCount(array)
            for (index in 0L until count) {
                val element = native.arrayValueAtIndex(array, index)
                if (element == 0L) continue
                // Defensive identity check; the native filter should already have matched.
                val elementId = native.inputSourceId(element) ?: continue
                if (elementId != id.value) continue
                // Retain the borrowed element before the array is released.
                val retained = native.retain(element)
                return openOwnedSource(native, retained)
            }
            return null
        } finally {
            native.release(array)
        }
    }

    internal fun selectKeyboardLayout(
        id: KeyboardInputSourceId,
        includeAllInstalled: Boolean = false,
        native: KeyboardLayoutNative,
    ): KeyboardSelectionResult {
        requireMainThread(native)
        val array = native.inputSourceList(id = id, includeAllInstalled = includeAllInstalled)
        if (array == 0L) return KeyboardSelectionResult.NotFound
        try {
            val count = native.arrayCount(array)
            for (index in 0L until count) {
                val element = native.arrayValueAtIndex(array, index)
                if (element == 0L) continue
                val elementId = native.inputSourceId(element) ?: continue
                if (elementId != id.value) continue
                val status = native.selectInputSource(element)
                return if (status == 0) {
                    KeyboardSelectionResult.Selected
                } else {
                    KeyboardSelectionResult.Rejected(KeyboardStatus(status))
                }
            }
            return KeyboardSelectionResult.NotFound
        } finally {
            native.release(array)
        }
    }
}

/** Text Input Sources are not thread-safe: every public operation requires the main thread. */
private fun requireMainThread(native: KeyboardLayoutNative) {
    check(native.isMainThread()) {
        "Keyboard layout operations must run on the native main thread (NSThread.isMainThread)"
    }
}

/** Reads a detached, pointer-free info snapshot while [source] is known to be alive. */
private fun readInputSourceInfo(native: KeyboardLayoutNative, source: Long): KeyboardInputSourceInfo? {
    val id = native.inputSourceId(source) ?: return null
    val hasUnicodeLayoutData = native.unicodeLayoutData(source) != 0L
    return KeyboardInputSourceInfo(KeyboardInputSourceId(id), hasUnicodeLayoutData)
}

/**
 * Builds a [UnicodeKeyboardLayout] from a +1 [source], taking ownership of it.
 *
 * The layout data is borrowed from the source, so it is retained before the source (or its array)
 * can disappear; the byte pointer is borrowed from that retained data. The packed `UCKeyboardLayout`
 * struct is deliberately not reproduced — the defensive minimum is nonempty data (`dataLength > 0`)
 * plus a nonnull layout pointer. On every failure path each acquired reference release is attempted
 * (data before source); a primary exception stays primary and cleanup failures are suppressed onto
 * it rather than replacing it.
 */
private fun openOwnedSource(native: KeyboardLayoutNative, source: Long): UnicodeKeyboardLayout? {
    var ownedSource = source
    var ownedData = 0L
    var layout: UnicodeKeyboardLayout? = null
    var primary: Throwable? = null
    try {
        val data = native.unicodeLayoutData(ownedSource) // borrowed
        if (data != 0L) {
            ownedData = native.retain(data)
            val length = native.dataLength(ownedData)
            val pointer = native.dataBytePointer(ownedData) // borrowed from the retained data
            if (length > 0L && pointer != 0L) {
                val info = readInputSourceInfo(native, ownedSource)
                if (info != null) {
                    layout = UnicodeKeyboardLayout(native, ownedSource, ownedData, pointer, info)
                    ownedSource = 0L // ownership transferred to the layout
                    ownedData = 0L
                }
            }
        }
    } catch (t: Throwable) {
        primary = t
    }
    val cleanupFailure = releaseAcquired(native, ownedData, ownedSource)
    when {
        primary != null -> {
            if (cleanupFailure != null) primary.addSuppressed(cleanupFailure)
            throw primary
        }
        cleanupFailure != null -> throw cleanupFailure
        else -> return layout
    }
}

/**
 * Attempts every acquired release (data before source) so one failure never skips the rest.
 * Returns the first failure with any later failures recorded as suppressed.
 */
private fun releaseAcquired(native: KeyboardLayoutNative, dataRef: Long, sourceRef: Long): Throwable? {
    var failure: Throwable? = null
    for (ref in listOf(dataRef, sourceRef)) {
        if (ref == 0L) continue
        try {
            native.release(ref)
        } catch (t: Throwable) {
            if (failure == null) failure = t else failure.addSuppressed(t)
        }
    }
    return failure
}

/**
 * An open Unicode keyboard layout. Owns one retained input source and one retained layout-data
 * buffer; the `UCKeyboardLayout` pointer is borrowed from that buffer and never escapes.
 *
 * [translate] and [close] are serialized and both require the main thread; using a closed layout
 * fails. [close] releases the data then the source, is idempotent, and is retryable: an off-main
 * call is refused and releases nothing, and a failed release can be retried without double-releasing
 * the other reference. Once cleanup starts, [translate] stays blocked.
 */
class UnicodeKeyboardLayout internal constructor(
    private val native: KeyboardLayoutNative,
    private val sourceRef: Long,
    private val dataRef: Long,
    private val layoutPointer: Long,
    val inputSource: KeyboardInputSourceInfo,
) : AutoCloseable {
    private val lock = ReentrantLock()
    private var closed = false
    private var dataReleased = false
    private var sourceReleased = false

    fun translate(request: KeyboardTranslationRequest): KeyboardTranslationResult {
        requireMainThread(native)
        lock.withLock {
            check(!closed) { "UnicodeKeyboardLayout is closed" }
            return native.translate(layoutPointer, request)
        }
    }

    override fun close() {
        requireMainThread(native)
        lock.withLock {
            if (dataReleased && sourceReleased) return // fully closed: idempotent
            closed = true // once cleanup starts, translate stays blocked
            var failure: Throwable? = null
            if (!dataReleased) {
                try {
                    native.release(dataRef) // data first…
                    dataReleased = true
                } catch (t: Throwable) {
                    failure = t
                }
            }
            if (!sourceReleased) {
                try {
                    native.release(sourceRef) // …then source
                    sourceReleased = true
                } catch (t: Throwable) {
                    if (failure == null) failure = t else failure.addSuppressed(t)
                }
            }
            if (failure != null) throw failure
        }
    }
}

/**
 * Internal native seam for keyboard input sources and Unicode layout translation.
 *
 * Deliberately high-level and pointer-free at the public edge: references cross this seam as raw
 * `Long` addresses that are only meaningful to the matching native adapter. Ownership follows the
 * CoreFoundation Create/Copy rule — see the plan's ownership rules.
 */
internal interface KeyboardLayoutNative {
    fun isMainThread(): Boolean

    /** Returns a +1 input source (or 0). [layoutOnly] selects the keyboard-layout variant. */
    fun copyCurrentInputSource(layoutOnly: Boolean): Long

    /** Returns a +1 CFArray of keyboard-layout sources (or 0), filtered by type and optional id. */
    fun inputSourceList(id: KeyboardInputSourceId?, includeAllInstalled: Boolean): Long

    /** Detached copy of the source's id, or null. Borrowed property; caller keeps source alive. */
    fun inputSourceId(source: Long): String?

    /** Borrowed CFDataRef of Unicode layout data, or 0. Caller keeps source alive. */
    fun unicodeLayoutData(source: Long): Long

    /** Returns the raw OSStatus of selecting the (borrowed) source. */
    fun selectInputSource(source: Long): Int

    fun retain(ref: Long): Long

    fun release(ref: Long)

    fun arrayCount(array: Long): Long

    /** Borrowed element; valid only while the array is alive. */
    fun arrayValueAtIndex(array: Long, index: Long): Long

    fun dataLength(data: Long): Long

    /** Borrowed byte pointer; valid only while the data is retained. */
    fun dataBytePointer(data: Long): Long

    fun translate(layoutPointer: Long, request: KeyboardTranslationRequest): KeyboardTranslationResult
}
