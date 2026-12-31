@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: MTL4ComputeCommandEncoder
 * Inherits protocols: MTL4CommandEncoder
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
interface MTL4ComputeCommandEncoder : MTL4CommandEncoder {
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun stages(): MTLStages

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun setComputePipelineState(state: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun setThreadgroupMemoryLength_atIndex(length: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun setImageblockWidth_height(width: Long, height: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun dispatchThreads_threadsPerThreadgroup(threadsPerGrid: MTLSize, threadsPerThreadgroup: MTLSize): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun dispatchThreadgroups_threadsPerThreadgroup(threadgroupsPerGrid: MTLSize, threadsPerThreadgroup: MTLSize): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun dispatchThreadgroupsWithIndirectBuffer_threadsPerThreadgroup(indirectBuffer: Long, threadsPerThreadgroup: MTLSize): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun dispatchThreadsWithIndirectBuffer(indirectBuffer: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun executeCommandsInBuffer_withRange(indirectCommandBuffer: MemorySegment, executionRange: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun executeCommandsInBuffer_indirectBuffer(indirectCommandbuffer: MemorySegment, indirectRangeBuffer: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromTexture_toTexture(sourceTexture: MemorySegment, destinationTexture: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromTexture_sourceSlice_sourceLevel_toTexture_destinationSlice_destinationLevel_sliceCount_levelCount(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, sliceCount: Long, levelCount: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromTexture_sourceSlice_sourceLevel_sourceOrigin_sourceSize_toTexture_destinationSlice_destinationLevel_destinationOrigin(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, sourceOrigin: MTLOrigin, sourceSize: MTLSize, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, destinationOrigin: MTLOrigin): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromTexture_sourceSlice_sourceLevel_sourceOrigin_sourceSize_toBuffer_destinationOffset_destinationBytesPerRow_destinationBytesPerImage(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, sourceOrigin: MTLOrigin, sourceSize: MTLSize, destinationBuffer: MemorySegment, destinationOffset: Long, destinationBytesPerRow: Long, destinationBytesPerImage: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromTexture_sourceSlice_sourceLevel_sourceOrigin_sourceSize_toBuffer_destinationOffset_destinationBytesPerRow_destinationBytesPerImage_options(sourceTexture: MemorySegment, sourceSlice: Long, sourceLevel: Long, sourceOrigin: MTLOrigin, sourceSize: MTLSize, destinationBuffer: MemorySegment, destinationOffset: Long, destinationBytesPerRow: Long, destinationBytesPerImage: Long, options: MTLBlitOption): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromBuffer_sourceOffset_toBuffer_destinationOffset_size(sourceBuffer: MemorySegment, sourceOffset: Long, destinationBuffer: MemorySegment, destinationOffset: Long, size: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromBuffer_sourceOffset_sourceBytesPerRow_sourceBytesPerImage_sourceSize_toTexture_destinationSlice_destinationLevel_destinationOrigin(sourceBuffer: MemorySegment, sourceOffset: Long, sourceBytesPerRow: Long, sourceBytesPerImage: Long, sourceSize: MTLSize, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, destinationOrigin: MTLOrigin): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromBuffer_sourceOffset_sourceBytesPerRow_sourceBytesPerImage_sourceSize_toTexture_destinationSlice_destinationLevel_destinationOrigin_options(sourceBuffer: MemorySegment, sourceOffset: Long, sourceBytesPerRow: Long, sourceBytesPerImage: Long, sourceSize: MTLSize, destinationTexture: MemorySegment, destinationSlice: Long, destinationLevel: Long, destinationOrigin: MTLOrigin, options: MTLBlitOption): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromTensor_sourceOrigin_sourceDimensions_toTensor_destinationOrigin_destinationDimensions(sourceTensor: MemorySegment, sourceOrigin: MemorySegment, sourceDimensions: MemorySegment, destinationTensor: MemorySegment, destinationOrigin: MemorySegment, destinationDimensions: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    fun copyFromTensor_sourceOrigin_sourceDimensions_sourcePlane_toTensor_destinationOrigin_destinationDimensions_destinationPlane(sourceTensor: MemorySegment, sourceOrigin: MemorySegment, sourceDimensions: MemorySegment, sourcePlane: MTLTensorPlaneType, destinationTensor: MemorySegment, destinationOrigin: MemorySegment, destinationDimensions: MemorySegment, destinationPlane: MTLTensorPlaneType): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun generateMipmapsForTexture(texture: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun fillBuffer_range_value(buffer: MemorySegment, range: NSRange, value: Byte): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun optimizeContentsForGPUAccess(texture: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun optimizeContentsForGPUAccess_slice_level(texture: MemorySegment, slice: Long, level: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun optimizeContentsForCPUAccess(texture: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun optimizeContentsForCPUAccess_slice_level(texture: MemorySegment, slice: Long, level: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun resetCommandsInBuffer_withRange(buffer: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyIndirectCommandBuffer_sourceRange_destination_destinationIndex(source: MemorySegment, sourceRange: NSRange, destination: MemorySegment, destinationIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun optimizeIndirectCommandBuffer_withRange(indirectCommandBuffer: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun setArgumentTable(argumentTable: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun buildAccelerationStructure_descriptor_scratchBuffer(accelerationStructure: MemorySegment, descriptor: MemorySegment, scratchBuffer: MTL4BufferRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun refitAccelerationStructure_descriptor_destination_scratchBuffer(sourceAccelerationStructure: MemorySegment, descriptor: MemorySegment, destinationAccelerationStructure: MemorySegment, scratchBuffer: MTL4BufferRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun refitAccelerationStructure_descriptor_destination_scratchBuffer_options(sourceAccelerationStructure: MemorySegment, descriptor: MemorySegment, destinationAccelerationStructure: MemorySegment, scratchBuffer: MTL4BufferRange, options: MTLAccelerationStructureRefitOptions): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyAccelerationStructure_toAccelerationStructure(sourceAccelerationStructure: MemorySegment, destinationAccelerationStructure: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun writeCompactedAccelerationStructureSize_toBuffer(accelerationStructure: MemorySegment, buffer: MTL4BufferRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun copyAndCompactAccelerationStructure_toAccelerationStructure(sourceAccelerationStructure: MemorySegment, destinationAccelerationStructure: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun writeTimestampWithGranularity_intoHeap_atIndex(granularity: MTL4TimestampGranularity, counterHeap: MemorySegment, index: Long): Unit

}
