package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemorySegment
import org.graphiks.kffi.win32.generated.GetCurrentThreadId
import org.graphiks.kffi.win32.generated.GetLastError
import org.graphiks.kffi.win32.generated.GetWindowThreadProcessId
import org.graphiks.kffi.win32.generated.IsWindow
import org.graphiks.kffi.win32.generated.SetLastError
import org.graphiks.kffi.win32.generated.SetWindowLongPtrW
import org.graphiks.kffi.win32.generated.ShowWindow

internal class Win32WindowPresentationWindowGoneException(
    val hwnd: Long,
) : RuntimeException("the native window $hwnd is no longer live")

internal class Win32WindowPresentationNativeException(
    val code: Int,
    message: String,
    cause: Throwable? = null,
) : RuntimeException(message, cause)

internal fun Throwable.toWindowPresentationFailure(
    operation: Win32WindowPresentationOperation,
): Win32WindowPresentationFailure = Win32WindowPresentationFailure(
    operation = operation,
    code = (this as? Win32WindowPresentationNativeException)?.code ?: 0,
    message = message ?: toString(),
)

/** Closed scalar port; portable fakes never load Win32 or retain native memory. */
internal interface Win32WindowPresentationNativePort {
    val isSupported: Boolean

    fun isWindow(hwnd: Long): Boolean

    fun isOwnerThread(hwnd: Long): Boolean

    fun read(hwnd: Long): Win32WindowPresentationReadback

    fun setStyle(hwnd: Long, style: Int)

    fun setExtendedStyle(hwnd: Long, style: Int)

    fun setTopmost(hwnd: Long, topmost: Boolean)

    fun setVisible(hwnd: Long, visible: Boolean)

    fun setBounds(hwnd: Long, bounds: Win32WindowRect)

    fun writePlacement(hwnd: Long, placement: Win32PlacementValue)

    companion object {
        val native: Win32WindowPresentationNativePort =
            object : Win32WindowPresentationNativePort {
                override val isSupported: Boolean
                    get() = System.getProperty("os.name", "")
                        .startsWith("Windows", ignoreCase = true)

                override fun isWindow(hwnd: Long): Boolean {
                    if (!isSupported || hwnd == 0L) return false
                    requireWin32Input()
                    return IsWindow(MemorySegment.ofAddress(hwnd)) != 0
                }

                override fun isOwnerThread(hwnd: Long): Boolean = withLive(hwnd) { handle ->
                    GetWindowThreadProcessId(handle, MemorySegment.NULL) == GetCurrentThreadId()
                }

                override fun read(hwnd: Long): Win32WindowPresentationReadback = withLive(hwnd) {
                    Win32WindowPresentationReadback(
                        properties = Win32WindowProperties.read(hwnd),
                        placement = Win32WindowPlacement.read(hwnd),
                        topmost = Win32WindowOperations.readTopmost(hwnd),
                    )
                }

                override fun setStyle(hwnd: Long, style: Int): Unit = withLive(hwnd) {
                    Win32WindowProperties.setStyle(hwnd, style)
                }

                override fun setExtendedStyle(hwnd: Long, style: Int): Unit = withLive(hwnd) { handle ->
                    SetLastError(0)
                    val previous = SetWindowLongPtrW(
                        handle,
                        GWL_EXSTYLE,
                        style.toLong() and 0xffffffffL,
                    )
                    val error = GetLastError()
                    if (previous == 0L && error != 0) {
                        throw Win32WindowPresentationNativeException(
                            error,
                            "SetWindowLongPtrW(exStyle) failed: $error",
                        )
                    }
                }

                override fun setTopmost(hwnd: Long, topmost: Boolean): Unit = withLive(hwnd) {
                    Win32WindowOperations.setTopmost(hwnd, topmost)
                }

                override fun setVisible(hwnd: Long, visible: Boolean): Unit = withLive(hwnd) { handle ->
                    ShowWindow(handle, if (visible) SW_SHOW else SW_HIDE)
                }

                override fun setBounds(hwnd: Long, bounds: Win32WindowRect): Unit = withLive(hwnd) {
                    Win32WindowProperties.setBounds(
                        hwnd,
                        x = bounds.x,
                        y = bounds.y,
                        width = bounds.width,
                        height = bounds.height,
                        frameChanged = true,
                    )
                }

                override fun writePlacement(
                    hwnd: Long,
                    placement: Win32PlacementValue,
                ): Unit = withLive(hwnd) {
                    Win32WindowPlacement.write(hwnd, placement)
                }

                private fun live(hwnd: Long): MemorySegment {
                    requireWin32Input()
                    return MemorySegment.ofAddress(hwnd).also { handle ->
                        if (IsWindow(handle) == 0) {
                            throw Win32WindowPresentationWindowGoneException(hwnd)
                        }
                    }
                }

                private fun <T> withLive(
                    hwnd: Long,
                    block: (MemorySegment) -> T,
                ): T {
                    val handle = live(hwnd)
                    try {
                        return block(handle)
                    } catch (failure: Throwable) {
                        if (failure is Win32WindowPresentationWindowGoneException) throw failure
                        if (!isWindow(hwnd)) throw Win32WindowPresentationWindowGoneException(hwnd)
                        throw failure
                    }
                }
            }
    }
}

private const val GWL_EXSTYLE: Int = -20
private const val SW_HIDE: Int = 0
private const val SW_SHOW: Int = 5
