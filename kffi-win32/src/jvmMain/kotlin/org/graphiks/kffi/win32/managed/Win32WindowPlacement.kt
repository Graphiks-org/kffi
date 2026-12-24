package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import org.graphiks.kffi.win32.generated.GetWindowPlacement
import org.graphiks.kffi.win32.generated.SetWindowPlacement
import org.graphiks.kffi.win32.generated.tagPOINT
import org.graphiks.kffi.win32.generated.tagWINDOWPLACEMENT

/** Copied POINT coordinates; no native memory is retained. */
public data class Win32PointValue(public val x: Int, public val y: Int)

/**
 * Scalar snapshot of WINDOWPLACEMENT, including the normal-window rectangle.
 * [showCmd] is the last shown state reported by Windows, not current visibility;
 * use `IsWindowVisible` or `Win32WindowProperties.read` for the latter.
 */
public data class Win32PlacementValue(
    public val flags: Int,
    public val showCmd: Int,
    public val minPosition: Win32PointValue,
    public val maxPosition: Win32PointValue,
    public val normalPosition: Win32WindowRect,
)

/** Owner-thread WINDOWPLACEMENT reads and writes with confined native buffers. */
public object Win32WindowPlacement {
    public const val WPF_SETMINPOSITION: Int = 0x0001
    public const val WPF_RESTORETOMAXIMIZED: Int = 0x0002
    public const val WPF_ASYNCWINDOWPLACEMENT: Int = 0x0004

    public fun read(hwnd: Long): Win32PlacementValue {
        val h = live(hwnd)
        return Arena.ofConfined().use { arena ->
            val segment = tagWINDOWPLACEMENT.allocate(arena)
            tagWINDOWPLACEMENT().length(segment, tagWINDOWPLACEMENT.byteSize.toInt())
            checked(GetWindowPlacement(h, segment), "GetWindowPlacement")
            decode(segment)
        }
    }

    /**
     * Writes a placement and returns the native readback, not the requested value.
     * In particular, `SW_HIDE` is not preserved in the readback `showCmd`.
     */
    public fun write(hwnd: Long, value: Win32PlacementValue): Win32PlacementValue {
        val h = live(hwnd)
        Arena.ofConfined().use { arena ->
            val segment = tagWINDOWPLACEMENT.allocate(arena)
            encode(segment, value)
            checked(SetWindowPlacement(h, segment), "SetWindowPlacement")
        }
        return read(hwnd)
    }

    internal fun decode(segment: MemorySegment): Win32PlacementValue {
        val placement = tagWINDOWPLACEMENT()
        val expectedLength = tagWINDOWPLACEMENT.byteSize.toInt()
        check(placement.length(segment) == expectedLength) {
            "unexpected WINDOWPLACEMENT length ${placement.length(segment)}, expected $expectedLength"
        }
        return Win32PlacementValue(
            flags = placement.flags(segment),
            showCmd = placement.showCmd(segment),
            minPosition = readPoint(placement.ptMinPosition(segment)),
            maxPosition = readPoint(placement.ptMaxPosition(segment)),
            normalPosition = Win32WindowProperties.decodeRect(placement.rcNormalPosition(segment)),
        )
    }

    internal fun encode(segment: MemorySegment, value: Win32PlacementValue) {
        val placement = tagWINDOWPLACEMENT()
        placement.length(segment, tagWINDOWPLACEMENT.byteSize.toInt())
        placement.flags(segment, value.flags)
        placement.showCmd(segment, value.showCmd)
        writePoint(placement.ptMinPosition(segment), value.minPosition)
        writePoint(placement.ptMaxPosition(segment), value.maxPosition)

        val normal = value.normalPosition
        val rect = placement.rcNormalPosition(segment)
        org.graphiks.kffi.win32.generated.tagRECT().also { native ->
            native.left(rect, normal.x)
            native.top(rect, normal.y)
            native.right(rect, checkedEnd(normal.x, normal.width))
            native.bottom(rect, checkedEnd(normal.y, normal.height))
        }
    }

    private fun readPoint(segment: MemorySegment): Win32PointValue {
        val point = tagPOINT()
        return Win32PointValue(point.x(segment), point.y(segment))
    }

    private fun writePoint(segment: MemorySegment, value: Win32PointValue) {
        val point = tagPOINT()
        point.x(segment, value.x)
        point.y(segment, value.y)
    }

    private fun checkedEnd(start: Int, extent: Int): Int {
        require(extent >= 0) { "RECT extent must not be negative" }
        val end = start.toLong() + extent.toLong()
        require(end >= Int.MIN_VALUE.toLong() && end <= Int.MAX_VALUE.toLong()) {
            "RECT endpoint overflows Windows LONG"
        }
        return end.toInt()
    }

    private fun live(hwnd: Long): MemorySegment {
        requireWin32Input()
        return MemorySegment.ofAddress(hwnd).also {
            check(org.graphiks.kffi.win32.generated.IsWindow(it) != 0) { "native window is not live" }
        }
    }

    private fun checked(result: Int, operation: String) {
        if (result == 0) {
            val error = org.graphiks.kffi.win32.generated.GetLastError()
            error("$operation failed: $error")
        }
    }
}
