@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: MTLBlitCommandEncoder
 * Inherits protocols: MTLCommandEncoder
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
interface MTLBlitCommandEncoder : MTLCommandEncoder {
    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Managed storage has no effect on Apple Silicon, use Shared storage instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Managed storage has no effect on Apple Silicon, use Shared storage instead")
    fun synchronizeResource(resource: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Managed storage has no effect on Apple Silicon, use Shared storage instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Managed storage has no effect on Apple Silicon, use Shared storage instead")
    fun synchronizeTexture_slice_level(texture: MemorySegment, slice: Long, level: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun copyFromTexture_sourceSlice_sourceLevel_sourceOrigin_sourceSize_toTexture_destinationSlice_destinationLevel_destinationOrigin(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, sourceOrigin: MTLOrigin, sourceSize: MTLSize, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, destinationOrigin: MTLOrigin): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun copyFromBuffer_sourceOffset_sourceBytesPerRow_sourceBytesPerImage_sourceSize_toTexture_destinationSlice_destinationLevel_destinationOrigin(sourceBuffer: MemorySegment, sourceOffset: Long, sourceBytesPerRow: Long, sourceBytesPerImage: Long, sourceSize: MTLSize, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, destinationOrigin: MTLOrigin): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun copyFromBuffer_sourceOffset_sourceBytesPerRow_sourceBytesPerImage_sourceSize_toTexture_destinationSlice_destinationLevel_destinationOrigin_options(sourceBuffer: MemorySegment, sourceOffset: Long, sourceBytesPerRow: Long, sourceBytesPerImage: Long, sourceSize: MTLSize, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, destinationOrigin: MTLOrigin, options: MTLBlitOption): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun copyFromTexture_sourceSlice_sourceLevel_sourceOrigin_sourceSize_toBuffer_destinationOffset_destinationBytesPerRow_destinationBytesPerImage(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, sourceOrigin: MTLOrigin, sourceSize: MTLSize, destinationBuffer: MemorySegment, destinationOffset: Long, destinationBytesPerRow: Long, destinationBytesPerImage: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun copyFromTexture_sourceSlice_sourceLevel_sourceOrigin_sourceSize_toBuffer_destinationOffset_destinationBytesPerRow_destinationBytesPerImage_options(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, sourceOrigin: MTLOrigin, sourceSize: MTLSize, destinationBuffer: MemorySegment, destinationOffset: Long, destinationBytesPerRow: Long, destinationBytesPerImage: Long, options: MTLBlitOption): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun generateMipmapsForTexture(texture: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun fillBuffer_range_value(buffer: MemorySegment, range: NSRange, value: Byte): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun copyFromTexture_sourceSlice_sourceLevel_toTexture_destinationSlice_destinationLevel_sliceCount_levelCount(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, sliceCount: Long, levelCount: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun copyFromTexture_toTexture(sourceTexture: MemorySegment, destinationTexture: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun copyFromBuffer_sourceOffset_toBuffer_destinationOffset_size(sourceBuffer: MemorySegment, sourceOffset: Long, destinationBuffer: MemorySegment, destinationOffset: Long, size: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun updateFence(fence: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun waitForFence(fence: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    // @optional
    fun getTextureAccessCounters_region_mipLevel_slice_resetCounters_countersBuffer_countersBufferOffset(texture: MemorySegment, region: MTLRegion, mipLevel: Long, slice: Long, resetCounters: Boolean, countersBuffer: MemorySegment, countersBufferOffset: Long): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'getTextureAccessCounters:region:mipLevel:slice:resetCounters:countersBuffer:countersBufferOffset:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    // @optional
    fun resetTextureAccessCounters_region_mipLevel_slice(texture: MemorySegment, region: MTLRegion, mipLevel: Long, slice: Long): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'resetTextureAccessCounters:region:mipLevel:slice:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun optimizeContentsForGPUAccess(texture: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun optimizeContentsForGPUAccess_slice_level(texture: MemorySegment, slice: Long, level: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun optimizeContentsForCPUAccess(texture: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun optimizeContentsForCPUAccess_slice_level(texture: MemorySegment, slice: Long, level: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun resetCommandsInBuffer_withRange(buffer: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun copyIndirectCommandBuffer_sourceRange_destination_destinationIndex(source: MemorySegment, sourceRange: NSRange, destination: MemorySegment, destinationIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun optimizeIndirectCommandBuffer_withRange(indirectCommandBuffer: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun sampleCountersInBuffer_atSampleIndex_withBarrier(sampleBuffer: MemorySegment, sampleIndex: Long, barrier: Boolean): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun resolveCounters_inRange_destinationBuffer_destinationOffset(sampleBuffer: MemorySegment, range: NSRange, destinationBuffer: MemorySegment, destinationOffset: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromTensor_sourceOrigin_sourceDimensions_toTensor_destinationOrigin_destinationDimensions(sourceTensor: MemorySegment, sourceOrigin: MemorySegment, sourceDimensions: MemorySegment, destinationTensor: MemorySegment, destinationOrigin: MemorySegment, destinationDimensions: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromTensor_sourceOrigin_sourceDimensions_sourcePlane_toTensor_destinationOrigin_destinationDimensions_destinationPlane(sourceTensor: MemorySegment, sourceOrigin: MemorySegment, sourceDimensions: MemorySegment, sourcePlane: MTLTensorPlaneType, destinationTensor: MemorySegment, destinationOrigin: MemorySegment, destinationDimensions: MemorySegment, destinationPlane: MTLTensorPlaneType): Unit

}

/**
 * Generated adapter for a borrowed Objective-C receiver conforming to [MTLBlitCommandEncoder].
 * The caller owns the native pointer lifetime and must not retain this adapter past it.
 */
private class MTLBlitCommandEncoderPointerReceiver(private val ptr: MemorySegment) : MTLBlitCommandEncoder, ObjCTypedReturnReceiver {
    override val objcTypedReturnPointer: MemorySegment get() = ptr

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun endEncoding(): Unit {
        val sel = ObjCRuntime.sel("endEncoding")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun barrierAfterQueueStages_beforeStages(afterQueueStages: MTLStages, beforeStages: MTLStages): Unit {
        val sel = ObjCRuntime.sel("barrierAfterQueueStages:beforeStages:")
        ObjCRuntime.msgSend(null, ptr, sel, afterQueueStages.rawValue, beforeStages.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun insertDebugSignpost(string: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("insertDebugSignpost:")
        ObjCRuntime.msgSend(null, ptr, sel, string)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun pushDebugGroup(string: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("pushDebugGroup:")
        ObjCRuntime.msgSend(null, ptr, sel, string)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun popDebugGroup(): Unit {
        val sel = ObjCRuntime.sel("popDebugGroup")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun device(): MemorySegment {
        val sel = ObjCRuntime.sel("device")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun label(): MemorySegment {
        val sel = ObjCRuntime.sel("label")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setLabel(label: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("setLabel:")
        ObjCRuntime.msgSend(null, ptr, sel, label)
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Managed storage has no effect on Apple Silicon, use Shared storage instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Managed storage has no effect on Apple Silicon, use Shared storage instead")
    override fun synchronizeResource(resource: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("synchronizeResource:")
        ObjCRuntime.msgSend(null, ptr, sel, resource)
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Managed storage has no effect on Apple Silicon, use Shared storage instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Managed storage has no effect on Apple Silicon, use Shared storage instead")
    override fun synchronizeTexture_slice_level(texture: MemorySegment, slice: Long, level: Long): Unit {
        val sel = ObjCRuntime.sel("synchronizeTexture:slice:level:")
        ObjCRuntime.msgSend(null, ptr, sel, texture, slice, level)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun copyFromTexture_sourceSlice_sourceLevel_sourceOrigin_sourceSize_toTexture_destinationSlice_destinationLevel_destinationOrigin(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, sourceOrigin: MTLOrigin, sourceSize: MTLSize, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, destinationOrigin: MTLOrigin): Unit {
        val sel = ObjCRuntime.sel("copyFromTexture:sourceSlice:sourceLevel:sourceOrigin:sourceSize:toTexture:destinationSlice:destinationLevel:destinationOrigin:")
        ObjCRuntime.msgSend(null, ptr, sel, sourceTexture, sourceSlice, sourceLevel, ObjCRuntime.ObjCStructArg(sourceOrigin.segment, MTLOrigin.layout), ObjCRuntime.ObjCStructArg(sourceSize.segment, MTLSize.layout), destinationTexture, destinationSlice, destinationLevel, ObjCRuntime.ObjCStructArg(destinationOrigin.segment, MTLOrigin.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun copyFromBuffer_sourceOffset_sourceBytesPerRow_sourceBytesPerImage_sourceSize_toTexture_destinationSlice_destinationLevel_destinationOrigin(sourceBuffer: MemorySegment, sourceOffset: Long, sourceBytesPerRow: Long, sourceBytesPerImage: Long, sourceSize: MTLSize, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, destinationOrigin: MTLOrigin): Unit {
        val sel = ObjCRuntime.sel("copyFromBuffer:sourceOffset:sourceBytesPerRow:sourceBytesPerImage:sourceSize:toTexture:destinationSlice:destinationLevel:destinationOrigin:")
        ObjCRuntime.msgSend(null, ptr, sel, sourceBuffer, sourceOffset, sourceBytesPerRow, sourceBytesPerImage, ObjCRuntime.ObjCStructArg(sourceSize.segment, MTLSize.layout), destinationTexture, destinationSlice, destinationLevel, ObjCRuntime.ObjCStructArg(destinationOrigin.segment, MTLOrigin.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun copyFromBuffer_sourceOffset_sourceBytesPerRow_sourceBytesPerImage_sourceSize_toTexture_destinationSlice_destinationLevel_destinationOrigin_options(sourceBuffer: MemorySegment, sourceOffset: Long, sourceBytesPerRow: Long, sourceBytesPerImage: Long, sourceSize: MTLSize, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, destinationOrigin: MTLOrigin, options: MTLBlitOption): Unit {
        val sel = ObjCRuntime.sel("copyFromBuffer:sourceOffset:sourceBytesPerRow:sourceBytesPerImage:sourceSize:toTexture:destinationSlice:destinationLevel:destinationOrigin:options:")
        ObjCRuntime.msgSend(null, ptr, sel, sourceBuffer, sourceOffset, sourceBytesPerRow, sourceBytesPerImage, ObjCRuntime.ObjCStructArg(sourceSize.segment, MTLSize.layout), destinationTexture, destinationSlice, destinationLevel, ObjCRuntime.ObjCStructArg(destinationOrigin.segment, MTLOrigin.layout), options.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun copyFromTexture_sourceSlice_sourceLevel_sourceOrigin_sourceSize_toBuffer_destinationOffset_destinationBytesPerRow_destinationBytesPerImage(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, sourceOrigin: MTLOrigin, sourceSize: MTLSize, destinationBuffer: MemorySegment, destinationOffset: Long, destinationBytesPerRow: Long, destinationBytesPerImage: Long): Unit {
        val sel = ObjCRuntime.sel("copyFromTexture:sourceSlice:sourceLevel:sourceOrigin:sourceSize:toBuffer:destinationOffset:destinationBytesPerRow:destinationBytesPerImage:")
        ObjCRuntime.msgSend(null, ptr, sel, sourceTexture, sourceSlice, sourceLevel, ObjCRuntime.ObjCStructArg(sourceOrigin.segment, MTLOrigin.layout), ObjCRuntime.ObjCStructArg(sourceSize.segment, MTLSize.layout), destinationBuffer, destinationOffset, destinationBytesPerRow, destinationBytesPerImage)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun copyFromTexture_sourceSlice_sourceLevel_sourceOrigin_sourceSize_toBuffer_destinationOffset_destinationBytesPerRow_destinationBytesPerImage_options(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, sourceOrigin: MTLOrigin, sourceSize: MTLSize, destinationBuffer: MemorySegment, destinationOffset: Long, destinationBytesPerRow: Long, destinationBytesPerImage: Long, options: MTLBlitOption): Unit {
        val sel = ObjCRuntime.sel("copyFromTexture:sourceSlice:sourceLevel:sourceOrigin:sourceSize:toBuffer:destinationOffset:destinationBytesPerRow:destinationBytesPerImage:options:")
        ObjCRuntime.msgSend(null, ptr, sel, sourceTexture, sourceSlice, sourceLevel, ObjCRuntime.ObjCStructArg(sourceOrigin.segment, MTLOrigin.layout), ObjCRuntime.ObjCStructArg(sourceSize.segment, MTLSize.layout), destinationBuffer, destinationOffset, destinationBytesPerRow, destinationBytesPerImage, options.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun generateMipmapsForTexture(texture: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("generateMipmapsForTexture:")
        ObjCRuntime.msgSend(null, ptr, sel, texture)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun fillBuffer_range_value(buffer: MemorySegment, range: NSRange, value: Byte): Unit {
        val sel = ObjCRuntime.sel("fillBuffer:range:value:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout), value)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun copyFromTexture_sourceSlice_sourceLevel_toTexture_destinationSlice_destinationLevel_sliceCount_levelCount(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, sliceCount: Long, levelCount: Long): Unit {
        val sel = ObjCRuntime.sel("copyFromTexture:sourceSlice:sourceLevel:toTexture:destinationSlice:destinationLevel:sliceCount:levelCount:")
        ObjCRuntime.msgSend(null, ptr, sel, sourceTexture, sourceSlice, sourceLevel, destinationTexture, destinationSlice, destinationLevel, sliceCount, levelCount)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun copyFromTexture_toTexture(sourceTexture: MemorySegment, destinationTexture: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("copyFromTexture:toTexture:")
        ObjCRuntime.msgSend(null, ptr, sel, sourceTexture, destinationTexture)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun copyFromBuffer_sourceOffset_toBuffer_destinationOffset_size(sourceBuffer: MemorySegment, sourceOffset: Long, destinationBuffer: MemorySegment, destinationOffset: Long, size: Long): Unit {
        val sel = ObjCRuntime.sel("copyFromBuffer:sourceOffset:toBuffer:destinationOffset:size:")
        ObjCRuntime.msgSend(null, ptr, sel, sourceBuffer, sourceOffset, destinationBuffer, destinationOffset, size)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun updateFence(fence: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("updateFence:")
        ObjCRuntime.msgSend(null, ptr, sel, fence)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun waitForFence(fence: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("waitForFence:")
        ObjCRuntime.msgSend(null, ptr, sel, fence)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    override fun getTextureAccessCounters_region_mipLevel_slice_resetCounters_countersBuffer_countersBufferOffset(texture: MemorySegment, region: MTLRegion, mipLevel: Long, slice: Long, resetCounters: Boolean, countersBuffer: MemorySegment, countersBufferOffset: Long): Unit {
        val sel = ObjCRuntime.sel("getTextureAccessCounters:region:mipLevel:slice:resetCounters:countersBuffer:countersBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, texture, ObjCRuntime.ObjCStructArg(region.segment, MTLRegion.layout), mipLevel, slice, resetCounters, countersBuffer, countersBufferOffset)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 26, deprecatedMinor = 4, deprecatedSubminor = -1, message = "Access counters are no longer supported in Metal")
    override fun resetTextureAccessCounters_region_mipLevel_slice(texture: MemorySegment, region: MTLRegion, mipLevel: Long, slice: Long): Unit {
        val sel = ObjCRuntime.sel("resetTextureAccessCounters:region:mipLevel:slice:")
        ObjCRuntime.msgSend(null, ptr, sel, texture, ObjCRuntime.ObjCStructArg(region.segment, MTLRegion.layout), mipLevel, slice)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun optimizeContentsForGPUAccess(texture: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("optimizeContentsForGPUAccess:")
        ObjCRuntime.msgSend(null, ptr, sel, texture)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun optimizeContentsForGPUAccess_slice_level(texture: MemorySegment, slice: Long, level: Long): Unit {
        val sel = ObjCRuntime.sel("optimizeContentsForGPUAccess:slice:level:")
        ObjCRuntime.msgSend(null, ptr, sel, texture, slice, level)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun optimizeContentsForCPUAccess(texture: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("optimizeContentsForCPUAccess:")
        ObjCRuntime.msgSend(null, ptr, sel, texture)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun optimizeContentsForCPUAccess_slice_level(texture: MemorySegment, slice: Long, level: Long): Unit {
        val sel = ObjCRuntime.sel("optimizeContentsForCPUAccess:slice:level:")
        ObjCRuntime.msgSend(null, ptr, sel, texture, slice, level)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun resetCommandsInBuffer_withRange(buffer: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("resetCommandsInBuffer:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun copyIndirectCommandBuffer_sourceRange_destination_destinationIndex(source: MemorySegment, sourceRange: NSRange, destination: MemorySegment, destinationIndex: Long): Unit {
        val sel = ObjCRuntime.sel("copyIndirectCommandBuffer:sourceRange:destination:destinationIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, source, ObjCRuntime.ObjCStructArg(sourceRange.segment, NSRange.layout), destination, destinationIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun optimizeIndirectCommandBuffer_withRange(indirectCommandBuffer: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("optimizeIndirectCommandBuffer:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, indirectCommandBuffer, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun sampleCountersInBuffer_atSampleIndex_withBarrier(sampleBuffer: MemorySegment, sampleIndex: Long, barrier: Boolean): Unit {
        val sel = ObjCRuntime.sel("sampleCountersInBuffer:atSampleIndex:withBarrier:")
        ObjCRuntime.msgSend(null, ptr, sel, sampleBuffer, sampleIndex, barrier)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun resolveCounters_inRange_destinationBuffer_destinationOffset(sampleBuffer: MemorySegment, range: NSRange, destinationBuffer: MemorySegment, destinationOffset: Long): Unit {
        val sel = ObjCRuntime.sel("resolveCounters:inRange:destinationBuffer:destinationOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, sampleBuffer, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout), destinationBuffer, destinationOffset)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun copyFromTensor_sourceOrigin_sourceDimensions_toTensor_destinationOrigin_destinationDimensions(sourceTensor: MemorySegment, sourceOrigin: MemorySegment, sourceDimensions: MemorySegment, destinationTensor: MemorySegment, destinationOrigin: MemorySegment, destinationDimensions: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("copyFromTensor:sourceOrigin:sourceDimensions:toTensor:destinationOrigin:destinationDimensions:")
        ObjCRuntime.msgSend(null, ptr, sel, sourceTensor, sourceOrigin, sourceDimensions, destinationTensor, destinationOrigin, destinationDimensions)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    override fun copyFromTensor_sourceOrigin_sourceDimensions_sourcePlane_toTensor_destinationOrigin_destinationDimensions_destinationPlane(sourceTensor: MemorySegment, sourceOrigin: MemorySegment, sourceDimensions: MemorySegment, sourcePlane: MTLTensorPlaneType, destinationTensor: MemorySegment, destinationOrigin: MemorySegment, destinationDimensions: MemorySegment, destinationPlane: MTLTensorPlaneType): Unit {
        val sel = ObjCRuntime.sel("copyFromTensor:sourceOrigin:sourceDimensions:sourcePlane:toTensor:destinationOrigin:destinationDimensions:destinationPlane:")
        ObjCRuntime.msgSend(null, ptr, sel, sourceTensor, sourceOrigin, sourceDimensions, sourcePlane.rawValue, destinationTensor, destinationOrigin, destinationDimensions, destinationPlane.rawValue)
    }

}

/** Wraps this borrowed native receiver as [MTLBlitCommandEncoder] without retaining it. */
fun MemorySegment.asMTLBlitCommandEncoder(): MTLBlitCommandEncoder = MTLBlitCommandEncoderPointerReceiver(this)

/**
 * Unwraps the borrowed native pointer behind this [MTLBlitCommandEncoder].
 * Does not transfer ownership: the caller keeps the native lifetime rules.
 * Foreign implementations that do not wrap a native receiver are rejected.
 */
fun MTLBlitCommandEncoder.asMemorySegment(): MemorySegment =
    (this as? ObjCTypedReturnReceiver)?.objcTypedReturnPointer
        ?: throw IllegalArgumentException("Object does not wrap a native MTLBlitCommandEncoder receiver")
