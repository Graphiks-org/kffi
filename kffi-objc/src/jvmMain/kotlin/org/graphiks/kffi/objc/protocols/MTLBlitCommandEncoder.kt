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
