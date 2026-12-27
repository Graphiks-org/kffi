@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc.managed

import java.lang.foreign.Arena
import java.lang.foreign.FunctionDescriptor
import java.lang.foreign.Linker
import java.lang.foreign.MemorySegment
import java.lang.foreign.SymbolLookup
import java.lang.foreign.ValueLayout
import java.lang.invoke.MethodHandle
import org.graphiks.kffi.objc.CFArrayGetCount
import org.graphiks.kffi.objc.CFArrayGetValueAtIndex
import org.graphiks.kffi.objc.CFDataGetBytePtr
import org.graphiks.kffi.objc.CFDataGetLength
import org.graphiks.kffi.objc.CFDictionaryCreate
import org.graphiks.kffi.objc.CFRelease
import org.graphiks.kffi.objc.CFRetain
import org.graphiks.kffi.objc.CFStringCreateWithCString
import org.graphiks.kffi.objc.CFStringGetCString
import org.graphiks.kffi.objc.CFStringGetLength
import org.graphiks.kffi.objc.CFStringGetMaximumSizeForEncoding
import org.graphiks.kffi.objc.NSThread
import org.graphiks.kffi.objc.kCFTypeDictionaryKeyCallBacks
import org.graphiks.kffi.objc.kCFTypeDictionaryValueCallBacks

// ── Translation mapping and result rules ───────────────────────────────────

/** Raw outputs read back from one UCKeyTranslate call, before the public result rules are applied. */
internal data class RawTranslationOutput(
    val status: Int,
    val reportedLength: Long,
    val deadKeyStateIn: UInt,
    val deadKeyStateOut: UInt,
    val bufferUnits: List<UShort>,
)

/** Maps a public key action onto the Carbon `kUCKeyAction*` constant. */
internal fun mapKeyAction(action: KeyboardKeyAction): Int = when (action) {
    KeyboardKeyAction.Down -> K_UC_KEY_ACTION_DOWN
    KeyboardKeyAction.Up -> K_UC_KEY_ACTION_UP
    KeyboardKeyAction.AutoKey -> K_UC_KEY_ACTION_AUTO_KEY
    KeyboardKeyAction.Display -> K_UC_KEY_ACTION_DISPLAY
}

/** Maps [allowDeadKeys] onto the `kUCKeyTranslateNoDeadKeysMask` option bit. */
internal fun mapOptions(allowDeadKeys: Boolean): Int =
    if (allowDeadKeys) K_UC_KEY_TRANSLATE_DEFAULT_OPTIONS else K_UC_KEY_TRANSLATE_NO_DEAD_KEYS_MASK

/**
 * Applies the public result rules to one raw translation.
 *
 * On success exactly [RawTranslationOutput.reportedLength] units are copied and the resulting dead
 * state is returned. On any error the raw status is returned with empty units, a zero reported
 * length, null text and the *input* dead state — partial output is never exposed and the dead-key
 * state never advances. A noErr status carrying an out-of-range length is a native contract
 * violation and fails fast rather than returning a misleading success.
 */
internal fun buildTranslationResult(raw: RawTranslationOutput): KeyboardTranslationResult {
    if (raw.status != K_NO_ERR) {
        return KeyboardTranslationResult(
            status = KeyboardStatus(raw.status),
            utf16Units = emptyList(),
            reportedUtf16Length = 0L,
            deadKeyState = KeyboardDeadKeyState(raw.deadKeyStateIn),
        )
    }
    val length = raw.reportedLength
    if (length < 0L || length > MAX_UTF16_UNITS.toLong() || length > raw.bufferUnits.size.toLong()) {
        throw IllegalStateException(
            "UCKeyTranslate returned noErr with invalid actualStringLength=$length " +
                "(valid range 0..$MAX_UTF16_UNITS, buffer holds ${raw.bufferUnits.size} units)",
        )
    }
    return KeyboardTranslationResult(
        status = KeyboardStatus.Success,
        utf16Units = raw.bufferUnits.subList(0, length.toInt()).toList(),
        reportedUtf16Length = length,
        deadKeyState = KeyboardDeadKeyState(raw.deadKeyStateOut),
    )
}

// Stable C ABI constants from CarbonCore/UnicodeUtilities.h. Generated anonymous enum names embed
// the Xcode/SDK path and must not be referenced by handwritten code.
private const val K_NO_ERR = 0
private const val K_UC_KEY_ACTION_DOWN = 0
private const val K_UC_KEY_ACTION_UP = 1
private const val K_UC_KEY_ACTION_AUTO_KEY = 2
private const val K_UC_KEY_ACTION_DISPLAY = 3
private const val K_UC_KEY_TRANSLATE_DEFAULT_OPTIONS = 0
private const val K_UC_KEY_TRANSLATE_NO_DEAD_KEYS_MASK = 1
private const val MAX_UTF16_UNITS = 255

/**
 * Private TIS/UC FFM adapter behind the [KeyboardLayoutNative] seam.
 *
 * Only the missing Text Input Source functions and exported `CFStringRef` globals get private
 * descriptors/lookups here; retain/release, arrays, dictionaries, strings and data reuse the
 * existing generated CoreFoundation helpers. The generator inputs, generated sources and the
 * global `LOOKUP` are deliberately left untouched, and no raw TIS/UC function is public.
 *
 * Framework lookups are lazy so that loading this class never eagerly loads a framework; a missing
 * framework or symbol fails with a descriptive [UnsatisfiedLinkError] naming both.
 */
internal object CocoaKeyboardLayoutNative : KeyboardLayoutNative {
    private val linker = Linker.nativeLinker()
    private val lookupArena = Arena.global()

    private val carbonCore: SymbolLookup by lazy { libraryLookup(CARBON_CORE_PATH) }
    private val hiToolbox: SymbolLookup by lazy { libraryLookup(HITOOLBOX_PATH) }

    private fun libraryLookup(path: String): SymbolLookup = try {
        SymbolLookup.libraryLookup(path, lookupArena)
    } catch (failure: Throwable) {
        throw UnsatisfiedLinkError("kffi keyboard layout: cannot load framework at $path (${failure.message})")
    }

    private fun symbol(lookup: SymbolLookup, framework: String, name: String): MemorySegment =
        lookup.find(name).orElseThrow {
            UnsatisfiedLinkError("kffi keyboard layout: symbol '$name' not found in $framework")
        }

    private fun downcall(
        lookup: SymbolLookup,
        framework: String,
        name: String,
        descriptor: FunctionDescriptor,
    ): MethodHandle = linker.downcallHandle(symbol(lookup, framework, name), descriptor)

    /**
     * Dereferences an exported `const CFStringRef` global: the symbol address points at a
     * pointer-sized cell holding the CFStringRef, exactly like the generated `GCInput*` globals.
     */
    private fun cfStringGlobal(lookup: SymbolLookup, framework: String, name: String): MemorySegment =
        symbol(lookup, framework, name)
            .reinterpret(ValueLayout.ADDRESS.byteSize())
            .get(ValueLayout.ADDRESS, 0L)

    private val kTISPropertyInputSourceType: MemorySegment by lazy {
        cfStringGlobal(hiToolbox, HITOOLBOX, "kTISPropertyInputSourceType")
    }
    private val kTISPropertyInputSourceID: MemorySegment by lazy {
        cfStringGlobal(hiToolbox, HITOOLBOX, "kTISPropertyInputSourceID")
    }
    private val kTISPropertyUnicodeKeyLayoutData: MemorySegment by lazy {
        cfStringGlobal(hiToolbox, HITOOLBOX, "kTISPropertyUnicodeKeyLayoutData")
    }
    private val kTISTypeKeyboardLayout: MemorySegment by lazy {
        cfStringGlobal(hiToolbox, HITOOLBOX, "kTISTypeKeyboardLayout")
    }

    private val tisCopyCurrentKeyboardInputSource: MethodHandle by lazy {
        downcall(hiToolbox, HITOOLBOX, "TISCopyCurrentKeyboardInputSource", FunctionDescriptor.of(ValueLayout.ADDRESS))
    }
    private val tisCopyCurrentKeyboardLayoutInputSource: MethodHandle by lazy {
        downcall(hiToolbox, HITOOLBOX, "TISCopyCurrentKeyboardLayoutInputSource", FunctionDescriptor.of(ValueLayout.ADDRESS))
    }
    private val tisCreateInputSourceList: MethodHandle by lazy {
        downcall(
            hiToolbox, HITOOLBOX, "TISCreateInputSourceList",
            FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_BYTE),
        )
    }
    private val tisGetInputSourceProperty: MethodHandle by lazy {
        downcall(
            hiToolbox, HITOOLBOX, "TISGetInputSourceProperty",
            FunctionDescriptor.of(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS),
        )
    }
    private val tisSelectInputSource: MethodHandle by lazy {
        downcall(hiToolbox, HITOOLBOX, "TISSelectInputSource", FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS))
    }

    // UCKeyTranslate(const UCKeyboardLayout *, UInt16, UInt16, UInt32, UInt32, OptionBits,
    //                UInt32 *deadKeyState, UniCharCount max, UniCharCount *actual, UniChar [])
    // UniCharCount is unsigned long (JAVA_LONG); the layout pointer is treated as opaque.
    private val ucKeyTranslate: MethodHandle by lazy {
        downcall(
            carbonCore, CARBON_CORE, "UCKeyTranslate",
            FunctionDescriptor.of(
                ValueLayout.JAVA_INT,
                ValueLayout.ADDRESS,
                ValueLayout.JAVA_SHORT,
                ValueLayout.JAVA_SHORT,
                ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT,
                ValueLayout.JAVA_INT,
                ValueLayout.ADDRESS,
                ValueLayout.JAVA_LONG,
                ValueLayout.ADDRESS,
                ValueLayout.ADDRESS,
            ),
        )
    }

    override fun isMainThread(): Boolean = NSThread.isMainThread()

    override fun copyCurrentInputSource(layoutOnly: Boolean): Long {
        val handle = if (layoutOnly) tisCopyCurrentKeyboardLayoutInputSource else tisCopyCurrentKeyboardInputSource
        return (handle.invokeExact() as MemorySegment).address()
    }

    override fun inputSourceList(id: KeyboardInputSourceId?, includeAllInstalled: Boolean): Long {
        // Filter dictionary: always kTISPropertyInputSourceType = kTISTypeKeyboardLayout, plus
        // kTISPropertyInputSourceID = id when present. Both keys are allowed in the filter.
        var filter = MemorySegment.NULL
        var idString = MemorySegment.NULL
        try {
            Arena.ofConfined().use { arena ->
                val count = if (id == null) 1L else 2L
                val keys = arena.allocate(ValueLayout.ADDRESS, count)
                val values = arena.allocate(ValueLayout.ADDRESS, count)
                keys.setAtIndex(ValueLayout.ADDRESS, 0L, kTISPropertyInputSourceType)
                values.setAtIndex(ValueLayout.ADDRESS, 0L, kTISTypeKeyboardLayout)
                if (id != null) {
                    idString = CFStringCreateWithCString(
                        MemorySegment.NULL,
                        arena.allocateFrom(id.value),
                        KCF_STRING_ENCODING_UTF8,
                    )
                    check(idString != MemorySegment.NULL) { "Could not create CFString for input source id ${id.value}" }
                    keys.setAtIndex(ValueLayout.ADDRESS, 1L, kTISPropertyInputSourceID)
                    values.setAtIndex(ValueLayout.ADDRESS, 1L, idString)
                }
                filter = CFDictionaryCreate(
                    MemorySegment.NULL,
                    keys,
                    values,
                    count,
                    kCFTypeDictionaryKeyCallBacks,
                    kCFTypeDictionaryValueCallBacks,
                )
            }
            check(filter != MemorySegment.NULL) { "CFDictionaryCreate returned null for the input source filter" }
            val includeAll = if (includeAllInstalled) 1.toByte() else 0.toByte()
            val result = tisCreateInputSourceList.invokeExact(filter, includeAll) as MemorySegment
            return result.address()
        } finally {
            if (filter != MemorySegment.NULL) CFRelease(filter)
            if (idString != MemorySegment.NULL) CFRelease(idString)
        }
    }

    override fun inputSourceId(source: Long): String? {
        val idRef = tisGetInputSourceProperty.invokeExact(
            MemorySegment.ofAddress(source),
            kTISPropertyInputSourceID,
        ) as MemorySegment
        if (idRef == MemorySegment.NULL) return null
        return readCFString(idRef)
    }

    override fun unicodeLayoutData(source: Long): Long {
        val dataRef = tisGetInputSourceProperty.invokeExact(
            MemorySegment.ofAddress(source),
            kTISPropertyUnicodeKeyLayoutData,
        ) as MemorySegment
        return dataRef.address()
    }

    override fun selectInputSource(source: Long): Int =
        tisSelectInputSource.invokeExact(MemorySegment.ofAddress(source)) as Int

    override fun retain(ref: Long): Long = CFRetain(MemorySegment.ofAddress(ref)).address()

    override fun release(ref: Long) {
        CFRelease(MemorySegment.ofAddress(ref))
    }

    override fun arrayCount(array: Long): Long = CFArrayGetCount(MemorySegment.ofAddress(array))

    override fun arrayValueAtIndex(array: Long, index: Long): Long =
        CFArrayGetValueAtIndex(MemorySegment.ofAddress(array), index).address()

    override fun dataLength(data: Long): Long = CFDataGetLength(MemorySegment.ofAddress(data))

    override fun dataBytePointer(data: Long): Long = CFDataGetBytePtr(MemorySegment.ofAddress(data)).address()

    override fun translate(layoutPointer: Long, request: KeyboardTranslationRequest): KeyboardTranslationResult {
        val keyAction = mapKeyAction(request.action)
        val options = mapOptions(request.allowDeadKeys)
        return Arena.ofConfined().use { arena ->
            val deadKeyState = arena.allocate(ValueLayout.JAVA_INT)
            deadKeyState.set(ValueLayout.JAVA_INT, 0L, request.deadKeyState.rawValue.toInt())
            val actualLength = arena.allocate(ValueLayout.JAVA_LONG)
            actualLength.set(ValueLayout.JAVA_LONG, 0L, 0L)
            val buffer = arena.allocate(ValueLayout.JAVA_SHORT, MAX_UTF16_UNITS.toLong())
            val status = ucKeyTranslate.invokeExact(
                MemorySegment.ofAddress(layoutPointer),
                request.virtualKeyCode.toShort(),
                keyAction.toShort(),
                request.modifierState.carbonBits.toInt(),
                request.keyboardType.toInt(),
                options,
                deadKeyState,
                MAX_UTF16_UNITS.toLong(),
                actualLength,
                buffer,
            ) as Int
            val reportedLength = actualLength.get(ValueLayout.JAVA_LONG, 0L)
            val deadOut = deadKeyState.get(ValueLayout.JAVA_INT, 0L).toUInt()
            val units = ArrayList<UShort>(MAX_UTF16_UNITS)
            var index = 0
            while (index < MAX_UTF16_UNITS) {
                units.add(buffer.get(ValueLayout.JAVA_SHORT, index * ValueLayout.JAVA_SHORT.byteSize()).toUShort())
                index++
            }
            buildTranslationResult(
                RawTranslationOutput(
                    status = status,
                    reportedLength = reportedLength,
                    deadKeyStateIn = request.deadKeyState.rawValue,
                    deadKeyStateOut = deadOut,
                    bufferUnits = units,
                ),
            )
        }
    }

    /** Detached copy of a CFString, sized from the string itself inside a confined arena. */
    private fun readCFString(ref: MemorySegment): String? = Arena.ofConfined().use { arena ->
        val length = CFStringGetLength(ref)
        val maxBytes = CFStringGetMaximumSizeForEncoding(length, KCF_STRING_ENCODING_UTF8)
        if (maxBytes < 0L) return@use null
        val bufferSize = maxBytes + 1L // +1 for the null terminator
        val buffer = arena.allocate(bufferSize)
        val converted = CFStringGetCString(ref, buffer, bufferSize, KCF_STRING_ENCODING_UTF8)
        if (converted.toInt() == 0) null else buffer.getString(0L)
    }

    private const val HITOOLBOX = "HIToolbox"
    private const val CARBON_CORE = "CarbonCore"
    private const val CARBON_CORE_PATH =
        "/System/Library/Frameworks/CoreServices.framework/Frameworks/CarbonCore.framework/CarbonCore"
    private const val HITOOLBOX_PATH =
        "/System/Library/Frameworks/Carbon.framework/Frameworks/HIToolbox.framework/HIToolbox"
    private const val KCF_STRING_ENCODING_UTF8 = 0x08000100
}
