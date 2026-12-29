package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.win32.generated.CloseHandle
import org.graphiks.kffi.win32.generated.CreateEventW
import org.graphiks.kffi.win32.generated.D3D12_DESCRIPTOR_HEAP_DESC
import org.graphiks.kffi.win32.generated.D3D12_HEAP_PROPERTIES
import org.graphiks.kffi.win32.generated.D3D12_PLACED_SUBRESOURCE_FOOTPRINT
import org.graphiks.kffi.win32.generated.D3D12_RESOURCE_BARRIER
import org.graphiks.kffi.win32.generated.D3D12_RESOURCE_DESC
import org.graphiks.kffi.win32.generated.D3D12_RESOURCE_TRANSITION_BARRIER
import org.graphiks.kffi.win32.generated.D3D12_SUBRESOURCE_FOOTPRINT
import org.graphiks.kffi.win32.generated.D3D12_TEXTURE_COPY_LOCATION
import org.graphiks.kffi.win32.generated.GetLastError
import org.graphiks.kffi.win32.generated.WaitForSingleObject
import org.graphiks.kffi.win32.generated.init

/** A clear color in the linear floating-point representation expected by D3D12. */
public data class Win32D3D12ClearColor(
    public val red: Float,
    public val green: Float,
    public val blue: Float,
    public val alpha: Float,
) {
    init {
        require(listOf(red, green, blue, alpha).all { it.isFinite() && it in 0.0f..1.0f }) {
            "clear color components must be finite and between zero and one"
        }
    }
}

/** One detached unsigned RGBA8 pixel. */
public data class Win32D3D12Pixel(
    public val red: Int,
    public val green: Int,
    public val blue: Int,
    public val alpha: Int,
)

/** A packed, detached RGBA8 readback. [copyBytes] never exposes the native mapping. */
public class Win32D3D12Frame internal constructor(
    public val width: Int,
    public val height: Int,
    public val sourceRowPitch: Int,
    private val content: ByteArray,
) {
    public fun copyBytes(): ByteArray = content.copyOf()

    public fun pixel(x: Int, y: Int): Win32D3D12Pixel {
        require(x in 0 until width && y in 0 until height) { "pixel coordinates are outside the frame" }
        val offset = (y * width + x) * 4
        return Win32D3D12Pixel(
            red = content[offset].toInt() and 0xff,
            green = content[offset + 1].toInt() and 0xff,
            blue = content[offset + 2].toInt() and 0xff,
            alpha = content[offset + 3].toInt() and 0xff,
        )
    }
}

/** The fence wait exceeded its caller-supplied bound; native work remains owned by the swapchain. */
public class Win32D3D12TimeoutException(public val timeoutMillis: Long) :
    RuntimeException("D3D12 fence wait exceeded $timeoutMillis ms")

/** A Win32 handle operation failed; [errorCode] is the native GetLastError value. */
public class Win32D3D12SystemException(public val errorCode: Int) :
    RuntimeException("Win32 D3D12 system error $errorCode")

/** A fence wait returned an unexpected Win32 wait result. */
public class Win32D3D12WaitException(public val waitResult: Int, public val errorCode: Int) :
    RuntimeException("D3D12 fence wait result 0x${waitResult.toUInt().toString(16)}, error $errorCode")

/** Generic COM/Win32 frontier kept separate from the swapchain creation port. */
internal interface Win32D3D12ReadbackNativePort {
    fun call(address: Long, slot: Int, signature: String, vararg arguments: Any): Int
    fun callLong(address: Long, slot: Int, signature: String, vararg arguments: Any): Long
    fun callVoid(address: Long, slot: Int, signature: String, vararg arguments: Any)
    fun release(address: Long)
    fun createEvent(): Long
    fun waitForSingleObject(handle: Long, timeoutMillis: Long): Int
    fun closeHandle(handle: Long): Int
    fun lastError(): Int
}

internal object Win32D3D12ReadbackGeneratedPort : Win32D3D12ReadbackNativePort {
    @Suppress("unused") private val loaded = init()

    override fun call(address: Long, slot: Int, signature: String, vararg arguments: Any): Int =
        Win32TextComAbi.call(address, slot, signature, *arguments)

    override fun callLong(address: Long, slot: Int, signature: String, vararg arguments: Any): Long =
        Win32TextComAbi.callLong(address, slot, signature, *arguments)

    override fun callVoid(address: Long, slot: Int, signature: String, vararg arguments: Any) {
        Win32TextComAbi.callVoid(address, slot, signature, *arguments)
    }

    override fun release(address: Long) = Win32TextComAbi.release(address)
    override fun createEvent(): Long = CreateEventW(MemorySegment.NULL, 0, 0, MemorySegment.NULL).address()
    override fun waitForSingleObject(handle: Long, timeoutMillis: Long): Int =
        WaitForSingleObject(MemorySegment.ofAddress(handle), timeoutMillis.toInt())
    override fun closeHandle(handle: Long): Int = CloseHandle(MemorySegment.ofAddress(handle))
    override fun lastError(): Int = GetLastError()
}

/** Minimal real clear/copy/readback operation for the owner's RGBA8 windowed swapchain. */
internal object Win32D3D12Readback {
    private const val DIRECT = 0
    private const val RTV = 2
    private const val HEAP_READBACK = 3
    private const val DIMENSION_BUFFER = 1
    private const val DIMENSION_TEXTURE2D = 3
    private const val LAYOUT_ROW_MAJOR = 1
    private const val STATE_PRESENT = 0
    private const val STATE_RENDER_TARGET = 4
    private const val STATE_COPY_DEST = 1024
    private const val STATE_COPY_SOURCE = 2048
    private const val COPY_SUBRESOURCE_INDEX = 0
    private const val COPY_PLACED_FOOTPRINT = 1
    private const val WAIT_OBJECT_0 = 0
    private const val WAIT_TIMEOUT = 0x102
    private const val MAX_WAIT_MILLIS = 0xfffffffeL

    private val BARRIER_TRANSITION_OFFSET =
        D3D12_RESOURCE_BARRIER.byteSize - D3D12_RESOURCE_TRANSITION_BARRIER.byteSize
    private val COPY_UNION_OFFSET =
        D3D12_TEXTURE_COPY_LOCATION.byteSize - D3D12_PLACED_SUBRESOURCE_FOOTPRINT.byteSize
    private val FOOTPRINT_OFFSET = D3D12_PLACED_SUBRESOURCE_FOOTPRINT.layout.byteOffset(
        MemoryLayout.PathElement.groupElement("Footprint"),
    )
    private val ROW_PITCH_OFFSET = FOOTPRINT_OFFSET + D3D12_SUBRESOURCE_FOOTPRINT.layout.byteOffset(
        MemoryLayout.PathElement.groupElement("RowPitch"),
    )

    fun read(
        ownerResources: Win32ComResources,
        port: Win32D3D12ReadbackNativePort,
        device: Long,
        commandQueue: Long,
        swapchain: Long,
        description: Win32D3D12SwapchainDescription,
        clearColor: Win32D3D12ClearColor,
        timeoutMillis: Long,
    ): Win32D3D12Frame {
        require(timeoutMillis in 1L..MAX_WAIT_MILLIS) { "timeout must fit a bounded Win32 wait" }
        require(description.format == Win32D3D12Swapchain.FORMAT_RGBA8_UNORM &&
            description.sampleCount == 1 && description.bufferCount > 0) {
            "readback requires the owner's non-multisampled RGBA8 swapchain"
        }
        val rowBytes = Math.multiplyExact(description.width, 4)
        val contentSize = Math.multiplyExact(rowBytes, description.height)
        val deadline = System.nanoTime() + Math.multiplyExact(timeoutMillis, 1_000_000L)
        val resources = Win32ComResources()
        var submitted = false
        var gpuComplete = false
        var transferred = false
        var failure: Throwable? = null
        try {
            return Arena.ofConfined().use { arena ->
                fun owned(output: MemorySegment): Long {
                    val address = output.get(ValueLayout.ADDRESS, 0).address()
                    if (address == 0L) throw Win32D3D12Exception(0x80004003.toInt())
                    return resources.own(address, port::release)
                }

                fun query(address: Long, iid: String): Long {
                    val output = arena.allocate(ValueLayout.ADDRESS)
                    Win32D3D12Swapchain.checkResult(port.call(address, 0, "pp",
                        Win32TextComAbi.guid(arena, iid), output))
                    return owned(output)
                }

                val swapchain3 = query(swapchain, Win32D3D12Swapchain.ID_DXGI_SWAPCHAIN3)
                val bufferIndex = port.call(swapchain3, Win32D3D12Swapchain.SLOT_GET_CURRENT_BACK_BUFFER_INDEX, "")
                check(bufferIndex >= 0 && bufferIndex < description.bufferCount) {
                    "DXGI returned invalid back buffer index $bufferIndex"
                }
                val bufferOutput = arena.allocate(ValueLayout.ADDRESS)
                Win32D3D12Swapchain.checkResult(port.call(swapchain, Win32D3D12Swapchain.SLOT_GET_BUFFER, "ipp",
                    bufferIndex, Win32TextComAbi.guid(arena, Win32D3D12Swapchain.ID_D3D12_RESOURCE), bufferOutput))
                val backBuffer = owned(bufferOutput)

                val allocatorOutput = arena.allocate(ValueLayout.ADDRESS)
                Win32D3D12Swapchain.checkResult(port.call(device, Win32D3D12Swapchain.SLOT_CREATE_COMMAND_ALLOCATOR, "ipp",
                    DIRECT, Win32TextComAbi.guid(arena, Win32D3D12Swapchain.ID_D3D12_COMMAND_ALLOCATOR), allocatorOutput))
                val allocator = owned(allocatorOutput)

                val commandListOutput = arena.allocate(ValueLayout.ADDRESS)
                Win32D3D12Swapchain.checkResult(port.call(device, Win32D3D12Swapchain.SLOT_CREATE_COMMAND_LIST, "iipppp",
                    0, DIRECT, MemorySegment.ofAddress(allocator), MemorySegment.NULL,
                    Win32TextComAbi.guid(arena, Win32D3D12Swapchain.ID_D3D12_GRAPHICS_COMMAND_LIST), commandListOutput))
                val commandList = owned(commandListOutput)

                val heapDescription = D3D12_DESCRIPTOR_HEAP_DESC.allocate(arena)
                writeInts(heapDescription, D3D12_DESCRIPTOR_HEAP_DESC.layout,
                    "Type" to RTV, "NumDescriptors" to 1, "Flags" to 0, "NodeMask" to 0)
                val heapOutput = arena.allocate(ValueLayout.ADDRESS)
                Win32D3D12Swapchain.checkResult(port.call(device, Win32D3D12Swapchain.SLOT_CREATE_DESCRIPTOR_HEAP, "ppp",
                    heapDescription, Win32TextComAbi.guid(arena, Win32D3D12Swapchain.ID_D3D12_DESCRIPTOR_HEAP), heapOutput))
                val descriptorHeap = owned(heapOutput)
                val increment = port.call(device, Win32D3D12Swapchain.SLOT_GET_DESCRIPTOR_INCREMENT_SIZE, "i", RTV)
                check(increment > 0) { "D3D12 returned an invalid RTV descriptor increment" }
                val descriptorHandleOutput = arena.allocate(ValueLayout.JAVA_LONG)
                // The native descriptor-heap ABI returns this handle through the second argument.
                port.callLong(descriptorHeap, Win32D3D12Swapchain.SLOT_GET_CPU_DESCRIPTOR_HANDLE_FOR_HEAP_START,
                    "p", descriptorHandleOutput)
                val descriptorHandle = descriptorHandleOutput.get(ValueLayout.JAVA_LONG, 0)
                check(descriptorHandle != 0L) { "D3D12 returned a null CPU descriptor handle" }
                port.callVoid(device, Win32D3D12Swapchain.SLOT_CREATE_RENDER_TARGET_VIEW, "ppl",
                    MemorySegment.ofAddress(backBuffer), MemorySegment.NULL, descriptorHandle)

                val sourceDescription = D3D12_RESOURCE_DESC.allocate(arena)
                writeResourceDescription(sourceDescription, DIMENSION_TEXTURE2D, description.width.toLong(),
                    description.height, description.format, description.sampleCount, description.sampleQuality,
                    layout = 0, flags = 1)
                val placedFootprint = D3D12_PLACED_SUBRESOURCE_FOOTPRINT.allocate(arena)
                val rows = arena.allocate(ValueLayout.JAVA_INT)
                val rowSize = arena.allocate(ValueLayout.JAVA_LONG)
                val totalBytes = arena.allocate(ValueLayout.JAVA_LONG)
                port.callVoid(device, Win32D3D12Swapchain.SLOT_GET_COPYABLE_FOOTPRINTS,
                    "piilpppp", sourceDescription, 0, 1, 0L, placedFootprint, rows, rowSize, totalBytes)
                val allocationSize = totalBytes.get(ValueLayout.JAVA_LONG, 0)
                val sourceRowPitch = placedFootprint.get(ValueLayout.JAVA_INT, ROW_PITCH_OFFSET)
                check(rows.get(ValueLayout.JAVA_INT, 0) == description.height &&
                    rowSize.get(ValueLayout.JAVA_LONG, 0) == rowBytes.toLong() &&
                    sourceRowPitch >= rowBytes && allocationSize in 1L..Int.MAX_VALUE.toLong()) {
                    "D3D12 returned an unsupported readback layout"
                }

                val readbackDescription = D3D12_RESOURCE_DESC.allocate(arena)
                writeResourceDescription(readbackDescription, DIMENSION_BUFFER, allocationSize,
                    height = 1, format = 0, sampleCount = 1, sampleQuality = 0,
                    layout = LAYOUT_ROW_MAJOR, flags = 0)
                val heapProperties = D3D12_HEAP_PROPERTIES.allocate(arena)
                writeInts(heapProperties, D3D12_HEAP_PROPERTIES.layout,
                    "Type" to HEAP_READBACK, "CPUPageProperty" to 0, "MemoryPoolPreference" to 0,
                    "CreationNodeMask" to 1, "VisibleNodeMask" to 1)
                val readbackOutput = arena.allocate(ValueLayout.ADDRESS)
                Win32D3D12Swapchain.checkResult(port.call(device, Win32D3D12Swapchain.SLOT_CREATE_COMMITTED_RESOURCE,
                    "pipippp", heapProperties, 0, readbackDescription, STATE_COPY_DEST, MemorySegment.NULL,
                    Win32TextComAbi.guid(arena, Win32D3D12Swapchain.ID_D3D12_RESOURCE), readbackOutput))
                val readback = owned(readbackOutput)

                val fenceOutput = arena.allocate(ValueLayout.ADDRESS)
                Win32D3D12Swapchain.checkResult(port.call(device, Win32D3D12Swapchain.SLOT_CREATE_FENCE, "lipp",
                    0L, 0, Win32TextComAbi.guid(arena, Win32D3D12Swapchain.ID_D3D12_FENCE), fenceOutput))
                val fence = owned(fenceOutput)
                val event = port.createEvent()
                if (event == 0L) throw Win32D3D12SystemException(port.lastError())
                resources.defer {
                    if (port.closeHandle(event) == 0) throw Win32D3D12SystemException(port.lastError())
                }

                val barrier = D3D12_RESOURCE_BARRIER.allocate(arena)
                fun transition(before: Int, after: Int) {
                    writeTransition(barrier, backBuffer, before, after)
                    port.callVoid(commandList, Win32D3D12Swapchain.SLOT_RESOURCE_BARRIER, "ip", 1, barrier)
                }

                transition(STATE_PRESENT, STATE_RENDER_TARGET)
                val handle = arena.allocate(ValueLayout.JAVA_LONG)
                handle.set(ValueLayout.JAVA_LONG, 0, descriptorHandle)
                port.callVoid(commandList, Win32D3D12Swapchain.SLOT_OM_SET_RENDER_TARGETS, "ipip",
                    1, handle, 0, MemorySegment.NULL)
                val color = arena.allocate(16, 4)
                color.set(ValueLayout.JAVA_FLOAT, 0, clearColor.red)
                color.set(ValueLayout.JAVA_FLOAT, 4, clearColor.green)
                color.set(ValueLayout.JAVA_FLOAT, 8, clearColor.blue)
                color.set(ValueLayout.JAVA_FLOAT, 12, clearColor.alpha)
                port.callVoid(commandList, Win32D3D12Swapchain.SLOT_CLEAR_RENDER_TARGET_VIEW, "lpip",
                    descriptorHandle, color, 0, MemorySegment.NULL)
                transition(STATE_RENDER_TARGET, STATE_COPY_SOURCE)

                val destination = D3D12_TEXTURE_COPY_LOCATION.allocate(arena)
                destination.set(ValueLayout.ADDRESS, 0, MemorySegment.ofAddress(readback))
                destination.set(ValueLayout.JAVA_INT, 8, COPY_PLACED_FOOTPRINT)
                MemorySegment.copy(placedFootprint, 0, destination, COPY_UNION_OFFSET,
                    D3D12_PLACED_SUBRESOURCE_FOOTPRINT.byteSize)
                val source = D3D12_TEXTURE_COPY_LOCATION.allocate(arena)
                source.set(ValueLayout.ADDRESS, 0, MemorySegment.ofAddress(backBuffer))
                source.set(ValueLayout.JAVA_INT, 8, COPY_SUBRESOURCE_INDEX)
                source.set(ValueLayout.JAVA_INT, COPY_UNION_OFFSET, 0)
                port.callVoid(commandList, Win32D3D12Swapchain.SLOT_COPY_TEXTURE_REGION, "piiipiiip",
                    destination, 0, 0, 0, source, 0, 0, 0, MemorySegment.NULL)
                transition(STATE_COPY_SOURCE, STATE_PRESENT)
                Win32D3D12Swapchain.checkResult(port.call(commandList, Win32D3D12Swapchain.SLOT_CLOSE_COMMAND_LIST, ""))

                val commandLists = arena.allocate(ValueLayout.ADDRESS)
                commandLists.set(ValueLayout.ADDRESS, 0, MemorySegment.ofAddress(commandList))
                submitted = true // Conservative: even a downcall failure may happen after native execution.
                port.callVoid(commandQueue, Win32D3D12Swapchain.SLOT_EXECUTE_COMMAND_LISTS, "ip", 1, commandLists)
                Win32D3D12Swapchain.checkResult(port.call(commandQueue, Win32D3D12Swapchain.SLOT_SIGNAL, "pl",
                    MemorySegment.ofAddress(fence), 1L))
                Win32D3D12Swapchain.checkResult(port.call(fence, Win32D3D12Swapchain.SLOT_SET_EVENT_ON_COMPLETION, "lp",
                    1L, MemorySegment.ofAddress(event)))
                val remaining = deadline - System.nanoTime()
                if (remaining <= 0L) throw Win32D3D12TimeoutException(timeoutMillis)
                val waitMillis = (remaining / 1_000_000L).coerceIn(1L, MAX_WAIT_MILLIS)
                val waitResult = port.waitForSingleObject(event, waitMillis)
                if (waitResult == WAIT_TIMEOUT) throw Win32D3D12TimeoutException(timeoutMillis)
                if (waitResult != WAIT_OBJECT_0) throw Win32D3D12WaitException(waitResult, port.lastError())
                check(port.callLong(fence, Win32D3D12Swapchain.SLOT_GET_COMPLETED_VALUE, "") >= 1L) {
                    "D3D12 fence wait completed without the submitted value"
                }
                gpuComplete = true

                val mappedOutput = arena.allocate(ValueLayout.ADDRESS)
                Win32D3D12Swapchain.checkResult(port.call(readback, Win32D3D12Swapchain.SLOT_MAP, "ipp",
                    0, MemorySegment.NULL, mappedOutput))
                val mappedAddress = mappedOutput.get(ValueLayout.ADDRESS, 0).address()
                if (mappedAddress == 0L) throw Win32D3D12Exception(0x80004003.toInt())
                resources.defer {
                    port.callVoid(readback, Win32D3D12Swapchain.SLOT_UNMAP, "ip", 0, MemorySegment.NULL)
                }
                val mapped = MemorySegment.ofAddress(mappedAddress).reinterpret(allocationSize)
                val content = ByteArray(contentSize)
                val target = MemorySegment.ofArray(content)
                val footprintOffset = placedFootprint.get(ValueLayout.JAVA_LONG, 0)
                check(footprintOffset >= 0L) { "D3D12 returned a negative readback offset" }
                for (y in 0 until description.height) {
                    val sourceOffset = Math.addExact(footprintOffset,
                        Math.multiplyExact(y.toLong(), sourceRowPitch.toLong()))
                    check(sourceOffset >= 0L && sourceOffset + rowBytes <= allocationSize) {
                        "D3D12 readback row lies outside the mapped resource"
                    }
                    MemorySegment.copy(mapped, sourceOffset, target, y * rowBytes.toLong(), rowBytes.toLong())
                }
                Win32D3D12Frame(description.width, description.height, sourceRowPitch, content)
            }
        } catch (caught: Throwable) {
            failure = caught
            if (submitted && !gpuComplete) {
                ownerResources.adopt(resources)
                transferred = true
            }
            throw caught
        } finally {
            if (!transferred) {
                try {
                    resources.close()
                } catch (closeFailure: Throwable) {
                    if (failure == null) throw closeFailure else failure.addSuppressed(closeFailure)
                }
            }
        }
    }

    private fun writeResourceDescription(
        segment: MemorySegment,
        dimension: Int,
        width: Long,
        height: Int,
        format: Int,
        sampleCount: Int,
        sampleQuality: Int,
        layout: Int,
        flags: Int,
    ) {
        val layoutInfo = D3D12_RESOURCE_DESC.layout
        segment.set(ValueLayout.JAVA_INT, offset(layoutInfo, "Dimension"), dimension)
        segment.set(ValueLayout.JAVA_LONG, offset(layoutInfo, "Alignment"), 0L)
        segment.set(ValueLayout.JAVA_LONG, offset(layoutInfo, "Width"), width)
        segment.set(ValueLayout.JAVA_INT, offset(layoutInfo, "Height"), height)
        segment.set(ValueLayout.JAVA_SHORT, offset(layoutInfo, "DepthOrArraySize"), 1)
        segment.set(ValueLayout.JAVA_SHORT, offset(layoutInfo, "MipLevels"), 1)
        segment.set(ValueLayout.JAVA_INT, offset(layoutInfo, "Format"), format)
        val sample = offset(layoutInfo, "SampleDesc")
        segment.set(ValueLayout.JAVA_INT, sample, sampleCount)
        segment.set(ValueLayout.JAVA_INT, sample + 4, sampleQuality)
        segment.set(ValueLayout.JAVA_INT, offset(layoutInfo, "Layout"), layout)
        segment.set(ValueLayout.JAVA_INT, offset(layoutInfo, "Flags"), flags)
    }

    private fun writeTransition(segment: MemorySegment, resource: Long, before: Int, after: Int) {
        segment.fill(0)
        segment.set(ValueLayout.JAVA_INT, 0, 0) // D3D12_RESOURCE_BARRIER_TYPE_TRANSITION
        segment.set(ValueLayout.JAVA_INT, 4, 0) // D3D12_RESOURCE_BARRIER_FLAG_NONE
        val transition = BARRIER_TRANSITION_OFFSET
        val layout = D3D12_RESOURCE_TRANSITION_BARRIER.layout
        segment.set(ValueLayout.ADDRESS, transition + offset(layout, "pResource"), MemorySegment.ofAddress(resource))
        segment.set(ValueLayout.JAVA_INT, transition + offset(layout, "Subresource"), 0)
        segment.set(ValueLayout.JAVA_INT, transition + offset(layout, "StateBefore"), before)
        segment.set(ValueLayout.JAVA_INT, transition + offset(layout, "StateAfter"), after)
    }

    private fun writeInts(segment: MemorySegment, layout: MemoryLayout, vararg values: Pair<String, Int>) {
        segment.fill(0)
        values.forEach { (name, value) -> segment.set(ValueLayout.JAVA_INT, offset(layout, name), value) }
    }

    private fun offset(layout: MemoryLayout, name: String): Long =
        layout.byteOffset(MemoryLayout.PathElement.groupElement(name))
}
