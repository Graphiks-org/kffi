package org.graphiks.kffi.wayland.managed

import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout

/**
 * `struct wl_array { size_t size; size_t alloc; void *data; }` — 24 bytes on LP64.
 *
 * The third field is the one that gets forgotten: a `wl_array` is not a header followed by inline
 * elements, so the payload is reached through `data` and never at offset 0.
 */
private const val WL_ARRAY_HEADER_BYTES: Long = 24L
private const val WL_ARRAY_SIZE_OFFSET: Long = 0L
private const val WL_ARRAY_DATA_OFFSET: Long = 16L

private const val INT_BYTES: Long = 4L

/**
 * Copies the `int` elements of a `struct wl_array *` out of native memory.
 *
 * Upcall parameters arrive as bare pointers, so the segment they are presented as has **no bounds**:
 * reading `size` is itself an out-of-bounds access until the segment is reinterpreted. That is not a
 * corner case — every first `xdg_toplevel.configure` carries an empty array, so this path runs on
 * every window that is ever shown.
 *
 * The payload is copied rather than exposed because the memory is only valid until the upcall
 * returns, and a `size` of zero with a null `data` pointer is a valid, empty array.
 */
internal fun copyWlArrayInts(array: MemorySegment): List<Int> {
    val header = array.reinterpret(WL_ARRAY_HEADER_BYTES)
    val byteSize = header.get(ValueLayout.JAVA_LONG, WL_ARRAY_SIZE_OFFSET)
    if (byteSize <= 0L) {
        return emptyList()
    }
    val data = header.get(ValueLayout.ADDRESS, WL_ARRAY_DATA_OFFSET)
    // A server that announces elements without a buffer is broken; reading through the null pointer
    // would turn that into a crash the caller cannot attribute.
    if (data.address() == 0L) {
        return emptyList()
    }
    val payload = data.reinterpret(byteSize)
    return List((byteSize / INT_BYTES).toInt()) { index ->
        payload.get(ValueLayout.JAVA_INT, index * INT_BYTES)
    }
}
