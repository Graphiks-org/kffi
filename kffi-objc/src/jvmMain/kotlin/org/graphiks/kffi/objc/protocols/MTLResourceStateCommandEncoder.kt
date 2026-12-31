@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: MTLResourceStateCommandEncoder
 * Inherits protocols: MTLCommandEncoder
 */
@PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
interface MTLResourceStateCommandEncoder : MTLCommandEncoder {
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun updateTextureMappings_mode_regions_mipLevels_slices_numRegions(texture: MemorySegment, mode: MTLSparseTextureMappingMode, regions: MTLRegionPointer, mipLevels: MemorySegment, slices: MemorySegment, numRegions: Long): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'updateTextureMappings:mode:regions:mipLevels:slices:numRegions:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun updateTextureMapping_mode_region_mipLevel_slice(texture: MemorySegment, mode: MTLSparseTextureMappingMode, region: MTLRegion, mipLevel: Long, slice: Long): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'updateTextureMapping:mode:region:mipLevel:slice:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun updateTextureMapping_mode_indirectBuffer_indirectBufferOffset(texture: MemorySegment, mode: MTLSparseTextureMappingMode, indirectBuffer: MemorySegment, indirectBufferOffset: Long): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'updateTextureMapping:mode:indirectBuffer:indirectBufferOffset:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun updateFence(fence: MemorySegment): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'updateFence:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun waitForFence(fence: MemorySegment): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'waitForFence:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun moveTextureMappingsFromTexture_sourceSlice_sourceLevel_sourceOrigin_sourceSize_toTexture_destinationSlice_destinationLevel_destinationOrigin(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, sourceOrigin: MTLOrigin, sourceSize: MTLSize, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, destinationOrigin: MTLOrigin): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'moveTextureMappingsFromTexture:sourceSlice:sourceLevel:sourceOrigin:sourceSize:toTexture:destinationSlice:destinationLevel:destinationOrigin:' not implemented")

}
