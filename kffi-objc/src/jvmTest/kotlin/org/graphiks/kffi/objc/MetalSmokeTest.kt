package org.graphiks.kffi.objc

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Assumptions.assumeTrue
import org.junit.jupiter.api.Test
import java.lang.foreign.MemorySegment

/**
 * Smoke coverage for the generated Metal umbrella surface.
 *
 * The default-device query must stay safe on virtualized CI hosts, where
 * Metal legitimately reports no device; in that case the test skips rather
 * than fails. On hosts with a device, a minimal allocation proves the C
 * entry point resolves through the Metal.framework lookup entry and that
 * the typed `MTLDevice` receiver marshals a downcall correctly.
 */
class MetalSmokeTest {
    @Test
    fun defaultDeviceAllocatesBufferWhenPresent() {
        assumeTrue(System.getProperty("os.name").contains("Mac", ignoreCase = true), "requires macOS")
        val device: MemorySegment = MTLCreateSystemDefaultDevice()
        // Virtualized CI hosts legitimately report no Metal device.
        assumeTrue(device.address() != 0L, "no Metal device on this host")
        val mtl = device.asMTLDevice()
        val buffer = mtl.newBufferWithLength_options(length = 256L, options = MTLResourceOptions(rawValue = 0L))
        // Past the device assumption a nil buffer is never legitimate: it would
        // mean a broken receiver, selector or argument marshalling.
        assertTrue(buffer.address() != 0L, "buffer allocation returned null")
    }

    @Test
    fun typedCommandChainEncodesBlitAndCompletes() {
        assumeTrue(System.getProperty("os.name").contains("Mac", ignoreCase = true), "requires macOS")
        val device = MTLCreateSystemDefaultDevice()
        assumeTrue(device.address() != 0L, "no Metal device on this host")
        ObjCRuntime.autoreleasePool {
            val queue = device.asMTLDevice().newCommandQueue()
            assumeTrue(queue.address() != 0L, "command queue unavailable")
            val commandBuffer = queue.asMTLCommandQueue().commandBuffer().asMTLCommandBuffer()
            val encoder = commandBuffer.blitCommandEncoder() ?: throw AssertionError("blitCommandEncoder returned null")
            encoder.endEncoding()
            commandBuffer.commit()
            commandBuffer.waitUntilCompleted()
            assertTrue(
                commandBuffer.status() == MTLCommandBufferStatus.MTLCommandBufferStatusCompleted,
                "command buffer did not complete: ${commandBuffer.status().rawValue}",
            )
        }
    }

    @Test
    fun typedResourceChainAllocatesTextureThroughBuffer() {
        assumeTrue(System.getProperty("os.name").contains("Mac", ignoreCase = true), "requires macOS")
        val device = MTLCreateSystemDefaultDevice()
        assumeTrue(device.address() != 0L, "no Metal device on this host")
        ObjCRuntime.autoreleasePool {
            val mtlDevice = device.asMTLDevice()
            val buffer = mtlDevice
                .newBufferWithLength_options(length = 256L, options = MTLResourceOptions(rawValue = 0L))
                .asMTLBuffer()
            // MTLBuffer inherits MTLResource -> MTLAllocation: the chained receiver must
            // expose the declaring protocol's members, here the buffer length.
            assertTrue(buffer.length() == 256L, "typed buffer length mismatch")
            val descriptor = MTLTextureDescriptor
                .texture2DDescriptorWithPixelFormat_width_height_mipmapped(
                    pixelFormat = MTLPixelFormat.MTLPixelFormatBGRA8Unorm,
                    width = 4L,
                    height = 4L,
                    mipmapped = false,
                )
            val texture = buffer
                .newTextureWithDescriptor_offset_bytesPerRow(descriptor = descriptor, offset = 0L, bytesPerRow = 64L)
                .asMTLTexture()
            assertTrue(texture.width() == 4L, "typed texture width mismatch")
            assertTrue(texture.height() == 4L, "typed texture height mismatch")
        }
    }
}
