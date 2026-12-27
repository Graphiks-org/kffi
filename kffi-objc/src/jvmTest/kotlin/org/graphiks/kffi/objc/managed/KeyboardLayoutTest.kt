package org.graphiks.kffi.objc.managed

import java.lang.foreign.MemorySegment
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * Cross-platform fake-based tests for the keyboard-layout managed API.
 *
 * These run on macOS/Linux/Windows: every native interaction goes through the
 * internal [KeyboardLayoutNative] seam, which the fake below implements without
 * loading any framework. Real TIS/UC calls stay behind the macOS integration gate.
 */
class KeyboardLayoutTest {

    // ── Task A: current input source ────────────────────────────────────────

    @Test
    fun currentInputSourceReturnsDetachedInfoForCurrentSource() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.currentKeyboardSource = us

        val info = KeyboardInputSources.currentInputSource(native)

        assertEquals(KeyboardInputSourceInfo(KeyboardInputSourceId("com.apple.keylayout.US"), true), info)
    }

    @Test
    fun currentInputSourceReportsMissingUnicodeLayoutData() {
        val native = FakeKeyboardLayoutNative()
        val source = native.addSource(id = "com.apple.keylayout.NoData", layoutData = 0L, pointer = 0L)
        native.currentKeyboardSource = source

        val info = assertNotNull(KeyboardInputSources.currentInputSource(native))
        assertFalse(info.hasUnicodeLayoutData)
    }

    @Test
    fun currentInputSourceReturnsNullWhenThereIsNoCurrentSource() {
        val native = FakeKeyboardLayoutNative()
        native.currentKeyboardSource = 0L

        assertNull(KeyboardInputSources.currentInputSource(native))
        assertTrue(
            native.events.any { it.startsWith("copyCurrentInputSource") },
            "facade must consult the native seam before returning null: ${native.events}",
        )
    }

    @Test
    fun currentInputSourceReleasesTheCopiedSourceOnEveryPath() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.currentKeyboardSource = us

        KeyboardInputSources.currentInputSource(native)

        // TISCopyCurrentKeyboardInputSource is +1; the facade must release it exactly once.
        assertEquals(0, native.retainCount[us])
        assertEquals(1, native.events.count { it == "release($us)=0" })
    }

    @Test
    fun currentInputSourceRefusesOffMainThread() {
        val native = FakeKeyboardLayoutNative(mainThread = false)
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.currentKeyboardSource = us

        assertFailsWith<IllegalStateException> {
            KeyboardInputSources.currentInputSource(native)
        }
        // Refusal happens before any native copy: nothing was acquired.
        assertEquals(0, native.retainCount[us] ?: 0)
    }

    // ── Task A: keyboard layout enumeration ─────────────────────────────────

    @Test
    fun keyboardLayoutsReturnsDetachedInfoForEveryListedSource() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        val fr = native.addSource(id = "com.apple.keylayout.French", layoutData = 200L, pointer = 0xBBBBL)
        native.listResult = listOf(us, fr)

        val layouts = KeyboardInputSources.keyboardLayouts(includeAllInstalled = true, native = native)

        assertEquals(
            listOf(
                KeyboardInputSourceInfo(KeyboardInputSourceId("com.apple.keylayout.US"), true),
                KeyboardInputSourceInfo(KeyboardInputSourceId("com.apple.keylayout.French"), true),
            ),
            layouts,
        )
    }

    @Test
    fun keyboardLayoutsReleasesTheListArrayAfterDetaching() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.listResult = listOf(us)

        KeyboardInputSources.keyboardLayouts(native = native)

        val arrayRef = native.lastListArray
        assertNotNull(arrayRef)
        assertEquals(0, native.retainCount[arrayRef], "list array must be released after detaching")
        // Reading properties is borrowed: no retain of the source for a mere info read.
        assertEquals(0, native.retainCount[us] ?: 0, "info reads must not retain the borrowed source")
    }

    @Test
    fun keyboardLayoutsReturnsEmptyWhenListIsNull() {
        val native = FakeKeyboardLayoutNative()
        native.listResult = null // simulate TISCreateInputSourceList returning NULL

        assertTrue(KeyboardInputSources.keyboardLayouts(native = native).isEmpty())
        assertTrue(
            native.events.any { it.startsWith("inputSourceList") },
            "facade must consult the native seam: ${native.events}",
        )
    }

    @Test
    fun keyboardLayoutsRefusesOffMainThread() {
        val native = FakeKeyboardLayoutNative(mainThread = false)

        assertFailsWith<IllegalStateException> {
            KeyboardInputSources.keyboardLayouts(native = native)
        }
        assertNull(native.lastListArray, "refusal must happen before any native list call")
    }

    // ── Task A: open by ID ──────────────────────────────────────────────────

    @Test
    fun openKeyboardLayoutReturnsOwnerForMatchingId() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        val fr = native.addSource(id = "com.apple.keylayout.French", layoutData = 200L, pointer = 0xBBBBL)
        native.listResult = listOf(us, fr)

        val layout = KeyboardInputSources.openKeyboardLayout(
            KeyboardInputSourceId("com.apple.keylayout.US"),
            includeAllInstalled = false,
            native = native,
        )

        assertNotNull(layout)
        assertEquals(KeyboardInputSourceId("com.apple.keylayout.US"), layout.inputSource.id)
        layout.close()
    }

    @Test
    fun openKeyboardLayoutReturnsNullForUnknownId() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.listResult = listOf(us)

        val layout = KeyboardInputSources.openKeyboardLayout(
            KeyboardInputSourceId("com.apple.keylayout.Klingon"),
            native = native,
        )

        assertNull(layout)
        assertTrue(
            native.events.any { it.startsWith("inputSourceList") },
            "facade must consult the native seam: ${native.events}",
        )
        assertEquals(0, native.retainCount[native.lastListArray] ?: 0, "list array must be released")
    }

    @Test
    fun openKeyboardLayoutRetainsElementBeforeReleasingArray() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.listResult = listOf(us)

        val layout = assertNotNull(
            KeyboardInputSources.openKeyboardLayout(KeyboardInputSourceId("com.apple.keylayout.US"), native = native),
        )

        val arrayRef = assertNotNull(native.lastListArray)
        val retainElementIndex = native.events.indexOf("retain($us)=1")
        val releaseArrayIndex = native.events.indexOf("release($arrayRef)=0")
        assertTrue(retainElementIndex >= 0, "element must be retained: ${native.events}")
        assertTrue(releaseArrayIndex >= 0, "array must be released: ${native.events}")
        assertTrue(
            retainElementIndex < releaseArrayIndex,
            "element must be retained before the array is released: ${native.events}",
        )
        // The owner now holds +1 source and +1 data.
        assertEquals(1, native.retainCount[us])
        assertEquals(1, native.retainCount[100L])
        layout.close()
    }

    @Test
    fun openKeyboardLayoutReturnsNullWhenSourceHasNoUnicodeData() {
        val native = FakeKeyboardLayoutNative()
        val noData = native.addSource(id = "com.apple.keylayout.NoData", layoutData = 0L, pointer = 0L)
        native.listResult = listOf(noData)

        val layout = KeyboardInputSources.openKeyboardLayout(
            KeyboardInputSourceId("com.apple.keylayout.NoData"),
            native = native,
        )

        assertNull(layout)
        assertTrue(
            native.events.any { it.startsWith("inputSourceList") },
            "facade must consult the native seam: ${native.events}",
        )
        assertTrue(
            native.events.any { it.startsWith("unicodeLayoutData") },
            "facade must check layout data before giving up: ${native.events}",
        )
        // Everything acquired on the way must be released.
        assertEquals(0, native.retainCount[noData] ?: 0)
        assertEquals(0, native.retainCount[native.lastListArray] ?: 0)
    }

    @Test
    fun openKeyboardLayoutRefusesOffMainThread() {
        val native = FakeKeyboardLayoutNative(mainThread = false)

        assertFailsWith<IllegalStateException> {
            KeyboardInputSources.openKeyboardLayout(KeyboardInputSourceId("com.apple.keylayout.US"), native = native)
        }
        assertNull(native.lastListArray)
    }

    // ── Task A: current keyboard layout owner ───────────────────────────────

    @Test
    fun currentKeyboardLayoutTransfersCopyOwnershipToOwner() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.currentLayoutSource = us

        val layout = assertNotNull(KeyboardInputSources.currentKeyboardLayout(native))

        // The +1 copy is transferred to the owner (not released by the facade), and data is retained.
        assertEquals(1, native.retainCount[us])
        assertEquals(1, native.retainCount[100L])
        assertEquals(KeyboardInputSourceId("com.apple.keylayout.US"), layout.inputSource.id)
        layout.close()
        assertEquals(0, native.retainCount[us])
        assertEquals(0, native.retainCount[100L])
    }

    @Test
    fun currentKeyboardLayoutReturnsNullWhenNoLayoutSource() {
        val native = FakeKeyboardLayoutNative()
        native.currentLayoutSource = 0L

        assertNull(KeyboardInputSources.currentKeyboardLayout(native))
        assertTrue(
            native.events.any { it.contains("layoutOnly=true") },
            "facade must consult the native seam: ${native.events}",
        )
    }

    // ── Task A: selection (fake only; real selection is separately gated) ────

    @Test
    fun selectKeyboardLayoutReturnsSelectedOnSuccess() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.listResult = listOf(us)
        native.selectHandler = { 0 }

        val result = KeyboardInputSources.selectKeyboardLayout(KeyboardInputSourceId("com.apple.keylayout.US"), native = native)

        assertIs<KeyboardSelectionResult.Selected>(result)
        assertEquals(listOf(us), native.selectedSources)
    }

    @Test
    fun selectKeyboardLayoutReturnsNotFoundForUnknownId() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.listResult = listOf(us)

        val result = KeyboardInputSources.selectKeyboardLayout(KeyboardInputSourceId("com.apple.keylayout.Klingon"), native = native)

        assertIs<KeyboardSelectionResult.NotFound>(result)
        assertTrue(native.selectedSources.isEmpty())
        assertTrue(
            native.events.any { it.startsWith("inputSourceList") },
            "facade must consult the native seam: ${native.events}",
        )
    }

    @Test
    fun selectKeyboardLayoutReturnsRejectedOnErrorStatus() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.listResult = listOf(us)
        native.selectHandler = { -50 }

        val result = KeyboardInputSources.selectKeyboardLayout(KeyboardInputSourceId("com.apple.keylayout.US"), native = native)

        val rejected = assertIs<KeyboardSelectionResult.Rejected>(result)
        assertEquals(KeyboardStatus.ParamError, rejected.status)
    }

    @Test
    fun selectKeyboardLayoutRefusesOffMainThread() {
        val native = FakeKeyboardLayoutNative(mainThread = false)

        assertFailsWith<IllegalStateException> {
            KeyboardInputSources.selectKeyboardLayout(KeyboardInputSourceId("com.apple.keylayout.US"), native = native)
        }
        assertTrue(native.selectedSources.isEmpty())
    }

    // ── Task A: owner close / ownership graph ───────────────────────────────

    @Test
    fun closeReleasesDataThenSourceExactlyOnceAndIsIdempotent() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.listResult = listOf(us)
        val layout = assertNotNull(
            KeyboardInputSources.openKeyboardLayout(KeyboardInputSourceId("com.apple.keylayout.US"), native = native),
        )
        native.events.clear()

        layout.close()
        layout.close()
        layout.close()

        val dataRelease = native.events.indexOf("release(100)=0")
        val sourceRelease = native.events.indexOf("release($us)=0")
        assertTrue(dataRelease >= 0, "data must be released: ${native.events}")
        assertTrue(sourceRelease >= 0, "source must be released: ${native.events}")
        assertTrue(dataRelease < sourceRelease, "data must be released before source: ${native.events}")
        assertEquals(1, native.events.count { it == "release(100)=0" }, "data released exactly once")
        assertEquals(1, native.events.count { it == "release($us)=0" }, "source released exactly once")
    }

    @Test
    fun exceptionDuringOpenReleasesEverythingAcquired() {
        val native = FakeKeyboardLayoutNative()
        val us = native.addSource(id = "com.apple.keylayout.US", layoutData = 100L, pointer = 0xAAAAL)
        native.listResult = listOf(us)
        native.throwOnDataBytePointer = true

        assertFailsWith<RuntimeException> {
            KeyboardInputSources.openKeyboardLayout(KeyboardInputSourceId("com.apple.keylayout.US"), native = native)
        }

        // Array, retained element and retained data must all be released on the failure path.
        assertEquals(0, native.retainCount[native.lastListArray] ?: 0, "array released")
        assertEquals(0, native.retainCount[us] ?: 0, "element released")
        assertEquals(0, native.retainCount[100L] ?: 0, "data released")
    }

    // ── Task A: value semantics ─────────────────────────────────────────────

    @Test
    fun inputSourceIdRejectsBlankValue() {
        assertFailsWith<IllegalArgumentException> { KeyboardInputSourceId("") }
        assertFailsWith<IllegalArgumentException> { KeyboardInputSourceId("   ") }
    }

    @Test
    fun deadKeyStateInitialIsInactiveAndNonZeroIsActive() {
        assertFalse(KeyboardDeadKeyState.Initial.isActive)
        assertTrue(KeyboardDeadKeyState(1u).isActive)
        assertTrue(KeyboardDeadKeyState(0xFFFFu).isActive)
    }

    @Test
    fun keyboardStatusSuccessOnlyForZero() {
        assertTrue(KeyboardStatus.Success.isSuccess)
        assertFalse(KeyboardStatus.ParamError.isSuccess)
        assertFalse(KeyboardStatus.OutputBufferTooSmall.isSuccess)
        assertEquals(-25340, KeyboardStatus.OutputBufferTooSmall.rawValue)
    }

    // ── Task A: public surface carries no native handles ────────────────────

    @Test
    fun publicSurfaceCarriesNoNativeHandles() {
        val publicTypes = listOf(
            KeyboardInputSourceId::class.java,
            KeyboardInputSourceInfo::class.java,
            KeyboardKeyAction::class.java,
            KeyboardModifierState::class.java,
            KeyboardDeadKeyState::class.java,
            KeyboardTranslationRequest::class.java,
            KeyboardStatus::class.java,
            KeyboardTranslationResult::class.java,
            KeyboardSelectionResult::class.java,
            KeyboardSelectionResult.Selected::class.java,
            KeyboardSelectionResult.NotFound::class.java,
            KeyboardSelectionResult.Rejected::class.java,
            KeyboardInputSources::class.java,
            UnicodeKeyboardLayout::class.java,
        )
        val referenced = publicTypes.flatMap { type ->
            type.declaredFields.map { it.type } +
                type.declaredMethods.flatMap { listOf(it.returnType) + it.parameterTypes } +
                type.declaredConstructors.flatMap { it.parameterTypes.toList() }
        }
        assertFalse(
            referenced.any { it == MemorySegment::class.java },
            "public keyboard-layout surface must not expose MemorySegment: $referenced",
        )
    }
}

/** Detached fake source: an id plus the borrowed layout-data ref (0 = none). */
private data class FakeSource(val id: String?, val layoutData: Long)

/**
 * In-memory [KeyboardLayoutNative] that simulates CF/TIS retain semantics so tests can
 * verify the ownership graph without loading any native framework.
 */
private class FakeKeyboardLayoutNative(
    var mainThread: Boolean = true,
) : KeyboardLayoutNative {
    val retainCount = mutableMapOf<Long, Int>()
    val events = mutableListOf<String>()
    private var nextRef = 1L

    private val sources = mutableMapOf<Long, FakeSource>()
    var currentKeyboardSource = 0L
    var currentLayoutSource = 0L
    var listResult: List<Long>? = emptyList()
    val arrayElements = mutableMapOf<Long, List<Long>>()
    private val dataPointers = mutableMapOf<Long, Long>()

    var lastListArray: Long? = null
    val selectedSources = mutableListOf<Long>()

    var selectHandler: (Long) -> Int = { 0 }
    var translateHandler: (Long, KeyboardTranslationRequest) -> KeyboardTranslationResult =
        { _, request ->
            KeyboardTranslationResult(KeyboardStatus.ParamError, emptyList(), 0L, request.deadKeyState)
        }

    var throwOnDataBytePointer = false
    var throwOnInputSourceId = false

    fun addSource(id: String?, layoutData: Long, pointer: Long): Long {
        val ref = newRef()
        sources[ref] = FakeSource(id, layoutData)
        if (layoutData != 0L) dataPointers[layoutData] = pointer
        return ref
    }

    private fun newRef(): Long = nextRef++

    override fun isMainThread(): Boolean = mainThread

    override fun copyCurrentInputSource(layoutOnly: Boolean): Long {
        val source = if (layoutOnly) currentLayoutSource else currentKeyboardSource
        events += "copyCurrentInputSource(layoutOnly=$layoutOnly)"
        if (source == 0L) return 0L
        return retain(source) // TIS Copy rule: +1
    }

    override fun inputSourceList(id: KeyboardInputSourceId?, includeAllInstalled: Boolean): Long {
        events += "inputSourceList(id=${id?.value}, includeAllInstalled=$includeAllInstalled)"
        val snapshot = listResult ?: return 0L // simulate NULL return
        val array = newRef()
        val matched = snapshot.filter { source -> id == null || sources[source]?.id == id.value }
        arrayElements[array] = matched
        lastListArray = array
        return retain(array) // TIS Create rule: +1
    }

    override fun inputSourceId(source: Long): String? {
        events += "inputSourceId($source)"
        if (throwOnInputSourceId) throw RuntimeException("injected inputSourceId failure")
        return sources[source]?.id
    }

    override fun unicodeLayoutData(source: Long): Long {
        events += "unicodeLayoutData($source)"
        return sources[source]?.layoutData ?: 0L
    }

    override fun selectInputSource(source: Long): Int {
        events += "selectInputSource($source)"
        selectedSources += source
        return selectHandler(source)
    }

    override fun retain(ref: Long): Long {
        val count = (retainCount[ref] ?: 0) + 1
        retainCount[ref] = count
        events += "retain($ref)=$count"
        return ref
    }

    override fun release(ref: Long) {
        val count = (retainCount[ref] ?: 0) - 1
        retainCount[ref] = count
        events += "release($ref)=$count"
        check(count >= 0) { "over-release of ref $ref" }
    }

    override fun arrayCount(array: Long): Long {
        events += "arrayCount($array)"
        return arrayElements[array]?.size?.toLong() ?: 0L
    }

    override fun arrayValueAtIndex(array: Long, index: Long): Long {
        events += "arrayValueAtIndex($array, $index)"
        return arrayElements[array]?.getOrNull(index.toInt()) ?: 0L
    }

    override fun dataLength(data: Long): Long = 512L

    override fun dataBytePointer(data: Long): Long {
        events += "dataBytePointer($data)"
        if (throwOnDataBytePointer) throw RuntimeException("injected dataBytePointer failure")
        return dataPointers[data] ?: 0L
    }

    override fun translate(layoutPointer: Long, request: KeyboardTranslationRequest): KeyboardTranslationResult {
        events += "translate(ptr=$layoutPointer, key=${request.virtualKeyCode}, dead=${request.deadKeyState.rawValue})"
        return translateHandler(layoutPointer, request)
    }
}
