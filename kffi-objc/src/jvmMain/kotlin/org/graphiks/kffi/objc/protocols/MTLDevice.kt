@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: MTLDevice
 * Inherits protocols: NSObject
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
interface MTLDevice {
    /** @return id<MTLLogState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    fun newLogStateWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLCommandQueue> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newCommandQueue(): MemorySegment

    /** @return id<MTLCommandQueue> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newCommandQueueWithMaxCommandBufferCount(maxCommandBufferCount: Long): MemorySegment

    /** @return id<MTLCommandQueue> */
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    fun newCommandQueueWithDescriptor(descriptor: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun heapTextureSizeAndAlignWithDescriptor(desc: MemorySegment): MTLSizeAndAlign

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun heapBufferSizeAndAlignWithLength_options(length: Long, options: MTLResourceOptions): MTLSizeAndAlign

    /** @return id<MTLHeap> */
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun newHeapWithDescriptor(descriptor: MemorySegment): MemorySegment

    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newBufferWithLength_options(length: Long, options: MTLResourceOptions): MemorySegment

    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newBufferWithBytes_length_options(pointer: MemorySegment, length: Long, options: MTLResourceOptions): MemorySegment

    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newBufferWithBytesNoCopy_length_options_deallocator(pointer: MemorySegment, length: Long, options: MTLResourceOptions, deallocator: MemorySegment): MemorySegment

    /** @return id<MTLDepthStencilState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newDepthStencilStateWithDescriptor(descriptor: MemorySegment): MTLDepthStencilState?

    /** @return id<MTLTexture> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newTextureWithDescriptor(descriptor: MemorySegment): MemorySegment

    /** @return id<MTLTexture> */
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newTextureWithDescriptor_iosurface_plane(descriptor: MemorySegment, iosurface: IOSurfaceRef, plane: Long): MemorySegment

    /** @return id<MTLTexture> */
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun newSharedTextureWithDescriptor(descriptor: MemorySegment): MemorySegment

    /** @return id<MTLTexture> */
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun newSharedTextureWithHandle(sharedHandle: MemorySegment): MemorySegment

    /** @return id<MTLSamplerState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newSamplerStateWithDescriptor(descriptor: MemorySegment): MTLSamplerState?

    /** @return id<MTLLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newDefaultLibrary(): MemorySegment

    /** @return id<MTLLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun newDefaultLibraryWithBundle_error(bundle: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use -newLibraryWithURL:error: instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use -newLibraryWithURL:error: instead")
    fun newLibraryWithFile_error(filepath: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun newLibraryWithURL_error(url: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newLibraryWithData_error(`data`: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newLibraryWithSource_options_error(source: MemorySegment, options: MemorySegment, error: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newLibraryWithSource_options_completionHandler(source: MemorySegment, options: MemorySegment, completionHandler: MemorySegment): Unit

    /** @return id<MTLLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    fun newLibraryWithStitchedDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    fun newLibraryWithStitchedDescriptor_completionHandler(descriptor: MemorySegment, completionHandler: MemorySegment): Unit

    /** @return id<MTLRenderPipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newRenderPipelineStateWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MTLRenderPipelineState?

    /** @return id<MTLRenderPipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newRenderPipelineStateWithDescriptor_options_reflection_error(descriptor: MemorySegment, options: MTLPipelineOption, reflection: MemorySegment, error: MemorySegment): MTLRenderPipelineState?

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newRenderPipelineStateWithDescriptor_completionHandler(descriptor: MemorySegment, completionHandler: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newRenderPipelineStateWithDescriptor_options_completionHandler(descriptor: MemorySegment, options: MTLPipelineOption, completionHandler: MemorySegment): Unit

    /** @return id<MTLComputePipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newComputePipelineStateWithFunction_error(computeFunction: MemorySegment, error: MemorySegment): MTLComputePipelineState?

    /** @return id<MTLComputePipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newComputePipelineStateWithFunction_options_reflection_error(computeFunction: MemorySegment, options: MTLPipelineOption, reflection: MemorySegment, error: MemorySegment): MTLComputePipelineState?

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newComputePipelineStateWithFunction_completionHandler(computeFunction: MemorySegment, completionHandler: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newComputePipelineStateWithFunction_options_completionHandler(computeFunction: MemorySegment, options: MTLPipelineOption, completionHandler: MemorySegment): Unit

    /** @return id<MTLComputePipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newComputePipelineStateWithDescriptor_options_reflection_error(descriptor: MemorySegment, options: MTLPipelineOption, reflection: MemorySegment, error: MemorySegment): MTLComputePipelineState?

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newComputePipelineStateWithDescriptor_options_completionHandler(descriptor: MemorySegment, options: MTLPipelineOption, completionHandler: MemorySegment): Unit

    /** @return id<MTLFence> */
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun newFence(): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use supportsFamily instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use supportsFamily instead")
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use supportsFamily instead")
    fun supportsFeatureSet(featureSet: MTLFeatureSet): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun supportsFamily(gpuFamily: MTLGPUFamily): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun supportsTextureSampleCount(sampleCount: Long): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun minimumLinearTextureAlignmentForPixelFormat(format: MTLPixelFormat): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun minimumTextureBufferAlignmentForPixelFormat(format: MTLPixelFormat): Long

    /** @return id<MTLRenderPipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun newRenderPipelineStateWithTileDescriptor_options_reflection_error(descriptor: MemorySegment, options: MTLPipelineOption, reflection: MemorySegment, error: MemorySegment): MTLRenderPipelineState?

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun newRenderPipelineStateWithTileDescriptor_options_completionHandler(descriptor: MemorySegment, options: MTLPipelineOption, completionHandler: MemorySegment): Unit

    /** @return id<MTLRenderPipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun newRenderPipelineStateWithMeshDescriptor_options_reflection_error(descriptor: MemorySegment, options: MTLPipelineOption, reflection: MemorySegment, error: MemorySegment): MTLRenderPipelineState?

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun newRenderPipelineStateWithMeshDescriptor_options_completionHandler(descriptor: MemorySegment, options: MTLPipelineOption, completionHandler: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun getDefaultSamplePositions_count(positions: MTLSamplePositionPointer, count: Long): Unit

    /** @return id<MTLArgumentEncoder> */
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun newArgumentEncoderWithArguments(arguments: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun supportsRasterizationRateMapWithLayerCount(layerCount: Long): Boolean

    /** @return id<MTLRasterizationRateMap> */
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun newRasterizationRateMapWithDescriptor(descriptor: MemorySegment): MemorySegment

    /** @return id<MTLIndirectCommandBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun newIndirectCommandBufferWithDescriptor_maxCommandCount_options(descriptor: MemorySegment, maxCount: Long, options: MTLResourceOptions): MemorySegment

    /** @return id<MTLEvent> */
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun newEvent(): MemorySegment

    /** @return id<MTLSharedEvent> */
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun newSharedEvent(): MemorySegment

    /** @return id<MTLSharedEvent> */
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun newSharedEventWithHandle(sharedEventHandle: MemorySegment): MemorySegment

    /** @return id<MTLIOFileHandle> */
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 17, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1)
    fun newIOHandleWithURL_error(url: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLIOCommandQueue> */
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun newIOCommandQueueWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLIOFileHandle> */
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 17, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1)
    fun newIOHandleWithURL_compressionMethod_error(url: MemorySegment, compressionMethod: MTLIOCompressionMethod, error: MemorySegment): MemorySegment

    /** @return id<MTLIOFileHandle> */
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    fun newIOFileHandleWithURL_error(url: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLIOFileHandle> */
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    fun newIOFileHandleWithURL_compressionMethod_error(url: MemorySegment, compressionMethod: MTLIOCompressionMethod, error: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun sparseTileSizeWithTextureType_pixelFormat_sampleCount(textureType: MTLTextureType, pixelFormat: MTLPixelFormat, sampleCount: Long): MTLSize

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun convertSparsePixelRegions_toTileRegions_withTileSize_alignmentMode_numRegions(pixelRegions: MemorySegment, tileRegions: MemorySegment, tileSize: MTLSize, mode: MTLSparseTextureRegionAlignmentMode, numRegions: Long): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'convertSparsePixelRegions:toTileRegions:withTileSize:alignmentMode:numRegions:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun convertSparseTileRegions_toPixelRegions_withTileSize_numRegions(tileRegions: MemorySegment, pixelRegions: MemorySegment, tileSize: MTLSize, numRegions: Long): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'convertSparseTileRegions:toPixelRegions:withTileSize:numRegions:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun sparseTileSizeInBytesForSparsePageSize(sparsePageSize: MTLSparsePageSize): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun sparseTileSizeWithTextureType_pixelFormat_sampleCount_sparsePageSize(textureType: MTLTextureType, pixelFormat: MTLPixelFormat, sampleCount: Long, sparsePageSize: MTLSparsePageSize): MTLSize

    /** @return id<MTLCounterSampleBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun newCounterSampleBufferWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun sampleTimestamps_gpuTimestamp(cpuTimestamp: MemorySegment, gpuTimestamp: MemorySegment): Unit

    /** @return id<MTLArgumentEncoder> */
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun newArgumentEncoderWithBufferBinding(bufferBinding: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun supportsCounterSampling(samplingPoint: MTLCounterSamplingPoint): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun supportsVertexAmplificationCount(count: Long): Boolean

    /** @return id<MTLDynamicLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun newDynamicLibrary_error(library: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLDynamicLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun newDynamicLibraryWithURL_error(url: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLBinaryArchive> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun newBinaryArchiveWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun accelerationStructureSizesWithDescriptor(descriptor: MemorySegment): MTLAccelerationStructureSizes

    /** @return id<MTLAccelerationStructure> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun newAccelerationStructureWithSize(size: Long): MemorySegment

    /** @return id<MTLAccelerationStructure> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun newAccelerationStructureWithDescriptor(descriptor: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun heapAccelerationStructureSizeAndAlignWithSize(size: Long): MTLSizeAndAlign

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun heapAccelerationStructureSizeAndAlignWithDescriptor(descriptor: MemorySegment): MTLSizeAndAlign

    /** @return id<MTLResidencySet> */
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    fun newResidencySetWithDescriptor_error(desc: MemorySegment, error: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun tensorSizeAndAlignWithDescriptor(descriptor: MemorySegment): MTLSizeAndAlign

    /** @return id<MTLTensor> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newTensorWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLTensor> */
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    fun newTensorWithDescriptor_attachments_error(descriptor: MemorySegment, attachments: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLFunctionHandle> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun functionHandleWithFunction(function: MemorySegment): MemorySegment

    /** @return id<MTL4CommandAllocator> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newCommandAllocator(): MemorySegment

    /** @return id<MTL4CommandAllocator> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newCommandAllocatorWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTL4CommandQueue> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newMTL4CommandQueue(): MemorySegment

    /** @return id<MTL4CommandQueue> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newMTL4CommandQueueWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTL4CommandBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newCommandBuffer(): MemorySegment

    /** @return id<MTL4ArgumentTable> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newArgumentTableWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLTextureViewPool> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newTextureViewPoolWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTL4Compiler> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newCompilerWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTL4Archive> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newArchiveWithURL_error(url: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTL4PipelineDataSetSerializer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newPipelineDataSetSerializerWithDescriptor(descriptor: MemorySegment): MemorySegment

    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newBufferWithLength_options_placementSparsePageSize(length: Long, options: MTLResourceOptions, placementSparsePageSize: MTLSparsePageSize): MemorySegment

    /** @return id<MTL4CounterHeap> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newCounterHeapWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun sizeOfCounterHeapEntry(type: MTL4CounterHeapType): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun queryTimestampFrequency(): Long

    /** @return id<MTLFunctionHandle> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun functionHandleWithBinaryFunction(function: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun name(): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun registryID(): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    fun architecture(): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun maxThreadsPerThreadgroup(): MTLSize

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    fun isLowPower(): Boolean

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    fun isHeadless(): Boolean

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    fun isRemovable(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun hasUnifiedMemory(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun recommendedMaxWorkingSetSize(): Long

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    fun location(): MTLDeviceLocation

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    fun locationNumber(): Long

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    fun maxTransferRate(): Long

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Never supported on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Never supported on Apple Silicon")
    fun isDepth24Stencil8PixelFormatSupported(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun readWriteTextureSupport(): MTLReadWriteTextureTier

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun argumentBuffersSupport(): MTLArgumentBuffersTier

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun areRasterOrderGroupsSupported(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun supports32BitFloatFiltering(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun supports32BitMSAA(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun supportsQueryTextureLOD(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun supportsBCTextureCompression(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun supportsPullModelInterpolation(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    fun areBarycentricCoordsSupported(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun supportsShaderBarycentricCoordinates(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun currentAllocatedSize(): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun maxThreadgroupMemoryLength(): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun maxArgumentBufferSamplerCount(): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun areProgrammableSamplePositionsSupported(): Boolean

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    fun peerGroupID(): Long

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    fun peerIndex(): Int

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    fun peerCount(): Int

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun sparseTileSizeInBytes(): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun maxBufferLength(): Long

    /** @return NSArray<id<MTLCounterSet>> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun counterSets(): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun supportsDynamicLibraries(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    fun supportsRenderDynamicLibraries(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 4, introducedSubminor = -1)
    fun supportsPlacementSparse(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun supportsRaytracing(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun supportsFunctionPointers(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun supportsFunctionPointersFromRender(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun supportsRaytracingFromRender(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun supportsPrimitiveMotionBlur(): Boolean

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    fun shouldMaximizeConcurrentCompilation(): Boolean

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    fun setShouldMaximizeConcurrentCompilation(shouldMaximizeConcurrentCompilation: Boolean): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    fun maximumConcurrentCompilationTaskCount(): Long

}

/**
 * Generated adapter for a borrowed Objective-C receiver conforming to [MTLDevice].
 * The caller owns the native pointer lifetime and must not retain this adapter past it.
 */
private class MTLDevicePointerReceiver(private val ptr: MemorySegment) : MTLDevice, ObjCTypedReturnReceiver {
    override val objcTypedReturnPointer: MemorySegment get() = ptr

    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    override fun newLogStateWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newLogStateWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newCommandQueue(): MemorySegment {
        val sel = ObjCRuntime.sel("newCommandQueue")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newCommandQueueWithMaxCommandBufferCount(maxCommandBufferCount: Long): MemorySegment {
        val sel = ObjCRuntime.sel("newCommandQueueWithMaxCommandBufferCount:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, maxCommandBufferCount) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    override fun newCommandQueueWithDescriptor(descriptor: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newCommandQueueWithDescriptor:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun heapTextureSizeAndAlignWithDescriptor(desc: MemorySegment): MTLSizeAndAlign {
        val sel = ObjCRuntime.sel("heapTextureSizeAndAlignWithDescriptor:")
        return MTLSizeAndAlign(ObjCRuntime.msgSendStruct(MTLSizeAndAlign.layout, ptr, sel, desc))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun heapBufferSizeAndAlignWithLength_options(length: Long, options: MTLResourceOptions): MTLSizeAndAlign {
        val sel = ObjCRuntime.sel("heapBufferSizeAndAlignWithLength:options:")
        return MTLSizeAndAlign(ObjCRuntime.msgSendStruct(MTLSizeAndAlign.layout, ptr, sel, length, options.rawValue))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun newHeapWithDescriptor(descriptor: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newHeapWithDescriptor:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newBufferWithLength_options(length: Long, options: MTLResourceOptions): MemorySegment {
        val sel = ObjCRuntime.sel("newBufferWithLength:options:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, length, options.rawValue) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newBufferWithBytes_length_options(pointer: MemorySegment, length: Long, options: MTLResourceOptions): MemorySegment {
        val sel = ObjCRuntime.sel("newBufferWithBytes:length:options:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, pointer, length, options.rawValue) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newBufferWithBytesNoCopy_length_options_deallocator(pointer: MemorySegment, length: Long, options: MTLResourceOptions, deallocator: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newBufferWithBytesNoCopy:length:options:deallocator:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, pointer, length, options.rawValue, deallocator) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newDepthStencilStateWithDescriptor(descriptor: MemorySegment): MTLDepthStencilState? {
        val sel = ObjCRuntime.sel("newDepthStencilStateWithDescriptor:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLDepthStencilState() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newTextureWithDescriptor(descriptor: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newTextureWithDescriptor:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newTextureWithDescriptor_iosurface_plane(descriptor: MemorySegment, iosurface: IOSurfaceRef, plane: Long): MemorySegment {
        val sel = ObjCRuntime.sel("newTextureWithDescriptor:iosurface:plane:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, iosurface.segment, plane) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun newSharedTextureWithDescriptor(descriptor: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newSharedTextureWithDescriptor:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun newSharedTextureWithHandle(sharedHandle: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newSharedTextureWithHandle:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, sharedHandle) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newSamplerStateWithDescriptor(descriptor: MemorySegment): MTLSamplerState? {
        val sel = ObjCRuntime.sel("newSamplerStateWithDescriptor:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLSamplerState() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newDefaultLibrary(): MemorySegment {
        val sel = ObjCRuntime.sel("newDefaultLibrary")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun newDefaultLibraryWithBundle_error(bundle: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newDefaultLibraryWithBundle:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, bundle, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use -newLibraryWithURL:error: instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use -newLibraryWithURL:error: instead")
    override fun newLibraryWithFile_error(filepath: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newLibraryWithFile:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, filepath, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun newLibraryWithURL_error(url: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newLibraryWithURL:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, url, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newLibraryWithData_error(`data`: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newLibraryWithData:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, `data`, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newLibraryWithSource_options_error(source: MemorySegment, options: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newLibraryWithSource:options:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, source, options, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newLibraryWithSource_options_completionHandler(source: MemorySegment, options: MemorySegment, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newLibraryWithSource:options:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, source, options, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    override fun newLibraryWithStitchedDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newLibraryWithStitchedDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    override fun newLibraryWithStitchedDescriptor_completionHandler(descriptor: MemorySegment, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newLibraryWithStitchedDescriptor:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, descriptor, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newRenderPipelineStateWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MTLRenderPipelineState? {
        val sel = ObjCRuntime.sel("newRenderPipelineStateWithDescriptor:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLRenderPipelineState() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newRenderPipelineStateWithDescriptor_options_reflection_error(descriptor: MemorySegment, options: MTLPipelineOption, reflection: MemorySegment, error: MemorySegment): MTLRenderPipelineState? {
        val sel = ObjCRuntime.sel("newRenderPipelineStateWithDescriptor:options:reflection:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, options.rawValue, reflection, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLRenderPipelineState() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newRenderPipelineStateWithDescriptor_completionHandler(descriptor: MemorySegment, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newRenderPipelineStateWithDescriptor:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, descriptor, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newRenderPipelineStateWithDescriptor_options_completionHandler(descriptor: MemorySegment, options: MTLPipelineOption, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newRenderPipelineStateWithDescriptor:options:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, descriptor, options.rawValue, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newComputePipelineStateWithFunction_error(computeFunction: MemorySegment, error: MemorySegment): MTLComputePipelineState? {
        val sel = ObjCRuntime.sel("newComputePipelineStateWithFunction:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, computeFunction, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLComputePipelineState() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newComputePipelineStateWithFunction_options_reflection_error(computeFunction: MemorySegment, options: MTLPipelineOption, reflection: MemorySegment, error: MemorySegment): MTLComputePipelineState? {
        val sel = ObjCRuntime.sel("newComputePipelineStateWithFunction:options:reflection:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, computeFunction, options.rawValue, reflection, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLComputePipelineState() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newComputePipelineStateWithFunction_completionHandler(computeFunction: MemorySegment, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newComputePipelineStateWithFunction:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, computeFunction, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newComputePipelineStateWithFunction_options_completionHandler(computeFunction: MemorySegment, options: MTLPipelineOption, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newComputePipelineStateWithFunction:options:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, computeFunction, options.rawValue, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newComputePipelineStateWithDescriptor_options_reflection_error(descriptor: MemorySegment, options: MTLPipelineOption, reflection: MemorySegment, error: MemorySegment): MTLComputePipelineState? {
        val sel = ObjCRuntime.sel("newComputePipelineStateWithDescriptor:options:reflection:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, options.rawValue, reflection, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLComputePipelineState() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newComputePipelineStateWithDescriptor_options_completionHandler(descriptor: MemorySegment, options: MTLPipelineOption, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newComputePipelineStateWithDescriptor:options:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, descriptor, options.rawValue, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun newFence(): MemorySegment {
        val sel = ObjCRuntime.sel("newFence")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use supportsFamily instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use supportsFamily instead")
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use supportsFamily instead")
    override fun supportsFeatureSet(featureSet: MTLFeatureSet): Boolean {
        val sel = ObjCRuntime.sel("supportsFeatureSet:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel, featureSet.rawValue) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun supportsFamily(gpuFamily: MTLGPUFamily): Boolean {
        val sel = ObjCRuntime.sel("supportsFamily:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel, gpuFamily.rawValue) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun supportsTextureSampleCount(sampleCount: Long): Boolean {
        val sel = ObjCRuntime.sel("supportsTextureSampleCount:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel, sampleCount) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun minimumLinearTextureAlignmentForPixelFormat(format: MTLPixelFormat): Long {
        val sel = ObjCRuntime.sel("minimumLinearTextureAlignmentForPixelFormat:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, format.rawValue) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun minimumTextureBufferAlignmentForPixelFormat(format: MTLPixelFormat): Long {
        val sel = ObjCRuntime.sel("minimumTextureBufferAlignmentForPixelFormat:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, format.rawValue) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun newRenderPipelineStateWithTileDescriptor_options_reflection_error(descriptor: MemorySegment, options: MTLPipelineOption, reflection: MemorySegment, error: MemorySegment): MTLRenderPipelineState? {
        val sel = ObjCRuntime.sel("newRenderPipelineStateWithTileDescriptor:options:reflection:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, options.rawValue, reflection, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLRenderPipelineState() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun newRenderPipelineStateWithTileDescriptor_options_completionHandler(descriptor: MemorySegment, options: MTLPipelineOption, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newRenderPipelineStateWithTileDescriptor:options:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, descriptor, options.rawValue, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun newRenderPipelineStateWithMeshDescriptor_options_reflection_error(descriptor: MemorySegment, options: MTLPipelineOption, reflection: MemorySegment, error: MemorySegment): MTLRenderPipelineState? {
        val sel = ObjCRuntime.sel("newRenderPipelineStateWithMeshDescriptor:options:reflection:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, options.rawValue, reflection, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLRenderPipelineState() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun newRenderPipelineStateWithMeshDescriptor_options_completionHandler(descriptor: MemorySegment, options: MTLPipelineOption, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newRenderPipelineStateWithMeshDescriptor:options:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, descriptor, options.rawValue, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun getDefaultSamplePositions_count(positions: MTLSamplePositionPointer, count: Long): Unit {
        val sel = ObjCRuntime.sel("getDefaultSamplePositions:count:")
        ObjCRuntime.msgSend(null, ptr, sel, positions.segment, count)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun newArgumentEncoderWithArguments(arguments: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newArgumentEncoderWithArguments:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, arguments) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsRasterizationRateMapWithLayerCount(layerCount: Long): Boolean {
        val sel = ObjCRuntime.sel("supportsRasterizationRateMapWithLayerCount:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel, layerCount) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun newRasterizationRateMapWithDescriptor(descriptor: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newRasterizationRateMapWithDescriptor:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun newIndirectCommandBufferWithDescriptor_maxCommandCount_options(descriptor: MemorySegment, maxCount: Long, options: MTLResourceOptions): MemorySegment {
        val sel = ObjCRuntime.sel("newIndirectCommandBufferWithDescriptor:maxCommandCount:options:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, maxCount, options.rawValue) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun newEvent(): MemorySegment {
        val sel = ObjCRuntime.sel("newEvent")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun newSharedEvent(): MemorySegment {
        val sel = ObjCRuntime.sel("newSharedEvent")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun newSharedEventWithHandle(sharedEventHandle: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newSharedEventWithHandle:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, sharedEventHandle) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 17, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1)
    override fun newIOHandleWithURL_error(url: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newIOHandleWithURL:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, url, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun newIOCommandQueueWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newIOCommandQueueWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 17, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 14, deprecatedMinor = 0, deprecatedSubminor = -1)
    override fun newIOHandleWithURL_compressionMethod_error(url: MemorySegment, compressionMethod: MTLIOCompressionMethod, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newIOHandleWithURL:compressionMethod:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, url, compressionMethod.rawValue, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    override fun newIOFileHandleWithURL_error(url: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newIOFileHandleWithURL:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, url, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    override fun newIOFileHandleWithURL_compressionMethod_error(url: MemorySegment, compressionMethod: MTLIOCompressionMethod, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newIOFileHandleWithURL:compressionMethod:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, url, compressionMethod.rawValue, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun sparseTileSizeWithTextureType_pixelFormat_sampleCount(textureType: MTLTextureType, pixelFormat: MTLPixelFormat, sampleCount: Long): MTLSize {
        val sel = ObjCRuntime.sel("sparseTileSizeWithTextureType:pixelFormat:sampleCount:")
        return MTLSize(ObjCRuntime.msgSendStruct(MTLSize.layout, ptr, sel, textureType.rawValue, pixelFormat.rawValue, sampleCount))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun convertSparsePixelRegions_toTileRegions_withTileSize_alignmentMode_numRegions(pixelRegions: MemorySegment, tileRegions: MemorySegment, tileSize: MTLSize, mode: MTLSparseTextureRegionAlignmentMode, numRegions: Long): Unit {
        val sel = ObjCRuntime.sel("convertSparsePixelRegions:toTileRegions:withTileSize:alignmentMode:numRegions:")
        ObjCRuntime.msgSend(null, ptr, sel, pixelRegions, tileRegions, ObjCRuntime.ObjCStructArg(tileSize.segment, MTLSize.layout), mode.rawValue, numRegions)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun convertSparseTileRegions_toPixelRegions_withTileSize_numRegions(tileRegions: MemorySegment, pixelRegions: MemorySegment, tileSize: MTLSize, numRegions: Long): Unit {
        val sel = ObjCRuntime.sel("convertSparseTileRegions:toPixelRegions:withTileSize:numRegions:")
        ObjCRuntime.msgSend(null, ptr, sel, tileRegions, pixelRegions, ObjCRuntime.ObjCStructArg(tileSize.segment, MTLSize.layout), numRegions)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun sparseTileSizeInBytesForSparsePageSize(sparsePageSize: MTLSparsePageSize): Long {
        val sel = ObjCRuntime.sel("sparseTileSizeInBytesForSparsePageSize:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, sparsePageSize.rawValue) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun sparseTileSizeWithTextureType_pixelFormat_sampleCount_sparsePageSize(textureType: MTLTextureType, pixelFormat: MTLPixelFormat, sampleCount: Long, sparsePageSize: MTLSparsePageSize): MTLSize {
        val sel = ObjCRuntime.sel("sparseTileSizeWithTextureType:pixelFormat:sampleCount:sparsePageSize:")
        return MTLSize(ObjCRuntime.msgSendStruct(MTLSize.layout, ptr, sel, textureType.rawValue, pixelFormat.rawValue, sampleCount, sparsePageSize.rawValue))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun newCounterSampleBufferWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newCounterSampleBufferWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun sampleTimestamps_gpuTimestamp(cpuTimestamp: MemorySegment, gpuTimestamp: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("sampleTimestamps:gpuTimestamp:")
        ObjCRuntime.msgSend(null, ptr, sel, cpuTimestamp, gpuTimestamp)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun newArgumentEncoderWithBufferBinding(bufferBinding: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newArgumentEncoderWithBufferBinding:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, bufferBinding) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsCounterSampling(samplingPoint: MTLCounterSamplingPoint): Boolean {
        val sel = ObjCRuntime.sel("supportsCounterSampling:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel, samplingPoint.rawValue) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsVertexAmplificationCount(count: Long): Boolean {
        val sel = ObjCRuntime.sel("supportsVertexAmplificationCount:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel, count) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun newDynamicLibrary_error(library: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newDynamicLibrary:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, library, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun newDynamicLibraryWithURL_error(url: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newDynamicLibraryWithURL:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, url, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun newBinaryArchiveWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newBinaryArchiveWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun accelerationStructureSizesWithDescriptor(descriptor: MemorySegment): MTLAccelerationStructureSizes {
        val sel = ObjCRuntime.sel("accelerationStructureSizesWithDescriptor:")
        return MTLAccelerationStructureSizes(ObjCRuntime.msgSendStruct(MTLAccelerationStructureSizes.layout, ptr, sel, descriptor))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun newAccelerationStructureWithSize(size: Long): MemorySegment {
        val sel = ObjCRuntime.sel("newAccelerationStructureWithSize:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, size) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun newAccelerationStructureWithDescriptor(descriptor: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newAccelerationStructureWithDescriptor:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun heapAccelerationStructureSizeAndAlignWithSize(size: Long): MTLSizeAndAlign {
        val sel = ObjCRuntime.sel("heapAccelerationStructureSizeAndAlignWithSize:")
        return MTLSizeAndAlign(ObjCRuntime.msgSendStruct(MTLSizeAndAlign.layout, ptr, sel, size))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun heapAccelerationStructureSizeAndAlignWithDescriptor(descriptor: MemorySegment): MTLSizeAndAlign {
        val sel = ObjCRuntime.sel("heapAccelerationStructureSizeAndAlignWithDescriptor:")
        return MTLSizeAndAlign(ObjCRuntime.msgSendStruct(MTLSizeAndAlign.layout, ptr, sel, descriptor))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    override fun newResidencySetWithDescriptor_error(desc: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newResidencySetWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, desc, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun tensorSizeAndAlignWithDescriptor(descriptor: MemorySegment): MTLSizeAndAlign {
        val sel = ObjCRuntime.sel("tensorSizeAndAlignWithDescriptor:")
        return MTLSizeAndAlign(ObjCRuntime.msgSendStruct(MTLSizeAndAlign.layout, ptr, sel, descriptor))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newTensorWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newTensorWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    override fun newTensorWithDescriptor_attachments_error(descriptor: MemorySegment, attachments: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newTensorWithDescriptor:attachments:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, attachments, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun functionHandleWithFunction(function: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("functionHandleWithFunction:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, function) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newCommandAllocator(): MemorySegment {
        val sel = ObjCRuntime.sel("newCommandAllocator")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newCommandAllocatorWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newCommandAllocatorWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newMTL4CommandQueue(): MemorySegment {
        val sel = ObjCRuntime.sel("newMTL4CommandQueue")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newMTL4CommandQueueWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newMTL4CommandQueueWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newCommandBuffer(): MemorySegment {
        val sel = ObjCRuntime.sel("newCommandBuffer")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newArgumentTableWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newArgumentTableWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newTextureViewPoolWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newTextureViewPoolWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newCompilerWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newCompilerWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newArchiveWithURL_error(url: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newArchiveWithURL:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, url, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newPipelineDataSetSerializerWithDescriptor(descriptor: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newPipelineDataSetSerializerWithDescriptor:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newBufferWithLength_options_placementSparsePageSize(length: Long, options: MTLResourceOptions, placementSparsePageSize: MTLSparsePageSize): MemorySegment {
        val sel = ObjCRuntime.sel("newBufferWithLength:options:placementSparsePageSize:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, length, options.rawValue, placementSparsePageSize.rawValue) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newCounterHeapWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newCounterHeapWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun sizeOfCounterHeapEntry(type: MTL4CounterHeapType): Long {
        val sel = ObjCRuntime.sel("sizeOfCounterHeapEntry:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, type.rawValue) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun queryTimestampFrequency(): Long {
        val sel = ObjCRuntime.sel("queryTimestampFrequency")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun functionHandleWithBinaryFunction(function: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("functionHandleWithBinaryFunction:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, function) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun name(): MemorySegment {
        val sel = ObjCRuntime.sel("name")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun registryID(): Long {
        val sel = ObjCRuntime.sel("registryID")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    override fun architecture(): MemorySegment {
        val sel = ObjCRuntime.sel("architecture")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun maxThreadsPerThreadgroup(): MTLSize {
        val sel = ObjCRuntime.sel("maxThreadsPerThreadgroup")
        return MTLSize(ObjCRuntime.msgSendStruct(MTLSize.layout, ptr, sel))
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    override fun isLowPower(): Boolean {
        val sel = ObjCRuntime.sel("isLowPower")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    override fun isHeadless(): Boolean {
        val sel = ObjCRuntime.sel("isHeadless")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    override fun isRemovable(): Boolean {
        val sel = ObjCRuntime.sel("isRemovable")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun hasUnifiedMemory(): Boolean {
        val sel = ObjCRuntime.sel("hasUnifiedMemory")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun recommendedMaxWorkingSetSize(): Long {
        val sel = ObjCRuntime.sel("recommendedMaxWorkingSetSize")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    override fun location(): MTLDeviceLocation {
        val sel = ObjCRuntime.sel("location")
        return MTLDeviceLocation(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    override fun locationNumber(): Long {
        val sel = ObjCRuntime.sel("locationNumber")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    override fun maxTransferRate(): Long {
        val sel = ObjCRuntime.sel("maxTransferRate")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Never supported on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Never supported on Apple Silicon")
    override fun isDepth24Stencil8PixelFormatSupported(): Boolean {
        val sel = ObjCRuntime.sel("isDepth24Stencil8PixelFormatSupported")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun readWriteTextureSupport(): MTLReadWriteTextureTier {
        val sel = ObjCRuntime.sel("readWriteTextureSupport")
        return MTLReadWriteTextureTier(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun argumentBuffersSupport(): MTLArgumentBuffersTier {
        val sel = ObjCRuntime.sel("argumentBuffersSupport")
        return MTLArgumentBuffersTier(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun areRasterOrderGroupsSupported(): Boolean {
        val sel = ObjCRuntime.sel("areRasterOrderGroupsSupported")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun supports32BitFloatFiltering(): Boolean {
        val sel = ObjCRuntime.sel("supports32BitFloatFiltering")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun supports32BitMSAA(): Boolean {
        val sel = ObjCRuntime.sel("supports32BitMSAA")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsQueryTextureLOD(): Boolean {
        val sel = ObjCRuntime.sel("supportsQueryTextureLOD")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsBCTextureCompression(): Boolean {
        val sel = ObjCRuntime.sel("supportsBCTextureCompression")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsPullModelInterpolation(): Boolean {
        val sel = ObjCRuntime.sel("supportsPullModelInterpolation")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    override fun areBarycentricCoordsSupported(): Boolean {
        val sel = ObjCRuntime.sel("areBarycentricCoordsSupported")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsShaderBarycentricCoordinates(): Boolean {
        val sel = ObjCRuntime.sel("supportsShaderBarycentricCoordinates")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun currentAllocatedSize(): Long {
        val sel = ObjCRuntime.sel("currentAllocatedSize")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun maxThreadgroupMemoryLength(): Long {
        val sel = ObjCRuntime.sel("maxThreadgroupMemoryLength")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun maxArgumentBufferSamplerCount(): Long {
        val sel = ObjCRuntime.sel("maxArgumentBufferSamplerCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun areProgrammableSamplePositionsSupported(): Boolean {
        val sel = ObjCRuntime.sel("areProgrammableSamplePositionsSupported")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    override fun peerGroupID(): Long {
        val sel = ObjCRuntime.sel("peerGroupID")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    override fun peerIndex(): Int {
        val sel = ObjCRuntime.sel("peerIndex")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_INT, ptr, sel) as Int
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Not applicable on Apple Silicon")
    override fun peerCount(): Int {
        val sel = ObjCRuntime.sel("peerCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_INT, ptr, sel) as Int
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun sparseTileSizeInBytes(): Long {
        val sel = ObjCRuntime.sel("sparseTileSizeInBytes")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun maxBufferLength(): Long {
        val sel = ObjCRuntime.sel("maxBufferLength")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun counterSets(): MemorySegment {
        val sel = ObjCRuntime.sel("counterSets")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsDynamicLibraries(): Boolean {
        val sel = ObjCRuntime.sel("supportsDynamicLibraries")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsRenderDynamicLibraries(): Boolean {
        val sel = ObjCRuntime.sel("supportsRenderDynamicLibraries")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 4, introducedSubminor = -1)
    override fun supportsPlacementSparse(): Boolean {
        val sel = ObjCRuntime.sel("supportsPlacementSparse")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsRaytracing(): Boolean {
        val sel = ObjCRuntime.sel("supportsRaytracing")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsFunctionPointers(): Boolean {
        val sel = ObjCRuntime.sel("supportsFunctionPointers")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsFunctionPointersFromRender(): Boolean {
        val sel = ObjCRuntime.sel("supportsFunctionPointersFromRender")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsRaytracingFromRender(): Boolean {
        val sel = ObjCRuntime.sel("supportsRaytracingFromRender")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun supportsPrimitiveMotionBlur(): Boolean {
        val sel = ObjCRuntime.sel("supportsPrimitiveMotionBlur")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    override fun shouldMaximizeConcurrentCompilation(): Boolean {
        val sel = ObjCRuntime.sel("shouldMaximizeConcurrentCompilation")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    override fun setShouldMaximizeConcurrentCompilation(shouldMaximizeConcurrentCompilation: Boolean): Unit {
        val sel = ObjCRuntime.sel("setShouldMaximizeConcurrentCompilation:")
        ObjCRuntime.msgSend(null, ptr, sel, shouldMaximizeConcurrentCompilation)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 3, introducedSubminor = -1)
    override fun maximumConcurrentCompilationTaskCount(): Long {
        val sel = ObjCRuntime.sel("maximumConcurrentCompilationTaskCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

}

/** Wraps this borrowed native receiver as [MTLDevice] without retaining it. */
fun MemorySegment.asMTLDevice(): MTLDevice = MTLDevicePointerReceiver(this)
