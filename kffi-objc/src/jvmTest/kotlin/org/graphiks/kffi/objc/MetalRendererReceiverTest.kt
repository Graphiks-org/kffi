package org.graphiks.kffi.objc

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.objc.managed.allocate
import org.graphiks.kffi.objc.managed.release
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.Test

/** Native coverage for the Metal renderer protocol receivers and their inherited surfaces. */
class MetalRendererReceiverTest {
    @Test
    fun functionReceiverReadsNameAndType() = withMetalFixture { fixture ->
        val function = fixture.function(fixture.library(), "kffiKernel").asMTLFunction()

        assertEquals("kffiKernel", ObjCRuntime.toJavaString(function.name()))
        assertEquals(MTLFunctionType.MTLFunctionTypeKernel, function.functionType())
        assertEquals(fixture.devicePointer.address(), function.device().address())
    }

    @Test
    fun unknownFunctionNameReturnsNull() = withMetalFixture { fixture ->
        val library = fixture.library()
        Arena.ofConfined().use { arena ->
            val missing = library.asMTLLibrary()
                .newFunctionWithName(ObjCRuntime.newNSString(arena, "kffiFunctionThatDoesNotExist"))
            assertNull(missing, "unknown function name must map native NULL to null")
        }
    }

    @Test
    fun typedFunctionReturnReadsNameAndType() = withMetalFixture { fixture ->
        val library = fixture.library()
        Arena.ofConfined().use { arena ->
            val function = library.asMTLLibrary()
                .newFunctionWithName(ObjCRuntime.newNSString(arena, "kffiKernel"))
                ?: throw AssertionError("known function name must return a typed adapter")
            fixture.own(function.asMemorySegment(), "newFunctionWithName(kffiKernel)")
            assertEquals("kffiKernel", ObjCRuntime.toJavaString(function.name()))
            assertEquals(MTLFunctionType.MTLFunctionTypeKernel, function.functionType())
            assertEquals(fixture.devicePointer.address(), function.device().address())
        }
    }

    @Test
    fun renderPipelineReceiverReadsStateAndAllocation() = withMetalFixture { fixture ->
        val library = fixture.library()
        val vertex = fixture.function(library, "kffiVertex")
        val fragment = fixture.function(library, "kffiFragment")
        val descriptor = MTLRenderPipelineDescriptor(fixture.newInitialized("MTLRenderPipelineDescriptor"))
        descriptor.setVertexFunction(vertex)
        descriptor.setFragmentFunction(fragment)
        val attachments = MTLRenderPipelineColorAttachmentDescriptorArray(descriptor.colorAttachments())
        val colorAttachment = MTLRenderPipelineColorAttachmentDescriptor(
            attachments.objectAtIndexedSubscript(0L),
        )
        colorAttachment.setPixelFormat(MTLPixelFormat.MTLPixelFormatBGRA8Unorm)

        val pipeline = fixture.renderPipeline(descriptor.ptr).asMTLRenderPipelineState()

        assertFalse(pipeline.threadgroupSizeMatchesTileSize())
        assertEquals(fixture.devicePointer.address(), pipeline.device().address())
        fixture.assertAllocationSize(pipeline)
    }

    @Test
    fun computePipelineReceiverReadsLimitsAndAllocation() = withMetalFixture { fixture ->
        val kernel = fixture.function(fixture.library(), "kffiKernel")

        val pipeline = fixture.computePipeline(kernel).asMTLComputePipelineState()

        assertTrue(pipeline.maxTotalThreadsPerThreadgroup() > 0L)
        assertTrue(pipeline.threadExecutionWidth() > 0L)
        assertEquals(fixture.devicePointer.address(), pipeline.device().address())
        fixture.assertAllocationSize(pipeline)
    }

    @Test
    fun depthStencilReceiverReadsDevice() = withMetalFixture { fixture ->
        val descriptor = MTLDepthStencilDescriptor(fixture.newInitialized("MTLDepthStencilDescriptor"))
        val state = fixture.device.newDepthStencilStateWithDescriptor(descriptor.ptr)
            ?: throw AssertionError("newDepthStencilStateWithDescriptor returned null")
        fixture.own(state.asMemorySegment(), "newDepthStencilStateWithDescriptor")

        assertEquals(fixture.devicePointer.address(), state.device().address())
    }

    @Test
    fun samplerReceiverReadsDevice() = withMetalFixture { fixture ->
        val descriptor = MTLSamplerDescriptor(fixture.newInitialized("MTLSamplerDescriptor"))
        val state = fixture.device.newSamplerStateWithDescriptor(descriptor.ptr)
            ?: throw AssertionError("newSamplerStateWithDescriptor returned null")
        fixture.own(state.asMemorySegment(), "newSamplerStateWithDescriptor")

        assertEquals(fixture.devicePointer.address(), state.device().address())
    }

    @Test
    fun computeEncoderReceiverEncodesAndCompletes() = withMetalFixture { fixture ->
        val kernel = fixture.function(fixture.library(), "kffiKernel")
        val pipeline = fixture.computePipeline(kernel)
        val buffer = fixture.bufferWithFloats(0.0f, 0.0f, 0.0f, 0.0f)
        val commandBuffer = fixture.commandBuffer(fixture.commandQueue())
        val encoder = commandBuffer.computeCommandEncoder() ?: throw AssertionError("computeCommandEncoder returned null")

        encoder.setComputePipelineState(pipeline)
        encoder.setBuffer_offset_atIndex(buffer, 0L, 0L)
        encoder.dispatchThreads_threadsPerThreadgroup(
            threadsPerGrid = MTLSize(4L, 1L, 1L),
            threadsPerThreadgroup = MTLSize(1L, 1L, 1L),
        )
        assertEquals(fixture.devicePointer.address(), encoder.device().address())
        encoder.endEncoding()
        fixture.complete(commandBuffer)

        val contents = buffer.asMTLBuffer().contents().reinterpret(4L * Float.SIZE_BYTES)
        for (index in 0L until 4L) {
            assertEquals(1.0f, contents.get(ValueLayout.JAVA_FLOAT, index * Float.SIZE_BYTES), 0.0f)
        }
    }

    @Test
    fun blitEncoderReceiverFillsBufferAndCompletes() = withMetalFixture { fixture ->
        val buffer = fixture.buffer(16L)
        val commandBuffer = fixture.commandBuffer(fixture.commandQueue())
        val encoder = commandBuffer.blitCommandEncoder() ?: throw AssertionError("blitCommandEncoder returned null")
        val expected = 0x5a.toByte()

        encoder.fillBuffer_range_value(buffer, NSRange(0L, 16L), expected)
        assertEquals(fixture.devicePointer.address(), encoder.device().address())
        encoder.endEncoding()
        fixture.complete(commandBuffer)

        val contents = buffer.asMTLBuffer().contents().reinterpret(16L)
        for (index in 0L until 16L) {
            assertEquals(expected, contents.get(ValueLayout.JAVA_BYTE, index))
        }
    }

    @Test
    fun parallelRenderEncoderReceiverEndsChildAndParent() = withMetalFixture { fixture ->
        val textureDescriptor = MTLTextureDescriptor(
            MTLTextureDescriptor.texture2DDescriptorWithPixelFormat_width_height_mipmapped(
                pixelFormat = MTLPixelFormat.MTLPixelFormatBGRA8Unorm,
                width = 4L,
                height = 4L,
                mipmapped = false,
            ),
        )
        textureDescriptor.setUsage(MTLTextureUsage.MTLTextureUsageRenderTarget)
        val texture = fixture.own(
            fixture.device.newTextureWithDescriptor(textureDescriptor.ptr),
            "newTextureWithDescriptor",
        )
        val renderPass = MTLRenderPassDescriptor(MTLRenderPassDescriptor.renderPassDescriptor())
        val attachments = MTLRenderPassColorAttachmentDescriptorArray(renderPass.colorAttachments())
        val colorAttachment = MTLRenderPassColorAttachmentDescriptor(
            attachments.objectAtIndexedSubscript(0L),
        )
        colorAttachment.setTexture(texture)
        colorAttachment.setLoadAction(MTLLoadAction.MTLLoadActionDontCare)
        colorAttachment.setStoreAction(MTLStoreAction.MTLStoreActionDontCare)
        val commandBuffer = fixture.commandBuffer(fixture.commandQueue())
        val parallel = commandBuffer.parallelRenderCommandEncoderWithDescriptor(renderPass.ptr)
            ?: throw AssertionError("parallelRenderCommandEncoderWithDescriptor returned null")

        parallel.setColorStoreAction_atIndex(MTLStoreAction.MTLStoreActionDontCare, 0L)
        assertEquals(fixture.devicePointer.address(), parallel.device().address())
        val child = parallel.renderCommandEncoder().asMTLRenderCommandEncoder()
        child.endEncoding()
        parallel.endEncoding()
        fixture.complete(commandBuffer)
    }

    private fun withMetalFixture(block: (MetalFixture) -> Unit) {
        assumeTrue(
            System.getProperty("os.name").orEmpty().contains("Mac", ignoreCase = true),
            "requires macOS",
        )
        val device = MTLCreateSystemDefaultDevice()
        assumeTrue(device.address() != 0L, "no Metal device on this host")
        MetalFixture(device).use { fixture ->
            ObjCRuntime.autoreleasePool { block(fixture) }
        }
    }

    private class MetalFixture(devicePointer: MemorySegment) : AutoCloseable {
        val devicePointer: MemorySegment = devicePointer
        val device: MTLDevice = devicePointer.asMTLDevice()
        private val owned = mutableListOf(devicePointer)

        fun own(pointer: MemorySegment, label: String, error: MemorySegment? = null): MemorySegment {
            if (pointer == MemorySegment.NULL) {
                val detail = error?.let { slot ->
                    val nsError = slot.get(ValueLayout.ADDRESS, 0L)
                    if (nsError == MemorySegment.NULL) {
                        "no NSError"
                    } else {
                        NSError(nsError).localizedDescriptionAsString()
                    }
                } ?: "no NSError slot"
                throw AssertionError("$label returned NULL: $detail")
            }
            owned += pointer
            return pointer
        }

        fun newInitialized(className: String): MemorySegment {
            val allocated = ObjCRuntime.allocate(className)
            val initialized = try {
                ObjCRuntime.msgSend(ValueLayout.ADDRESS, allocated, ObjCRuntime.sel("init")) as MemorySegment
            } catch (failure: Throwable) {
                ObjCRuntime.release(allocated)
                throw failure
            }
            if (initialized == MemorySegment.NULL) {
                // Init-family methods consume the allocated receiver even when initialization fails.
                throw AssertionError("$className init returned NULL")
            }
            owned += initialized
            return initialized
        }

        fun library(): MemorySegment = Arena.ofConfined().use { arena ->
            val error = errorSlot(arena)
            own(
                device.newLibraryWithSource_options_error(
                    source = ObjCRuntime.newNSString(arena, MSL_SOURCE),
                    options = MemorySegment.NULL,
                    error = error,
                ),
                "newLibraryWithSource",
                error,
            )
        }

        fun function(library: MemorySegment, name: String): MemorySegment = Arena.ofConfined().use { arena ->
            val function = library.asMTLLibrary().newFunctionWithName(ObjCRuntime.newNSString(arena, name))
            own(function?.asMemorySegment() ?: MemorySegment.NULL, "newFunctionWithName($name)")
        }

        fun renderPipeline(descriptor: MemorySegment): MemorySegment = Arena.ofConfined().use { arena ->
            val error = errorSlot(arena)
            val pipeline = device.newRenderPipelineStateWithDescriptor_error(descriptor, error)
            own(pipeline?.asMemorySegment() ?: MemorySegment.NULL, "newRenderPipelineStateWithDescriptor", error)
        }

        fun computePipeline(function: MemorySegment): MemorySegment = Arena.ofConfined().use { arena ->
            val error = errorSlot(arena)
            val pipeline = device.newComputePipelineStateWithFunction_error(function, error)
            own(pipeline?.asMemorySegment() ?: MemorySegment.NULL, "newComputePipelineStateWithFunction", error)
        }

        fun buffer(length: Long): MemorySegment = own(
            device.newBufferWithLength_options(
                length = length,
                options = MTLResourceOptions.MTLResourceStorageModeShared,
            ),
            "newBufferWithLength",
        )

        fun bufferWithFloats(vararg values: Float): MemorySegment = Arena.ofConfined().use { arena ->
            val bytes = arena.allocate(ValueLayout.JAVA_FLOAT, values.size.toLong())
            values.forEachIndexed { index, value ->
                bytes.set(ValueLayout.JAVA_FLOAT, index.toLong() * Float.SIZE_BYTES, value)
            }
            own(
                device.newBufferWithBytes_length_options(
                    pointer = bytes,
                    length = values.size.toLong() * Float.SIZE_BYTES,
                    options = MTLResourceOptions.MTLResourceStorageModeShared,
                ),
                "newBufferWithBytes",
            )
        }

        fun commandQueue(): MemorySegment = own(device.newCommandQueue(), "newCommandQueue")

        fun commandBuffer(queue: MemorySegment): MTLCommandBuffer {
            val commandBuffer = queue.asMTLCommandQueue().commandBuffer()
            check(commandBuffer != MemorySegment.NULL) { "commandBuffer returned NULL" }
            return commandBuffer.asMTLCommandBuffer()
        }

        fun complete(commandBuffer: MTLCommandBuffer) {
            commandBuffer.commit()
            commandBuffer.waitUntilCompleted()
            assertTrue(
                commandBuffer.status() == MTLCommandBufferStatus.MTLCommandBufferStatusCompleted,
                "command buffer did not complete: ${commandBuffer.status().rawValue}",
            )
        }

        fun assertAllocationSize(allocation: MTLAllocation) {
            val supportsAllocatedSize = NSProcessInfo(NSProcessInfo.processInfo())
                .isOperatingSystemAtLeastVersion(NSOperatingSystemVersion(15L, 0L, 0L))
            if (supportsAllocatedSize) {
                // Pipeline allocation sizes are driver-dependent and may be zero.
                // This is an inherited-selector smoke check, not a footprint assertion.
                val allocatedSize = allocation.allocatedSize()
                assertTrue(allocatedSize >= 0L, "allocatedSize returned a negative value: $allocatedSize")
            }
        }

        override fun close() {
            owned.asReversed().forEach(ObjCRuntime::release)
        }

        private fun errorSlot(arena: Arena): MemorySegment = arena.allocate(ValueLayout.ADDRESS).also {
            it.set(ValueLayout.ADDRESS, 0L, MemorySegment.NULL)
        }
    }

    private companion object {
        val MSL_SOURCE = """
            #include <metal_stdlib>
            using namespace metal;

            struct KffiVertexOut {
                float4 position [[position]];
            };

            vertex KffiVertexOut kffiVertex() {
                KffiVertexOut out;
                out.position = float4(0.0, 0.0, 0.0, 1.0);
                return out;
            }

            struct KffiFragmentOut {
                float4 color [[color(0)]];
            };

            fragment KffiFragmentOut kffiFragment() {
                KffiFragmentOut out;
                out.color = float4(1.0, 0.0, 0.0, 1.0);
                return out;
            }

            kernel void kffiKernel(
                device float *values [[buffer(0)]],
                uint id [[thread_position_in_grid]]
            ) {
                values[id] += 1.0f;
            }
        """.trimIndent()
    }
}
