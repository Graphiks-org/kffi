package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemorySegment
import org.graphiks.kffi.win32.generated.AreDpiAwarenessContextsEqual
import org.graphiks.kffi.win32.generated.GetThreadDpiAwarenessContext
import org.graphiks.kffi.win32.generated.SetThreadDpiAwarenessContext

/** Opaque DPI_AWARENESS_CONTEXT handle; it is never dereferenced by KFFI. */
@JvmInline
public value class Win32DpiContext(public val raw: Long)

/** Thread-scoped DPI context operations, allowing exact restoration of the previous context. */
public object Win32DpiAwareness {
    /** DPI_AWARENESS_CONTEXT_PER_MONITOR_AWARE_V2 ((DPI_AWARENESS_CONTEXT)-4). */
    public val PER_MONITOR_AWARE_V2: Win32DpiContext = Win32DpiContext(-4L)

    public fun currentThreadContext(): Win32DpiContext {
        requireWin32Input()
        return checkedContext(GetThreadDpiAwarenessContext(), "GetThreadDpiAwarenessContext")
    }

    /** Sets the calling thread's context and returns its previous context for restoration. */
    public fun setThreadContext(context: Win32DpiContext): Win32DpiContext {
        require(context.raw != 0L) { "DPI context must not be null" }
        requireWin32Input()
        return checkedContext(
            SetThreadDpiAwarenessContext(MemorySegment.ofAddress(context.raw)),
            "SetThreadDpiAwarenessContext",
        )
    }

    public fun areEqual(first: Win32DpiContext, second: Win32DpiContext): Boolean {
        require(first.raw != 0L && second.raw != 0L) { "DPI contexts must not be null" }
        requireWin32Input()
        return AreDpiAwarenessContextsEqual(
            MemorySegment.ofAddress(first.raw),
            MemorySegment.ofAddress(second.raw),
        ) != 0
    }

    private fun checkedContext(segment: MemorySegment, operation: String): Win32DpiContext {
        check(segment.address() != 0L) { "$operation returned a null DPI context" }
        return Win32DpiContext(segment.address())
    }
}
