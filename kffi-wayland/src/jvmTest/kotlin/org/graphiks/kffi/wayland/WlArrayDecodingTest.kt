package org.graphiks.kffi.wayland

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import org.graphiks.kffi.wayland.managed.copyWlArrayInts

/**
 * A `struct wl_array *` reaches a listener as a bare pointer, so the segment it is presented as has
 * no bounds at all. Every test here goes through exactly that shape, because the bug this covers is
 * invisible from a normal bounded segment: the code read `size` out of a zero-length segment, which
 * throws before any array is ever looked at.
 */
class WlArrayDecodingTest {

    @Test
    fun readsThePayloadThroughTheDataField() {
        Arena.ofConfined().use { arena ->
            assertEquals(listOf(17, 42), copyWlArrayInts(wlArray(arena, listOf(17, 42))))
        }
    }

    @Test
    fun anEmptyArrayIsEmptyAndNotAnError() {
        // The first xdg_toplevel.configure of every window carries array[0].
        Arena.ofConfined().use { arena ->
            assertEquals(emptyList(), copyWlArrayInts(wlArray(arena, emptyList())))
        }
    }

    @Test
    fun theAllocatedCapacityIsNotMistakenForThePayload() {
        Arena.ofConfined().use { arena ->
            // alloc is deliberately far larger than size: reading ints at offset 0 would return the
            // header words (size, then alloc) instead of the elements.
            val delivered = wlArray(arena, listOf(3, 7, 11), allocatedBytes = 4096L)
            assertEquals(listOf(3, 7, 11), copyWlArrayInts(delivered))
        }
    }

    @Test
    fun aBarePointerThrowsBeforeItIsReinterpreted() {
        Arena.ofConfined().use { arena ->
            val delivered = wlArray(arena, listOf(1))
            // This is the failure the decoder exists to absorb; if FFM ever stops throwing here, the
            // reinterpret is no longer load-bearing and this test says so.
            assertFailsWith<IndexOutOfBoundsException> { delivered.get(ValueLayout.JAVA_LONG, 0L) }
        }
    }

    /**
     * Builds a `wl_array` whose payload is [elements], then hands it back the way libwayland hands it
     * to an upcall: a zero-length segment at that address.
     */
    private fun wlArray(
        arena: Arena,
        elements: List<Int>,
        allocatedBytes: Long = elements.size * INT_BYTES,
    ): MemorySegment {
        val payloadBytes = elements.size * INT_BYTES
        val buffer = arena.allocate(HEADER_BYTES + payloadBytes)
        buffer.set(ValueLayout.JAVA_LONG, 0L, payloadBytes)
        buffer.set(ValueLayout.JAVA_LONG, 8L, allocatedBytes)
        val data = if (payloadBytes == 0L) {
            MemorySegment.NULL
        } else {
            buffer.asSlice(HEADER_BYTES, payloadBytes)
        }
        buffer.set(ValueLayout.ADDRESS, 16L, data)
        elements.forEachIndexed { index, value ->
            buffer.set(ValueLayout.JAVA_INT, HEADER_BYTES + index * INT_BYTES, value)
        }
        return buffer.asSlice(0L, 0L)
    }

    private companion object {
        const val HEADER_BYTES: Long = 24L
        const val INT_BYTES: Long = 4L
    }
}
