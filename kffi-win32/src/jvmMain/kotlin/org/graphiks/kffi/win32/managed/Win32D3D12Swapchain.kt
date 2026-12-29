package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.win32.generated.CreateDXGIFactory1
import org.graphiks.kffi.win32.generated.D3D12CreateDevice
import org.graphiks.kffi.win32.generated.D3D12_COMMAND_QUEUE_DESC
import org.graphiks.kffi.win32.generated.D3D_FEATURE_LEVEL
import org.graphiks.kffi.win32.generated.DXGI_SAMPLE_DESC
import org.graphiks.kffi.win32.generated.DXGI_SWAP_CHAIN_DESC1
import org.graphiks.kffi.win32.generated.init

/** Typed D3D12/DXGI failure; numeric HRESULT only. */
public class Win32D3D12Exception(public val hresult: Int) :
    RuntimeException("Win32 D3D12 failure 0x" + hresult.toUInt().toString(16))

/** One detached readback of the current DXGI swapchain description. */
public data class Win32D3D12SwapchainDescription(
    public val width: Int,
    public val height: Int,
    public val format: Int,
    public val stereo: Boolean,
    public val sampleCount: Int,
    public val sampleQuality: Int,
    public val bufferUsage: Int,
    public val bufferCount: Int,
    public val scaling: Int,
    public val swapEffect: Int,
    public val alphaMode: Int,
    public val flags: Int,
)

/** Native D3D12/DXGI frontier. COM slots are pinned from the Windows SDK headers. */
internal interface Win32D3D12NativePort {
    fun createDevice(iid: MemorySegment, output: MemorySegment): Int
    fun createCommandQueue(device: Long, description: MemorySegment, iid: MemorySegment, output: MemorySegment): Int
    fun createFactory(iid: MemorySegment, output: MemorySegment): Int
    fun createSwapchain(
        factory: Long,
        commandQueue: Long,
        hwnd: Long,
        description: MemorySegment,
        output: MemorySegment,
    ): Int

    fun readDescription(swapchain: Long, output: MemorySegment): Int
    fun resizeBuffers(swapchain: Long, bufferCount: Int, width: Int, height: Int, format: Int, flags: Int): Int
    fun present(swapchain: Long, syncInterval: Int, flags: Int): Int
    fun release(address: Long)
}

/** Generated exports and SDK-pinned COM calls used in production. */
internal object Win32D3D12GeneratedPort : Win32D3D12NativePort {
    @Suppress("unused") private val loaded = init()

    override fun createDevice(iid: MemorySegment, output: MemorySegment): Int =
        D3D12CreateDevice(MemorySegment.NULL, D3D_FEATURE_LEVEL.D3D_FEATURE_LEVEL_11_0, iid, output)

    override fun createCommandQueue(
        device: Long,
        description: MemorySegment,
        iid: MemorySegment,
        output: MemorySegment,
    ): Int = Win32TextComAbi.call(device, Win32D3D12Swapchain.SLOT_CREATE_COMMAND_QUEUE, "ppp",
        description, iid, output)

    override fun createFactory(iid: MemorySegment, output: MemorySegment): Int = CreateDXGIFactory1(iid, output)

    override fun createSwapchain(
        factory: Long,
        commandQueue: Long,
        hwnd: Long,
        description: MemorySegment,
        output: MemorySegment,
    ): Int = Win32TextComAbi.call(
        factory,
        Win32D3D12Swapchain.SLOT_CREATE_SWAPCHAIN_FOR_HWND,
        "pppppp",
        MemorySegment.ofAddress(commandQueue),
        MemorySegment.ofAddress(hwnd),
        description,
        MemorySegment.NULL, // Creation is windowed; fullscreen state changes require an explicit call.
        MemorySegment.NULL,
        output,
    )

    override fun readDescription(swapchain: Long, output: MemorySegment): Int =
        Win32TextComAbi.call(swapchain, Win32D3D12Swapchain.SLOT_GET_DESC1, "p", output)

    override fun resizeBuffers(
        swapchain: Long,
        bufferCount: Int,
        width: Int,
        height: Int,
        format: Int,
        flags: Int,
    ): Int = Win32TextComAbi.call(swapchain, Win32D3D12Swapchain.SLOT_RESIZE_BUFFERS, "iiiii",
        bufferCount, width, height, format, flags)

    override fun present(swapchain: Long, syncInterval: Int, flags: Int): Int =
        Win32TextComAbi.call(swapchain, Win32D3D12Swapchain.SLOT_PRESENT, "ii", syncInterval, flags)

    override fun release(address: Long) = Win32TextComAbi.release(address)
}

/**
 * One owner-thread D3D12 device, direct command queue and windowed HWND swapchain.
 *
 * Creation and resize certify the native `GetDesc1` readback. Creation passes no
 * fullscreen description and remains windowed; only an explicit [setFullscreen] call
 * can request a state change. Addresses are borrowed and become invalid after [close]. Resources
 * are released in reverse acquisition order: swapchain, factory, queue, device.
 */
public class Win32D3D12Swapchain private constructor(
    private val resources: Win32ComResources,
    private val port: Win32D3D12NativePort,
    public val deviceAddress: Long,
    public val commandQueueAddress: Long,
    public val swapchainAddress: Long,
) : AutoCloseable {
    private val thread = Thread.currentThread()
    public var isClosed: Boolean = false
        private set

    /** Returns a fresh detached `GetDesc1` readback. */
    public fun description(): Win32D3D12SwapchainDescription {
        checkOpen()
        return readDescription(port, swapchainAddress)
    }

    /** Preserves buffer count and format, then certifies the requested extent. */
    public fun resize(width: Int, height: Int): Win32D3D12SwapchainDescription {
        checkOpen()
        require(width > 0 && height > 0) { "swapchain extent must be positive" }
        checkResult(port.resizeBuffers(swapchainAddress, 0, width, height, FORMAT_UNKNOWN, 0))
        return description().also { actual ->
            check(actual.width == width && actual.height == height) {
                "swapchain resize readback mismatch: expected ${width}x$height, got ${actual.width}x${actual.height}"
            }
        }
    }

    /** Presents without changing fullscreen state and returns the native HRESULT/status. */
    public fun present(syncInterval: Int = 1, flags: Int = 0): Int {
        checkOpen()
        require(syncInterval >= 0 && flags >= 0) { "present arguments must be unsigned" }
        val result = port.present(swapchainAddress, syncInterval, flags)
        checkResult(result)
        return result
    }

    /** Clears the current back buffer and returns a detached RGBA8 readback. */
    public fun readClearedFrame(
        clearColor: Win32D3D12ClearColor,
        timeoutMillis: Long = 5_000L,
    ): Win32D3D12Frame {
        checkOpen()
        return Win32D3D12Readback.read(resources, Win32D3D12ReadbackGeneratedPort,
            deviceAddress, commandQueueAddress, swapchainAddress, description(), clearColor, timeoutMillis)
    }

    internal fun readClearedFrameForTesting(
        clearColor: Win32D3D12ClearColor,
        timeoutMillis: Long,
        port: Win32D3D12ReadbackNativePort,
    ): Win32D3D12Frame {
        checkOpen()
        return Win32D3D12Readback.read(resources, port, deviceAddress, commandQueueAddress,
            swapchainAddress, description(), clearColor, timeoutMillis)
    }

    /** Reads fullscreen state without acquiring a target-output reference. */
    public fun fullscreenState(): Boolean {
        checkOpen()
        return Win32DxgiSwapchainState.fullscreenState(Win32DxgiGeneratedPort, swapchainAddress)
    }

    /** Explicitly requests a fullscreen transition, optionally on a target output. */
    public fun setFullscreen(enabled: Boolean, targetOutput: Win32DxgiOutput? = null) {
        checkOpen()
        targetOutput?.checkOpen()
        Win32DxgiSwapchainState.setFullscreen(Win32DxgiGeneratedPort, swapchainAddress,
            enabled, targetOutput?.address ?: 0L)
    }

    /** Acquires the output containing this swapchain's HWND. */
    public fun containingOutput(): Win32DxgiOutput {
        checkOpen()
        return Win32DxgiSwapchainState.containingOutput(Win32DxgiGeneratedPort, swapchainAddress)
    }

    internal fun fullscreenStateForTesting(port: Win32DxgiNativePort): Boolean {
        checkOpen()
        return Win32DxgiSwapchainState.fullscreenState(port, swapchainAddress)
    }

    internal fun setFullscreenForTesting(enabled: Boolean, targetOutput: Long, port: Win32DxgiNativePort) {
        checkOpen()
        Win32DxgiSwapchainState.setFullscreen(port, swapchainAddress, enabled, targetOutput)
    }

    internal fun containingOutputForTesting(port: Win32DxgiNativePort): Win32DxgiOutput {
        checkOpen()
        return Win32DxgiSwapchainState.containingOutput(port, swapchainAddress)
    }

    override fun close() {
        checkThread()
        if (isClosed) return
        isClosed = true
        resources.close()
    }

    private fun checkOpen() {
        checkThread()
        check(!isClosed) { "the D3D12 swapchain owner is closed" }
    }

    private fun checkThread() {
        check(thread === Thread.currentThread()) { "D3D12 swapchain calls are confined to their owner thread" }
    }

    public companion object {
        internal const val SLOT_CREATE_COMMAND_QUEUE: Int = 8
        internal const val SLOT_CREATE_SWAPCHAIN_FOR_HWND: Int = 15
        internal const val SLOT_PRESENT: Int = 8
        internal const val SLOT_RESIZE_BUFFERS: Int = 13
        internal const val SLOT_GET_DESC1: Int = 18
        internal const val SLOT_GET_BUFFER: Int = 9
        internal const val SLOT_GET_CURRENT_BACK_BUFFER_INDEX: Int = 36
        internal const val SLOT_CREATE_COMMAND_ALLOCATOR: Int = 9
        internal const val SLOT_CREATE_COMMAND_LIST: Int = 12
        internal const val SLOT_CREATE_DESCRIPTOR_HEAP: Int = 14
        internal const val SLOT_GET_DESCRIPTOR_INCREMENT_SIZE: Int = 15
        internal const val SLOT_CREATE_RENDER_TARGET_VIEW: Int = 20
        internal const val SLOT_CREATE_COMMITTED_RESOURCE: Int = 27
        internal const val SLOT_CREATE_FENCE: Int = 36
        internal const val SLOT_GET_COPYABLE_FOOTPRINTS: Int = 38
        internal const val SLOT_GET_CPU_DESCRIPTOR_HANDLE_FOR_HEAP_START: Int = 9
        internal const val SLOT_COPY_TEXTURE_REGION: Int = 16
        internal const val SLOT_RESOURCE_BARRIER: Int = 26
        internal const val SLOT_OM_SET_RENDER_TARGETS: Int = 46
        internal const val SLOT_CLEAR_RENDER_TARGET_VIEW: Int = 48
        internal const val SLOT_CLOSE_COMMAND_LIST: Int = 9
        internal const val SLOT_EXECUTE_COMMAND_LISTS: Int = 10
        internal const val SLOT_SIGNAL: Int = 14
        internal const val SLOT_GET_COMPLETED_VALUE: Int = 8
        internal const val SLOT_SET_EVENT_ON_COMPLETION: Int = 9
        internal const val SLOT_MAP: Int = 8
        internal const val SLOT_UNMAP: Int = 9

        internal const val ID_D3D12_DEVICE: String = "189819f1-1db6-4b57-be54-1821339b85f7"
        internal const val ID_D3D12_COMMAND_QUEUE: String = "0ec870a6-5d7e-4c22-8cfc-5baae07616ed"
        internal const val ID_D3D12_COMMAND_ALLOCATOR: String = "6102dee4-af59-4b09-b999-b44d73f09b24"
        internal const val ID_D3D12_GRAPHICS_COMMAND_LIST: String = "5b160d0f-ac1b-4185-8ba8-b3ae42a5a455"
        internal const val ID_D3D12_DESCRIPTOR_HEAP: String = "8efb471d-616c-4f49-90f7-127bb763fa51"
        internal const val ID_D3D12_RESOURCE: String = "696442be-a72e-4059-bc79-5b5c98040fad"
        internal const val ID_D3D12_FENCE: String = "0a753dcf-c4d8-4b91-adf6-be5a60d95a76"
        internal const val ID_DXGI_FACTORY2: String = "50c83a1c-e072-4c48-87b0-3630fa36a6d0"
        internal const val ID_DXGI_SWAPCHAIN3: String = "94d99bdb-f1f8-4ab0-b236-7da0170edab1"

        internal const val FORMAT_UNKNOWN: Int = 0
        internal const val FORMAT_RGBA8_UNORM: Int = 28
        internal const val USAGE_RENDER_TARGET_OUTPUT: Int = 0x20
        internal const val SWAP_EFFECT_FLIP_DISCARD: Int = 4
        internal const val ALPHA_MODE_IGNORE: Int = 3
        internal const val BUFFER_COUNT: Int = 2

        private val FORMAT_OFFSET = DXGI_SWAP_CHAIN_DESC1.layout.byteOffset(
            MemoryLayout.PathElement.groupElement("Format"),
        )
        private val SCALING_OFFSET = DXGI_SWAP_CHAIN_DESC1.layout.byteOffset(
            MemoryLayout.PathElement.groupElement("Scaling"),
        )
        private val SWAP_EFFECT_OFFSET = DXGI_SWAP_CHAIN_DESC1.layout.byteOffset(
            MemoryLayout.PathElement.groupElement("SwapEffect"),
        )
        private val ALPHA_MODE_OFFSET = DXGI_SWAP_CHAIN_DESC1.layout.byteOffset(
            MemoryLayout.PathElement.groupElement("AlphaMode"),
        )

        /** Opens a windowed swapchain on a live caller-owned HWND. */
        @JvmStatic
        public fun open(hwnd: Long, width: Int, height: Int): Win32D3D12Swapchain {
            check(Win32ControlWindow.isSupported()) { "D3D12 swapchains require Windows" }
            return openInternal(hwnd, width, height, Win32D3D12GeneratedPort)
        }

        internal fun openForTesting(
            hwnd: Long,
            width: Int,
            height: Int,
            port: Win32D3D12NativePort,
        ): Win32D3D12Swapchain = openInternal(hwnd, width, height, port)

        private fun openInternal(
            hwnd: Long,
            width: Int,
            height: Int,
            port: Win32D3D12NativePort,
        ): Win32D3D12Swapchain {
            require(hwnd != 0L) { "hwnd must be non-zero" }
            require(width > 0 && height > 0) { "swapchain extent must be positive" }
            val resources = Win32ComResources()
            try {
                Arena.ofConfined().use { arena ->
                    fun owned(output: MemorySegment): Long {
                        val address = output.get(ValueLayout.ADDRESS, 0).address()
                        if (address == 0L) throw Win32D3D12Exception(0x80004003.toInt())
                        return resources.own(address, port::release)
                    }

                    val deviceOutput = arena.allocate(ValueLayout.ADDRESS)
                    checkResult(port.createDevice(Win32TextComAbi.guid(arena, ID_D3D12_DEVICE), deviceOutput))
                    val device = owned(deviceOutput)

                    val queueDescription = D3D12_COMMAND_QUEUE_DESC.allocate(arena)
                    writeCommandQueueDescription(queueDescription)
                    val queueOutput = arena.allocate(ValueLayout.ADDRESS)
                    checkResult(port.createCommandQueue(device, queueDescription,
                        Win32TextComAbi.guid(arena, ID_D3D12_COMMAND_QUEUE), queueOutput))
                    val commandQueue = owned(queueOutput)

                    val factoryOutput = arena.allocate(ValueLayout.ADDRESS)
                    checkResult(port.createFactory(Win32TextComAbi.guid(arena, ID_DXGI_FACTORY2), factoryOutput))
                    val factory = owned(factoryOutput)

                    val swapchainDescription = DXGI_SWAP_CHAIN_DESC1.allocate(arena)
                    writeSwapchainDescription(swapchainDescription, width, height)
                    val swapchainOutput = arena.allocate(ValueLayout.ADDRESS)
                    checkResult(port.createSwapchain(factory, commandQueue, hwnd, swapchainDescription, swapchainOutput))
                    val swapchain = owned(swapchainOutput)

                    val owner = Win32D3D12Swapchain(resources, port, device, commandQueue, swapchain)
                    val actual = owner.description()
                    check(actual.width == width && actual.height == height &&
                        actual.format == FORMAT_RGBA8_UNORM && actual.bufferCount == BUFFER_COUNT) {
                        "swapchain creation readback mismatch: $actual"
                    }
                    return owner
                }
            } catch (failure: Throwable) {
                try {
                    resources.close()
                } catch (closeFailure: Throwable) {
                    failure.addSuppressed(closeFailure)
                }
                throw failure
            }
        }

        internal fun checkResult(result: Int) {
            if (result < 0) throw Win32D3D12Exception(result)
        }

        internal fun readDescription(
            port: Win32D3D12NativePort,
            swapchain: Long,
        ): Win32D3D12SwapchainDescription = Arena.ofConfined().use { arena ->
            val segment = DXGI_SWAP_CHAIN_DESC1.allocate(arena)
            checkResult(port.readDescription(swapchain, segment))
            copyDescription(segment)
        }

        private fun writeCommandQueueDescription(segment: MemorySegment) {
            val layout = D3D12_COMMAND_QUEUE_DESC.layout
            segment.set(ValueLayout.JAVA_INT, layout.byteOffset(MemoryLayout.PathElement.groupElement("Type")), 0)
            segment.set(ValueLayout.JAVA_INT, layout.byteOffset(MemoryLayout.PathElement.groupElement("Priority")), 0)
            segment.set(ValueLayout.JAVA_INT, layout.byteOffset(MemoryLayout.PathElement.groupElement("Flags")), 0)
            segment.set(ValueLayout.JAVA_INT, layout.byteOffset(MemoryLayout.PathElement.groupElement("NodeMask")), 0)
        }

        private fun writeSwapchainDescription(segment: MemorySegment, width: Int, height: Int) {
            val accessor = DXGI_SWAP_CHAIN_DESC1()
            accessor.Width(segment, width)
            accessor.Height(segment, height)
            segment.set(ValueLayout.JAVA_INT, FORMAT_OFFSET, FORMAT_RGBA8_UNORM)
            accessor.Stereo(segment, 0)
            val sample = accessor.SampleDesc(segment)
            DXGI_SAMPLE_DESC().Count(sample, 1)
            DXGI_SAMPLE_DESC().Quality(sample, 0)
            accessor.BufferUsage(segment, USAGE_RENDER_TARGET_OUTPUT)
            accessor.BufferCount(segment, BUFFER_COUNT)
            segment.set(ValueLayout.JAVA_INT, SCALING_OFFSET, 0) // DXGI_SCALING_STRETCH
            segment.set(ValueLayout.JAVA_INT, SWAP_EFFECT_OFFSET, SWAP_EFFECT_FLIP_DISCARD)
            segment.set(ValueLayout.JAVA_INT, ALPHA_MODE_OFFSET, ALPHA_MODE_IGNORE)
            accessor.Flags(segment, 0)
        }

        private fun copyDescription(segment: MemorySegment): Win32D3D12SwapchainDescription {
            val accessor = DXGI_SWAP_CHAIN_DESC1()
            val sample = accessor.SampleDesc(segment)
            val sampleAccessor = DXGI_SAMPLE_DESC()
            return Win32D3D12SwapchainDescription(
                width = accessor.Width(segment),
                height = accessor.Height(segment),
                format = segment.get(ValueLayout.JAVA_INT, FORMAT_OFFSET),
                stereo = accessor.Stereo(segment) != 0,
                sampleCount = sampleAccessor.Count(sample),
                sampleQuality = sampleAccessor.Quality(sample),
                bufferUsage = accessor.BufferUsage(segment),
                bufferCount = accessor.BufferCount(segment),
                scaling = segment.get(ValueLayout.JAVA_INT, SCALING_OFFSET),
                swapEffect = segment.get(ValueLayout.JAVA_INT, SWAP_EFFECT_OFFSET),
                alphaMode = segment.get(ValueLayout.JAVA_INT, ALPHA_MODE_OFFSET),
                flags = accessor.Flags(segment),
            )
        }
    }
}
