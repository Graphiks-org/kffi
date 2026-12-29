package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.win32.generated.DXGI_MODE_DESC
import org.graphiks.kffi.win32.generated.DXGI_OUTPUT_DESC
import org.graphiks.kffi.win32.generated.DXGI_RATIONAL
import org.graphiks.kffi.win32.generated.init

/** One detached DXGI display mode. Refresh fields are unsigned 32-bit values. */
public data class Win32DxgiMode(
    public val width: Int,
    public val height: Int,
    public val refreshNumerator: Long,
    public val refreshDenominator: Long,
    public val format: Int,
    public val scanlineOrdering: Int,
    public val scaling: Int,
)

/** One detached output description; the monitor handle remains borrowed. */
public data class Win32DxgiOutputDescription(
    public val deviceName: String,
    public val left: Int,
    public val top: Int,
    public val right: Int,
    public val bottom: Int,
    public val attachedToDesktop: Boolean,
    public val rotation: Int,
    public val monitorAddress: Long,
)

/** Generic DXGI COM frontier shared by swapchain state and output owners. */
internal interface Win32DxgiNativePort {
    fun call(address: Long, slot: Int, signature: String, vararg arguments: Any): Int
    fun release(address: Long)
}

internal object Win32DxgiGeneratedPort : Win32DxgiNativePort {
    @Suppress("unused") private val loaded = init()
    override fun call(address: Long, slot: Int, signature: String, vararg arguments: Any): Int =
        Win32TextComAbi.call(address, slot, signature, *arguments)
    override fun release(address: Long) = Win32TextComAbi.release(address)
}

/** One owned IDXGIOutput reference, confined to its creating thread. */
public class Win32DxgiOutput internal constructor(
    public val address: Long,
    private val port: Win32DxgiNativePort,
) : AutoCloseable {
    private val thread = Thread.currentThread()
    public var isClosed: Boolean = false
        private set

    public fun description(): Win32DxgiOutputDescription {
        checkOpen()
        return Arena.ofConfined().use { arena ->
            val output = DXGI_OUTPUT_DESC.allocate(arena)
            Win32D3D12Swapchain.checkResult(port.call(address, SLOT_GET_DESC, "p", output))
            val rectangle = DXGI_OUTPUT_DESC().DesktopCoordinates(output)
            Win32DxgiOutputDescription(
                deviceName = readWideString(DXGI_OUTPUT_DESC().DeviceName(output), 32),
                left = rectangle.get(ValueLayout.JAVA_INT, 0),
                top = rectangle.get(ValueLayout.JAVA_INT, 4),
                right = rectangle.get(ValueLayout.JAVA_INT, 8),
                bottom = rectangle.get(ValueLayout.JAVA_INT, 12),
                attachedToDesktop = intField(output, DXGI_OUTPUT_DESC.layout, "AttachedToDesktop") != 0,
                rotation = intField(output, DXGI_OUTPUT_DESC.layout, "Rotation"),
                monitorAddress = DXGI_OUTPUT_DESC().Monitor(output).address(),
            )
        }
    }

    /** Returns a fresh mode list; no display mode is changed. */
    public fun modes(format: Int): List<Win32DxgiMode> {
        checkOpen()
        require(format >= 0) { "format must be unsigned" }
        return Arena.ofConfined().use { arena ->
            val count = arena.allocate(ValueLayout.JAVA_INT)
            Win32D3D12Swapchain.checkResult(port.call(address, SLOT_GET_DISPLAY_MODE_LIST, "iipp",
                format, 0, count, MemorySegment.NULL))
            val expected = count.get(ValueLayout.JAVA_INT, 0)
            check(expected in 0..MAX_MODES) { "DXGI returned an unreasonable mode count $expected" }
            if (expected == 0) return@use emptyList()
            val modes = DXGI_MODE_DESC.allocateArray(expected.toLong(), arena)
            count.set(ValueLayout.JAVA_INT, 0, expected)
            Win32D3D12Swapchain.checkResult(port.call(address, SLOT_GET_DISPLAY_MODE_LIST, "iipp",
                format, 0, count, modes))
            val actual = count.get(ValueLayout.JAVA_INT, 0)
            check(actual in 0..expected) { "DXGI mode list grew during readback" }
            (0 until actual).map { index -> readMode(DXGI_MODE_DESC.asSlice(modes, index.toLong())) }
        }
    }

    /**
     * Ask DXGI for its closest mode without applying it to the display.
     * Some runtimes reject a D3D12 concerned device; the default null device is portable.
     */
    public fun findClosestMatchingMode(
        mode: Win32DxgiMode,
        concernedDeviceAddress: Long = 0L,
    ): Win32DxgiMode {
        checkOpen()
        return Arena.ofConfined().use { arena ->
            val requested = DXGI_MODE_DESC.allocate(arena)
            writeMode(requested, mode)
            val closest = DXGI_MODE_DESC.allocate(arena)
            Win32D3D12Swapchain.checkResult(port.call(address, SLOT_FIND_CLOSEST_MATCHING_MODE, "ppp",
                requested, closest, MemorySegment.ofAddress(concernedDeviceAddress)))
            readMode(closest)
        }
    }

    override fun close() {
        checkThread()
        if (isClosed) return
        isClosed = true
        port.release(address)
    }

    internal fun checkOpen() {
        checkThread()
        check(!isClosed) { "the DXGI output owner is closed" }
    }

    private fun checkThread() {
        check(thread === Thread.currentThread()) { "DXGI output calls are confined to their owner thread" }
    }

    internal companion object {
        const val SLOT_GET_DESC = 7
        const val SLOT_GET_DISPLAY_MODE_LIST = 8
        const val SLOT_FIND_CLOSEST_MATCHING_MODE = 9
        private const val MAX_MODES = 4096
    }
}

internal object Win32DxgiSwapchainState {
    const val SLOT_SET_FULLSCREEN_STATE = 10
    const val SLOT_GET_FULLSCREEN_STATE = 11
    const val SLOT_GET_CONTAINING_OUTPUT = 15

    fun fullscreenState(port: Win32DxgiNativePort, swapchain: Long): Boolean = Arena.ofConfined().use { arena ->
        val fullscreen = arena.allocate(ValueLayout.JAVA_INT)
        Win32D3D12Swapchain.checkResult(port.call(swapchain, SLOT_GET_FULLSCREEN_STATE, "pp",
            fullscreen, MemorySegment.NULL))
        fullscreen.get(ValueLayout.JAVA_INT, 0) != 0
    }

    fun setFullscreen(port: Win32DxgiNativePort, swapchain: Long, enabled: Boolean, targetOutput: Long) {
        Win32D3D12Swapchain.checkResult(port.call(swapchain, SLOT_SET_FULLSCREEN_STATE, "ip",
            if (enabled) 1 else 0, MemorySegment.ofAddress(targetOutput)))
    }

    fun containingOutput(port: Win32DxgiNativePort, swapchain: Long): Win32DxgiOutput = Arena.ofConfined().use { arena ->
        val output = arena.allocate(ValueLayout.ADDRESS)
        Win32D3D12Swapchain.checkResult(port.call(swapchain, SLOT_GET_CONTAINING_OUTPUT, "p", output))
        val address = output.get(ValueLayout.ADDRESS, 0).address()
        if (address == 0L) throw Win32D3D12Exception(0x80004003.toInt())
        Win32DxgiOutput(address, port)
    }
}

private fun writeMode(segment: MemorySegment, mode: Win32DxgiMode) {
    require(mode.width >= 0 && mode.height >= 0 && mode.refreshNumerator >= 0L &&
        mode.refreshNumerator <= 0xffffffffL && mode.refreshDenominator >= 0L &&
        mode.refreshDenominator <= 0xffffffffL && mode.format >= 0 &&
        mode.scanlineOrdering >= 0 && mode.scaling >= 0) { "invalid DXGI mode" }
    segment.fill(0)
    segment.set(ValueLayout.JAVA_INT, offset(DXGI_MODE_DESC.layout, "Width"), mode.width)
    segment.set(ValueLayout.JAVA_INT, offset(DXGI_MODE_DESC.layout, "Height"), mode.height)
    val refresh = offset(DXGI_MODE_DESC.layout, "RefreshRate")
    segment.set(ValueLayout.JAVA_INT, refresh + offset(DXGI_RATIONAL.layout, "Numerator"), mode.refreshNumerator.toInt())
    segment.set(ValueLayout.JAVA_INT, refresh + offset(DXGI_RATIONAL.layout, "Denominator"), mode.refreshDenominator.toInt())
    segment.set(ValueLayout.JAVA_INT, offset(DXGI_MODE_DESC.layout, "Format"), mode.format)
    segment.set(ValueLayout.JAVA_INT, offset(DXGI_MODE_DESC.layout, "ScanlineOrdering"), mode.scanlineOrdering)
    segment.set(ValueLayout.JAVA_INT, offset(DXGI_MODE_DESC.layout, "Scaling"), mode.scaling)
}

private fun readMode(segment: MemorySegment): Win32DxgiMode {
    val refresh = offset(DXGI_MODE_DESC.layout, "RefreshRate")
    return Win32DxgiMode(
        width = intField(segment, DXGI_MODE_DESC.layout, "Width"),
        height = intField(segment, DXGI_MODE_DESC.layout, "Height"),
        refreshNumerator = segment.get(ValueLayout.JAVA_INT,
            refresh + offset(DXGI_RATIONAL.layout, "Numerator")).toUInt().toLong(),
        refreshDenominator = segment.get(ValueLayout.JAVA_INT,
            refresh + offset(DXGI_RATIONAL.layout, "Denominator")).toUInt().toLong(),
        format = intField(segment, DXGI_MODE_DESC.layout, "Format"),
        scanlineOrdering = intField(segment, DXGI_MODE_DESC.layout, "ScanlineOrdering"),
        scaling = intField(segment, DXGI_MODE_DESC.layout, "Scaling"),
    )
}

private fun intField(segment: MemorySegment, layout: MemoryLayout, name: String): Int =
    segment.get(ValueLayout.JAVA_INT, offset(layout, name))

private fun offset(layout: MemoryLayout, name: String): Long =
    layout.byteOffset(MemoryLayout.PathElement.groupElement(name))

private fun readWideString(segment: MemorySegment, capacity: Int): String {
    val chars = ArrayList<Char>(capacity)
    for (index in 0 until capacity) {
        val value = segment.get(ValueLayout.JAVA_CHAR, index * 2L)
        if (value == '\u0000') break
        chars += value
    }
    return chars.joinToString("")
}
