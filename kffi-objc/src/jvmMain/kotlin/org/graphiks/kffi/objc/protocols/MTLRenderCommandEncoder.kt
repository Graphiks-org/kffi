@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: MTLRenderCommandEncoder
 * Inherits protocols: MTLCommandEncoder
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
interface MTLRenderCommandEncoder : MTLCommandEncoder {
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setRenderPipelineState(pipelineState: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setVertexBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setVertexBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setVertexBufferOffset_atIndex(offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setVertexBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    fun setVertexBuffer_offset_attributeStride_atIndex(buffer: MemorySegment, offset: Long, stride: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    fun setVertexBuffers_offsets_attributeStrides_withRange(buffers: MemorySegment, offsets: MemorySegment, strides: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    fun setVertexBufferOffset_attributeStride_atIndex(offset: Long, stride: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    fun setVertexBytes_length_attributeStride_atIndex(bytes: MemorySegment, length: Long, stride: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setVertexTexture_atIndex(texture: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setVertexTextures_withRange(textures: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setVertexSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setVertexSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setVertexSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setVertexSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setVertexVisibleFunctionTable_atBufferIndex(functionTable: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setVertexVisibleFunctionTables_withBufferRange(functionTables: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setVertexIntersectionFunctionTable_atBufferIndex(intersectionFunctionTable: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setVertexIntersectionFunctionTables_withBufferRange(intersectionFunctionTables: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setVertexAccelerationStructure_atBufferIndex(accelerationStructure: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setViewport(viewport: MTLViewport): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setViewports_count(viewports: MemorySegment, count: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setFrontFacingWinding(frontFacingWinding: MTLWinding): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setVertexAmplificationCount_viewMappings(count: Long, viewMappings: MTLVertexAmplificationViewMappingPointer): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setCullMode(cullMode: MTLCullMode): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setDepthClipMode(depthClipMode: MTLDepthClipMode): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setDepthBias_slopeScale_clamp(depthBias: Float, slopeScale: Float, clamp: Float): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun setDepthTestMinBound_maxBound(minBound: Float, maxBound: Float): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setScissorRect(rect: MTLScissorRect): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setScissorRects_count(scissorRects: MemorySegment, count: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setTriangleFillMode(fillMode: MTLTriangleFillMode): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setFragmentBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setFragmentBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setFragmentBufferOffset_atIndex(offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setFragmentBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setFragmentTexture_atIndex(texture: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setFragmentTextures_withRange(textures: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setFragmentSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setFragmentSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setFragmentSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setFragmentSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setFragmentVisibleFunctionTable_atBufferIndex(functionTable: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setFragmentVisibleFunctionTables_withBufferRange(functionTables: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setFragmentIntersectionFunctionTable_atBufferIndex(intersectionFunctionTable: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setFragmentIntersectionFunctionTables_withBufferRange(intersectionFunctionTables: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setFragmentAccelerationStructure_atBufferIndex(accelerationStructure: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setBlendColorRed_green_blue_alpha(red: Float, green: Float, blue: Float, alpha: Float): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setDepthStencilState(depthStencilState: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setStencilReferenceValue(referenceValue: Int): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setStencilFrontReferenceValue_backReferenceValue(frontReferenceValue: Int, backReferenceValue: Int): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setVisibilityResultMode_offset(mode: MTLVisibilityResultMode, offset: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun setColorStoreAction_atIndex(storeAction: MTLStoreAction, colorAttachmentIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun setDepthStoreAction(storeAction: MTLStoreAction): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun setStencilStoreAction(storeAction: MTLStoreAction): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    fun setColorStoreActionOptions_atIndex(storeActionOptions: MTLStoreActionOptions, colorAttachmentIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    fun setDepthStoreActionOptions(storeActionOptions: MTLStoreActionOptions): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    fun setStencilStoreActionOptions(storeActionOptions: MTLStoreActionOptions): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setObjectBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setObjectBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setObjectBufferOffset_atIndex(offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setObjectBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setObjectTexture_atIndex(texture: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setObjectTextures_withRange(textures: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setObjectSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setObjectSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setObjectSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setObjectSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setObjectThreadgroupMemoryLength_atIndex(length: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setMeshBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setMeshBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setMeshBufferOffset_atIndex(offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setMeshBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setMeshTexture_atIndex(texture: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setMeshTextures_withRange(textures: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setMeshSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setMeshSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setMeshSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun setMeshSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun drawMeshThreadgroups_threadsPerObjectThreadgroup_threadsPerMeshThreadgroup(threadgroupsPerGrid: MTLSize, threadsPerObjectThreadgroup: MTLSize, threadsPerMeshThreadgroup: MTLSize): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun drawMeshThreads_threadsPerObjectThreadgroup_threadsPerMeshThreadgroup(threadsPerGrid: MTLSize, threadsPerObjectThreadgroup: MTLSize, threadsPerMeshThreadgroup: MTLSize): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun drawMeshThreadgroupsWithIndirectBuffer_indirectBufferOffset_threadsPerObjectThreadgroup_threadsPerMeshThreadgroup(indirectBuffer: MemorySegment, indirectBufferOffset: Long, threadsPerObjectThreadgroup: MTLSize, threadsPerMeshThreadgroup: MTLSize): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun drawPrimitives_vertexStart_vertexCount_instanceCount(primitiveType: MTLPrimitiveType, vertexStart: Long, vertexCount: Long, instanceCount: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun drawPrimitives_vertexStart_vertexCount(primitiveType: MTLPrimitiveType, vertexStart: Long, vertexCount: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun drawIndexedPrimitives_indexCount_indexType_indexBuffer_indexBufferOffset_instanceCount(primitiveType: MTLPrimitiveType, indexCount: Long, indexType: MTLIndexType, indexBuffer: MemorySegment, indexBufferOffset: Long, instanceCount: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun drawIndexedPrimitives_indexCount_indexType_indexBuffer_indexBufferOffset(primitiveType: MTLPrimitiveType, indexCount: Long, indexType: MTLIndexType, indexBuffer: MemorySegment, indexBufferOffset: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun drawPrimitives_vertexStart_vertexCount_instanceCount_baseInstance(primitiveType: MTLPrimitiveType, vertexStart: Long, vertexCount: Long, instanceCount: Long, baseInstance: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun drawIndexedPrimitives_indexCount_indexType_indexBuffer_indexBufferOffset_instanceCount_baseVertex_baseInstance(primitiveType: MTLPrimitiveType, indexCount: Long, indexType: MTLIndexType, indexBuffer: MemorySegment, indexBufferOffset: Long, instanceCount: Long, baseVertex: Long, baseInstance: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun drawPrimitives_indirectBuffer_indirectBufferOffset(primitiveType: MTLPrimitiveType, indirectBuffer: MemorySegment, indirectBufferOffset: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun drawIndexedPrimitives_indexType_indexBuffer_indexBufferOffset_indirectBuffer_indirectBufferOffset(primitiveType: MTLPrimitiveType, indexType: MTLIndexType, indexBuffer: MemorySegment, indexBufferOffset: Long, indirectBuffer: MemorySegment, indirectBufferOffset: Long): Unit

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 14, deprecatedSubminor = -1)
    fun textureBarrier(): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun updateFence_afterStages(fence: MemorySegment, stages: MTLRenderStages): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun waitForFence_beforeStages(fence: MemorySegment, stages: MTLRenderStages): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun setTessellationFactorBuffer_offset_instanceStride(buffer: MemorySegment, offset: Long, instanceStride: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun setTessellationFactorScale(scale: Float): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun drawPatches_patchStart_patchCount_patchIndexBuffer_patchIndexBufferOffset_instanceCount_baseInstance(numberOfPatchControlPoints: Long, patchStart: Long, patchCount: Long, patchIndexBuffer: MemorySegment, patchIndexBufferOffset: Long, instanceCount: Long, baseInstance: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun drawPatches_patchIndexBuffer_patchIndexBufferOffset_indirectBuffer_indirectBufferOffset(numberOfPatchControlPoints: Long, patchIndexBuffer: MemorySegment, patchIndexBufferOffset: Long, indirectBuffer: MemorySegment, indirectBufferOffset: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun drawIndexedPatches_patchStart_patchCount_patchIndexBuffer_patchIndexBufferOffset_controlPointIndexBuffer_controlPointIndexBufferOffset_instanceCount_baseInstance(numberOfPatchControlPoints: Long, patchStart: Long, patchCount: Long, patchIndexBuffer: MemorySegment, patchIndexBufferOffset: Long, controlPointIndexBuffer: MemorySegment, controlPointIndexBufferOffset: Long, instanceCount: Long, baseInstance: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun drawIndexedPatches_patchIndexBuffer_patchIndexBufferOffset_controlPointIndexBuffer_controlPointIndexBufferOffset_indirectBuffer_indirectBufferOffset(numberOfPatchControlPoints: Long, patchIndexBuffer: MemorySegment, patchIndexBufferOffset: Long, controlPointIndexBuffer: MemorySegment, controlPointIndexBufferOffset: Long, indirectBuffer: MemorySegment, indirectBufferOffset: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setTileBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setTileBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setTileBufferOffset_atIndex(offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setTileBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setTileTexture_atIndex(texture: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setTileTextures_withRange(textures: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setTileSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setTileSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setTileSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setTileSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setTileVisibleFunctionTable_atBufferIndex(functionTable: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setTileVisibleFunctionTables_withBufferRange(functionTables: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setTileIntersectionFunctionTable_atBufferIndex(intersectionFunctionTable: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setTileIntersectionFunctionTables_withBufferRange(intersectionFunctionTables: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setTileAccelerationStructure_atBufferIndex(accelerationStructure: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun dispatchThreadsPerTile(threadsPerTile: MTLSize): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setThreadgroupMemoryLength_offset_atIndex(length: Long, offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    fun useResource_usage(resource: MemorySegment, usage: MTLResourceUsage): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    fun useResources_count_usage(resources: MemorySegment, count: Long, usage: MTLResourceUsage): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun useResource_usage_stages(resource: MemorySegment, usage: MTLResourceUsage, stages: MTLRenderStages): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun useResources_count_usage_stages(resources: MemorySegment, count: Long, usage: MTLResourceUsage, stages: MTLRenderStages): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    fun useHeap(heap: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    fun useHeaps_count(heaps: MemorySegment, count: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun useHeap_stages(heap: MemorySegment, stages: MTLRenderStages): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun useHeaps_count_stages(heaps: MemorySegment, count: Long, stages: MTLRenderStages): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun executeCommandsInBuffer_withRange(indirectCommandBuffer: MemorySegment, executionRange: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun executeCommandsInBuffer_indirectBuffer_indirectBufferOffset(indirectCommandbuffer: MemorySegment, indirectRangeBuffer: MemorySegment, indirectBufferOffset: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun memoryBarrierWithScope_afterStages_beforeStages(scope: MTLBarrierScope, after: MTLRenderStages, before: MTLRenderStages): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun memoryBarrierWithResources_count_afterStages_beforeStages(resources: MemorySegment, count: Long, after: MTLRenderStages, before: MTLRenderStages): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun sampleCountersInBuffer_atSampleIndex_withBarrier(sampleBuffer: MemorySegment, sampleIndex: Long, barrier: Boolean): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun setColorAttachmentMap(mapping: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun tileWidth(): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun tileHeight(): Long

}

/**
 * Generated adapter for a borrowed Objective-C receiver conforming to [MTLRenderCommandEncoder].
 * The caller owns the native pointer lifetime and must not retain this adapter past it.
 */
private class MTLRenderCommandEncoderPointerReceiver(private val ptr: MemorySegment) : MTLRenderCommandEncoder, ObjCTypedReturnReceiver {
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

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setRenderPipelineState(pipelineState: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("setRenderPipelineState:")
        ObjCRuntime.msgSend(null, ptr, sel, pipelineState)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setVertexBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexBytes:length:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, bytes, length, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setVertexBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexBuffer:offset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setVertexBufferOffset_atIndex(offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexBufferOffset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setVertexBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setVertexBuffers:offsets:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, buffers, offsets, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    override fun setVertexBuffer_offset_attributeStride_atIndex(buffer: MemorySegment, offset: Long, stride: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexBuffer:offset:attributeStride:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, offset, stride, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    override fun setVertexBuffers_offsets_attributeStrides_withRange(buffers: MemorySegment, offsets: MemorySegment, strides: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setVertexBuffers:offsets:attributeStrides:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, buffers, offsets, strides, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    override fun setVertexBufferOffset_attributeStride_atIndex(offset: Long, stride: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexBufferOffset:attributeStride:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, offset, stride, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    override fun setVertexBytes_length_attributeStride_atIndex(bytes: MemorySegment, length: Long, stride: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexBytes:length:attributeStride:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, bytes, length, stride, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setVertexTexture_atIndex(texture: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexTexture:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, texture, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setVertexTextures_withRange(textures: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setVertexTextures:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, textures, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setVertexSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexSamplerState:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setVertexSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setVertexSamplerStates:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setVertexSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexSamplerState:lodMinClamp:lodMaxClamp:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, lodMinClamp, lodMaxClamp, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setVertexSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setVertexSamplerStates:lodMinClamps:lodMaxClamps:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, lodMinClamps, lodMaxClamps, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setVertexVisibleFunctionTable_atBufferIndex(functionTable: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexVisibleFunctionTable:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, functionTable, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setVertexVisibleFunctionTables_withBufferRange(functionTables: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setVertexVisibleFunctionTables:withBufferRange:")
        ObjCRuntime.msgSend(null, ptr, sel, functionTables, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setVertexIntersectionFunctionTable_atBufferIndex(intersectionFunctionTable: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexIntersectionFunctionTable:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, intersectionFunctionTable, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setVertexIntersectionFunctionTables_withBufferRange(intersectionFunctionTables: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setVertexIntersectionFunctionTables:withBufferRange:")
        ObjCRuntime.msgSend(null, ptr, sel, intersectionFunctionTables, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setVertexAccelerationStructure_atBufferIndex(accelerationStructure: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setVertexAccelerationStructure:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, accelerationStructure, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setViewport(viewport: MTLViewport): Unit {
        val sel = ObjCRuntime.sel("setViewport:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(viewport.segment, MTLViewport.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setViewports_count(viewports: MemorySegment, count: Long): Unit {
        val sel = ObjCRuntime.sel("setViewports:count:")
        ObjCRuntime.msgSend(null, ptr, sel, viewports, count)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setFrontFacingWinding(frontFacingWinding: MTLWinding): Unit {
        val sel = ObjCRuntime.sel("setFrontFacingWinding:")
        ObjCRuntime.msgSend(null, ptr, sel, frontFacingWinding.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setVertexAmplificationCount_viewMappings(count: Long, viewMappings: MTLVertexAmplificationViewMappingPointer): Unit {
        val sel = ObjCRuntime.sel("setVertexAmplificationCount:viewMappings:")
        ObjCRuntime.msgSend(null, ptr, sel, count, viewMappings.segment)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setCullMode(cullMode: MTLCullMode): Unit {
        val sel = ObjCRuntime.sel("setCullMode:")
        ObjCRuntime.msgSend(null, ptr, sel, cullMode.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setDepthClipMode(depthClipMode: MTLDepthClipMode): Unit {
        val sel = ObjCRuntime.sel("setDepthClipMode:")
        ObjCRuntime.msgSend(null, ptr, sel, depthClipMode.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setDepthBias_slopeScale_clamp(depthBias: Float, slopeScale: Float, clamp: Float): Unit {
        val sel = ObjCRuntime.sel("setDepthBias:slopeScale:clamp:")
        ObjCRuntime.msgSend(null, ptr, sel, depthBias, slopeScale, clamp)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun setDepthTestMinBound_maxBound(minBound: Float, maxBound: Float): Unit {
        val sel = ObjCRuntime.sel("setDepthTestMinBound:maxBound:")
        ObjCRuntime.msgSend(null, ptr, sel, minBound, maxBound)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setScissorRect(rect: MTLScissorRect): Unit {
        val sel = ObjCRuntime.sel("setScissorRect:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(rect.segment, MTLScissorRect.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setScissorRects_count(scissorRects: MemorySegment, count: Long): Unit {
        val sel = ObjCRuntime.sel("setScissorRects:count:")
        ObjCRuntime.msgSend(null, ptr, sel, scissorRects, count)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setTriangleFillMode(fillMode: MTLTriangleFillMode): Unit {
        val sel = ObjCRuntime.sel("setTriangleFillMode:")
        ObjCRuntime.msgSend(null, ptr, sel, fillMode.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setFragmentBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setFragmentBytes:length:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, bytes, length, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setFragmentBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setFragmentBuffer:offset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setFragmentBufferOffset_atIndex(offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setFragmentBufferOffset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setFragmentBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setFragmentBuffers:offsets:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, buffers, offsets, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setFragmentTexture_atIndex(texture: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setFragmentTexture:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, texture, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setFragmentTextures_withRange(textures: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setFragmentTextures:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, textures, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setFragmentSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setFragmentSamplerState:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setFragmentSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setFragmentSamplerStates:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setFragmentSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit {
        val sel = ObjCRuntime.sel("setFragmentSamplerState:lodMinClamp:lodMaxClamp:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, lodMinClamp, lodMaxClamp, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setFragmentSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setFragmentSamplerStates:lodMinClamps:lodMaxClamps:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, lodMinClamps, lodMaxClamps, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setFragmentVisibleFunctionTable_atBufferIndex(functionTable: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setFragmentVisibleFunctionTable:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, functionTable, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setFragmentVisibleFunctionTables_withBufferRange(functionTables: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setFragmentVisibleFunctionTables:withBufferRange:")
        ObjCRuntime.msgSend(null, ptr, sel, functionTables, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setFragmentIntersectionFunctionTable_atBufferIndex(intersectionFunctionTable: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setFragmentIntersectionFunctionTable:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, intersectionFunctionTable, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setFragmentIntersectionFunctionTables_withBufferRange(intersectionFunctionTables: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setFragmentIntersectionFunctionTables:withBufferRange:")
        ObjCRuntime.msgSend(null, ptr, sel, intersectionFunctionTables, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setFragmentAccelerationStructure_atBufferIndex(accelerationStructure: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setFragmentAccelerationStructure:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, accelerationStructure, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setBlendColorRed_green_blue_alpha(red: Float, green: Float, blue: Float, alpha: Float): Unit {
        val sel = ObjCRuntime.sel("setBlendColorRed:green:blue:alpha:")
        ObjCRuntime.msgSend(null, ptr, sel, red, green, blue, alpha)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setDepthStencilState(depthStencilState: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("setDepthStencilState:")
        ObjCRuntime.msgSend(null, ptr, sel, depthStencilState)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setStencilReferenceValue(referenceValue: Int): Unit {
        val sel = ObjCRuntime.sel("setStencilReferenceValue:")
        ObjCRuntime.msgSend(null, ptr, sel, referenceValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setStencilFrontReferenceValue_backReferenceValue(frontReferenceValue: Int, backReferenceValue: Int): Unit {
        val sel = ObjCRuntime.sel("setStencilFrontReferenceValue:backReferenceValue:")
        ObjCRuntime.msgSend(null, ptr, sel, frontReferenceValue, backReferenceValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setVisibilityResultMode_offset(mode: MTLVisibilityResultMode, offset: Long): Unit {
        val sel = ObjCRuntime.sel("setVisibilityResultMode:offset:")
        ObjCRuntime.msgSend(null, ptr, sel, mode.rawValue, offset)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun setColorStoreAction_atIndex(storeAction: MTLStoreAction, colorAttachmentIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setColorStoreAction:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, storeAction.rawValue, colorAttachmentIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun setDepthStoreAction(storeAction: MTLStoreAction): Unit {
        val sel = ObjCRuntime.sel("setDepthStoreAction:")
        ObjCRuntime.msgSend(null, ptr, sel, storeAction.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun setStencilStoreAction(storeAction: MTLStoreAction): Unit {
        val sel = ObjCRuntime.sel("setStencilStoreAction:")
        ObjCRuntime.msgSend(null, ptr, sel, storeAction.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    override fun setColorStoreActionOptions_atIndex(storeActionOptions: MTLStoreActionOptions, colorAttachmentIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setColorStoreActionOptions:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, storeActionOptions.rawValue, colorAttachmentIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    override fun setDepthStoreActionOptions(storeActionOptions: MTLStoreActionOptions): Unit {
        val sel = ObjCRuntime.sel("setDepthStoreActionOptions:")
        ObjCRuntime.msgSend(null, ptr, sel, storeActionOptions.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    override fun setStencilStoreActionOptions(storeActionOptions: MTLStoreActionOptions): Unit {
        val sel = ObjCRuntime.sel("setStencilStoreActionOptions:")
        ObjCRuntime.msgSend(null, ptr, sel, storeActionOptions.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setObjectBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setObjectBytes:length:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, bytes, length, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setObjectBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setObjectBuffer:offset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setObjectBufferOffset_atIndex(offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setObjectBufferOffset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setObjectBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setObjectBuffers:offsets:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, buffers, offsets, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setObjectTexture_atIndex(texture: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setObjectTexture:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, texture, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setObjectTextures_withRange(textures: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setObjectTextures:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, textures, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setObjectSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setObjectSamplerState:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setObjectSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setObjectSamplerStates:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setObjectSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit {
        val sel = ObjCRuntime.sel("setObjectSamplerState:lodMinClamp:lodMaxClamp:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, lodMinClamp, lodMaxClamp, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setObjectSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setObjectSamplerStates:lodMinClamps:lodMaxClamps:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, lodMinClamps, lodMaxClamps, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setObjectThreadgroupMemoryLength_atIndex(length: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setObjectThreadgroupMemoryLength:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, length, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setMeshBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setMeshBytes:length:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, bytes, length, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setMeshBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setMeshBuffer:offset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setMeshBufferOffset_atIndex(offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setMeshBufferOffset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setMeshBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setMeshBuffers:offsets:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, buffers, offsets, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setMeshTexture_atIndex(texture: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setMeshTexture:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, texture, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setMeshTextures_withRange(textures: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setMeshTextures:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, textures, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setMeshSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setMeshSamplerState:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setMeshSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setMeshSamplerStates:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setMeshSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit {
        val sel = ObjCRuntime.sel("setMeshSamplerState:lodMinClamp:lodMaxClamp:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, lodMinClamp, lodMaxClamp, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun setMeshSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setMeshSamplerStates:lodMinClamps:lodMaxClamps:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, lodMinClamps, lodMaxClamps, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun drawMeshThreadgroups_threadsPerObjectThreadgroup_threadsPerMeshThreadgroup(threadgroupsPerGrid: MTLSize, threadsPerObjectThreadgroup: MTLSize, threadsPerMeshThreadgroup: MTLSize): Unit {
        val sel = ObjCRuntime.sel("drawMeshThreadgroups:threadsPerObjectThreadgroup:threadsPerMeshThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(threadgroupsPerGrid.segment, MTLSize.layout), ObjCRuntime.ObjCStructArg(threadsPerObjectThreadgroup.segment, MTLSize.layout), ObjCRuntime.ObjCStructArg(threadsPerMeshThreadgroup.segment, MTLSize.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun drawMeshThreads_threadsPerObjectThreadgroup_threadsPerMeshThreadgroup(threadsPerGrid: MTLSize, threadsPerObjectThreadgroup: MTLSize, threadsPerMeshThreadgroup: MTLSize): Unit {
        val sel = ObjCRuntime.sel("drawMeshThreads:threadsPerObjectThreadgroup:threadsPerMeshThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(threadsPerGrid.segment, MTLSize.layout), ObjCRuntime.ObjCStructArg(threadsPerObjectThreadgroup.segment, MTLSize.layout), ObjCRuntime.ObjCStructArg(threadsPerMeshThreadgroup.segment, MTLSize.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun drawMeshThreadgroupsWithIndirectBuffer_indirectBufferOffset_threadsPerObjectThreadgroup_threadsPerMeshThreadgroup(indirectBuffer: MemorySegment, indirectBufferOffset: Long, threadsPerObjectThreadgroup: MTLSize, threadsPerMeshThreadgroup: MTLSize): Unit {
        val sel = ObjCRuntime.sel("drawMeshThreadgroupsWithIndirectBuffer:indirectBufferOffset:threadsPerObjectThreadgroup:threadsPerMeshThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, indirectBuffer, indirectBufferOffset, ObjCRuntime.ObjCStructArg(threadsPerObjectThreadgroup.segment, MTLSize.layout), ObjCRuntime.ObjCStructArg(threadsPerMeshThreadgroup.segment, MTLSize.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun drawPrimitives_vertexStart_vertexCount_instanceCount(primitiveType: MTLPrimitiveType, vertexStart: Long, vertexCount: Long, instanceCount: Long): Unit {
        val sel = ObjCRuntime.sel("drawPrimitives:vertexStart:vertexCount:instanceCount:")
        ObjCRuntime.msgSend(null, ptr, sel, primitiveType.rawValue, vertexStart, vertexCount, instanceCount)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun drawPrimitives_vertexStart_vertexCount(primitiveType: MTLPrimitiveType, vertexStart: Long, vertexCount: Long): Unit {
        val sel = ObjCRuntime.sel("drawPrimitives:vertexStart:vertexCount:")
        ObjCRuntime.msgSend(null, ptr, sel, primitiveType.rawValue, vertexStart, vertexCount)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun drawIndexedPrimitives_indexCount_indexType_indexBuffer_indexBufferOffset_instanceCount(primitiveType: MTLPrimitiveType, indexCount: Long, indexType: MTLIndexType, indexBuffer: MemorySegment, indexBufferOffset: Long, instanceCount: Long): Unit {
        val sel = ObjCRuntime.sel("drawIndexedPrimitives:indexCount:indexType:indexBuffer:indexBufferOffset:instanceCount:")
        ObjCRuntime.msgSend(null, ptr, sel, primitiveType.rawValue, indexCount, indexType.rawValue, indexBuffer, indexBufferOffset, instanceCount)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun drawIndexedPrimitives_indexCount_indexType_indexBuffer_indexBufferOffset(primitiveType: MTLPrimitiveType, indexCount: Long, indexType: MTLIndexType, indexBuffer: MemorySegment, indexBufferOffset: Long): Unit {
        val sel = ObjCRuntime.sel("drawIndexedPrimitives:indexCount:indexType:indexBuffer:indexBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, primitiveType.rawValue, indexCount, indexType.rawValue, indexBuffer, indexBufferOffset)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun drawPrimitives_vertexStart_vertexCount_instanceCount_baseInstance(primitiveType: MTLPrimitiveType, vertexStart: Long, vertexCount: Long, instanceCount: Long, baseInstance: Long): Unit {
        val sel = ObjCRuntime.sel("drawPrimitives:vertexStart:vertexCount:instanceCount:baseInstance:")
        ObjCRuntime.msgSend(null, ptr, sel, primitiveType.rawValue, vertexStart, vertexCount, instanceCount, baseInstance)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun drawIndexedPrimitives_indexCount_indexType_indexBuffer_indexBufferOffset_instanceCount_baseVertex_baseInstance(primitiveType: MTLPrimitiveType, indexCount: Long, indexType: MTLIndexType, indexBuffer: MemorySegment, indexBufferOffset: Long, instanceCount: Long, baseVertex: Long, baseInstance: Long): Unit {
        val sel = ObjCRuntime.sel("drawIndexedPrimitives:indexCount:indexType:indexBuffer:indexBufferOffset:instanceCount:baseVertex:baseInstance:")
        ObjCRuntime.msgSend(null, ptr, sel, primitiveType.rawValue, indexCount, indexType.rawValue, indexBuffer, indexBufferOffset, instanceCount, baseVertex, baseInstance)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun drawPrimitives_indirectBuffer_indirectBufferOffset(primitiveType: MTLPrimitiveType, indirectBuffer: MemorySegment, indirectBufferOffset: Long): Unit {
        val sel = ObjCRuntime.sel("drawPrimitives:indirectBuffer:indirectBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, primitiveType.rawValue, indirectBuffer, indirectBufferOffset)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun drawIndexedPrimitives_indexType_indexBuffer_indexBufferOffset_indirectBuffer_indirectBufferOffset(primitiveType: MTLPrimitiveType, indexType: MTLIndexType, indexBuffer: MemorySegment, indexBufferOffset: Long, indirectBuffer: MemorySegment, indirectBufferOffset: Long): Unit {
        val sel = ObjCRuntime.sel("drawIndexedPrimitives:indexType:indexBuffer:indexBufferOffset:indirectBuffer:indirectBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, primitiveType.rawValue, indexType.rawValue, indexBuffer, indexBufferOffset, indirectBuffer, indirectBufferOffset)
    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 14, deprecatedSubminor = -1)
    override fun textureBarrier(): Unit {
        val sel = ObjCRuntime.sel("textureBarrier")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun updateFence_afterStages(fence: MemorySegment, stages: MTLRenderStages): Unit {
        val sel = ObjCRuntime.sel("updateFence:afterStages:")
        ObjCRuntime.msgSend(null, ptr, sel, fence, stages.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun waitForFence_beforeStages(fence: MemorySegment, stages: MTLRenderStages): Unit {
        val sel = ObjCRuntime.sel("waitForFence:beforeStages:")
        ObjCRuntime.msgSend(null, ptr, sel, fence, stages.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun setTessellationFactorBuffer_offset_instanceStride(buffer: MemorySegment, offset: Long, instanceStride: Long): Unit {
        val sel = ObjCRuntime.sel("setTessellationFactorBuffer:offset:instanceStride:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, offset, instanceStride)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun setTessellationFactorScale(scale: Float): Unit {
        val sel = ObjCRuntime.sel("setTessellationFactorScale:")
        ObjCRuntime.msgSend(null, ptr, sel, scale)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun drawPatches_patchStart_patchCount_patchIndexBuffer_patchIndexBufferOffset_instanceCount_baseInstance(numberOfPatchControlPoints: Long, patchStart: Long, patchCount: Long, patchIndexBuffer: MemorySegment, patchIndexBufferOffset: Long, instanceCount: Long, baseInstance: Long): Unit {
        val sel = ObjCRuntime.sel("drawPatches:patchStart:patchCount:patchIndexBuffer:patchIndexBufferOffset:instanceCount:baseInstance:")
        ObjCRuntime.msgSend(null, ptr, sel, numberOfPatchControlPoints, patchStart, patchCount, patchIndexBuffer, patchIndexBufferOffset, instanceCount, baseInstance)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun drawPatches_patchIndexBuffer_patchIndexBufferOffset_indirectBuffer_indirectBufferOffset(numberOfPatchControlPoints: Long, patchIndexBuffer: MemorySegment, patchIndexBufferOffset: Long, indirectBuffer: MemorySegment, indirectBufferOffset: Long): Unit {
        val sel = ObjCRuntime.sel("drawPatches:patchIndexBuffer:patchIndexBufferOffset:indirectBuffer:indirectBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, numberOfPatchControlPoints, patchIndexBuffer, patchIndexBufferOffset, indirectBuffer, indirectBufferOffset)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun drawIndexedPatches_patchStart_patchCount_patchIndexBuffer_patchIndexBufferOffset_controlPointIndexBuffer_controlPointIndexBufferOffset_instanceCount_baseInstance(numberOfPatchControlPoints: Long, patchStart: Long, patchCount: Long, patchIndexBuffer: MemorySegment, patchIndexBufferOffset: Long, controlPointIndexBuffer: MemorySegment, controlPointIndexBufferOffset: Long, instanceCount: Long, baseInstance: Long): Unit {
        val sel = ObjCRuntime.sel("drawIndexedPatches:patchStart:patchCount:patchIndexBuffer:patchIndexBufferOffset:controlPointIndexBuffer:controlPointIndexBufferOffset:instanceCount:baseInstance:")
        ObjCRuntime.msgSend(null, ptr, sel, numberOfPatchControlPoints, patchStart, patchCount, patchIndexBuffer, patchIndexBufferOffset, controlPointIndexBuffer, controlPointIndexBufferOffset, instanceCount, baseInstance)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun drawIndexedPatches_patchIndexBuffer_patchIndexBufferOffset_controlPointIndexBuffer_controlPointIndexBufferOffset_indirectBuffer_indirectBufferOffset(numberOfPatchControlPoints: Long, patchIndexBuffer: MemorySegment, patchIndexBufferOffset: Long, controlPointIndexBuffer: MemorySegment, controlPointIndexBufferOffset: Long, indirectBuffer: MemorySegment, indirectBufferOffset: Long): Unit {
        val sel = ObjCRuntime.sel("drawIndexedPatches:patchIndexBuffer:patchIndexBufferOffset:controlPointIndexBuffer:controlPointIndexBufferOffset:indirectBuffer:indirectBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, numberOfPatchControlPoints, patchIndexBuffer, patchIndexBufferOffset, controlPointIndexBuffer, controlPointIndexBufferOffset, indirectBuffer, indirectBufferOffset)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setTileBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setTileBytes:length:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, bytes, length, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setTileBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setTileBuffer:offset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setTileBufferOffset_atIndex(offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setTileBufferOffset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setTileBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setTileBuffers:offsets:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, buffers, offsets, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setTileTexture_atIndex(texture: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setTileTexture:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, texture, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setTileTextures_withRange(textures: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setTileTextures:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, textures, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setTileSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setTileSamplerState:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setTileSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setTileSamplerStates:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setTileSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit {
        val sel = ObjCRuntime.sel("setTileSamplerState:lodMinClamp:lodMaxClamp:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, lodMinClamp, lodMaxClamp, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setTileSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setTileSamplerStates:lodMinClamps:lodMaxClamps:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, lodMinClamps, lodMaxClamps, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setTileVisibleFunctionTable_atBufferIndex(functionTable: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setTileVisibleFunctionTable:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, functionTable, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setTileVisibleFunctionTables_withBufferRange(functionTables: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setTileVisibleFunctionTables:withBufferRange:")
        ObjCRuntime.msgSend(null, ptr, sel, functionTables, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setTileIntersectionFunctionTable_atBufferIndex(intersectionFunctionTable: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setTileIntersectionFunctionTable:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, intersectionFunctionTable, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setTileIntersectionFunctionTables_withBufferRange(intersectionFunctionTables: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setTileIntersectionFunctionTables:withBufferRange:")
        ObjCRuntime.msgSend(null, ptr, sel, intersectionFunctionTables, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setTileAccelerationStructure_atBufferIndex(accelerationStructure: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setTileAccelerationStructure:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, accelerationStructure, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun dispatchThreadsPerTile(threadsPerTile: MTLSize): Unit {
        val sel = ObjCRuntime.sel("dispatchThreadsPerTile:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(threadsPerTile.segment, MTLSize.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setThreadgroupMemoryLength_offset_atIndex(length: Long, offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setThreadgroupMemoryLength:offset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, length, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    override fun useResource_usage(resource: MemorySegment, usage: MTLResourceUsage): Unit {
        val sel = ObjCRuntime.sel("useResource:usage:")
        ObjCRuntime.msgSend(null, ptr, sel, resource, usage.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    override fun useResources_count_usage(resources: MemorySegment, count: Long, usage: MTLResourceUsage): Unit {
        val sel = ObjCRuntime.sel("useResources:count:usage:")
        ObjCRuntime.msgSend(null, ptr, sel, resources, count, usage.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun useResource_usage_stages(resource: MemorySegment, usage: MTLResourceUsage, stages: MTLRenderStages): Unit {
        val sel = ObjCRuntime.sel("useResource:usage:stages:")
        ObjCRuntime.msgSend(null, ptr, sel, resource, usage.rawValue, stages.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun useResources_count_usage_stages(resources: MemorySegment, count: Long, usage: MTLResourceUsage, stages: MTLRenderStages): Unit {
        val sel = ObjCRuntime.sel("useResources:count:usage:stages:")
        ObjCRuntime.msgSend(null, ptr, sel, resources, count, usage.rawValue, stages.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    override fun useHeap(heap: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("useHeap:")
        ObjCRuntime.msgSend(null, ptr, sel, heap)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    override fun useHeaps_count(heaps: MemorySegment, count: Long): Unit {
        val sel = ObjCRuntime.sel("useHeaps:count:")
        ObjCRuntime.msgSend(null, ptr, sel, heaps, count)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun useHeap_stages(heap: MemorySegment, stages: MTLRenderStages): Unit {
        val sel = ObjCRuntime.sel("useHeap:stages:")
        ObjCRuntime.msgSend(null, ptr, sel, heap, stages.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun useHeaps_count_stages(heaps: MemorySegment, count: Long, stages: MTLRenderStages): Unit {
        val sel = ObjCRuntime.sel("useHeaps:count:stages:")
        ObjCRuntime.msgSend(null, ptr, sel, heaps, count, stages.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun executeCommandsInBuffer_withRange(indirectCommandBuffer: MemorySegment, executionRange: NSRange): Unit {
        val sel = ObjCRuntime.sel("executeCommandsInBuffer:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, indirectCommandBuffer, ObjCRuntime.ObjCStructArg(executionRange.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun executeCommandsInBuffer_indirectBuffer_indirectBufferOffset(indirectCommandbuffer: MemorySegment, indirectRangeBuffer: MemorySegment, indirectBufferOffset: Long): Unit {
        val sel = ObjCRuntime.sel("executeCommandsInBuffer:indirectBuffer:indirectBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, indirectCommandbuffer, indirectRangeBuffer, indirectBufferOffset)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun memoryBarrierWithScope_afterStages_beforeStages(scope: MTLBarrierScope, after: MTLRenderStages, before: MTLRenderStages): Unit {
        val sel = ObjCRuntime.sel("memoryBarrierWithScope:afterStages:beforeStages:")
        ObjCRuntime.msgSend(null, ptr, sel, scope.rawValue, after.rawValue, before.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun memoryBarrierWithResources_count_afterStages_beforeStages(resources: MemorySegment, count: Long, after: MTLRenderStages, before: MTLRenderStages): Unit {
        val sel = ObjCRuntime.sel("memoryBarrierWithResources:count:afterStages:beforeStages:")
        ObjCRuntime.msgSend(null, ptr, sel, resources, count, after.rawValue, before.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun sampleCountersInBuffer_atSampleIndex_withBarrier(sampleBuffer: MemorySegment, sampleIndex: Long, barrier: Boolean): Unit {
        val sel = ObjCRuntime.sel("sampleCountersInBuffer:atSampleIndex:withBarrier:")
        ObjCRuntime.msgSend(null, ptr, sel, sampleBuffer, sampleIndex, barrier)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun setColorAttachmentMap(mapping: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("setColorAttachmentMap:")
        ObjCRuntime.msgSend(null, ptr, sel, mapping)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun tileWidth(): Long {
        val sel = ObjCRuntime.sel("tileWidth")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun tileHeight(): Long {
        val sel = ObjCRuntime.sel("tileHeight")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

}

/** Wraps this borrowed native receiver as [MTLRenderCommandEncoder] without retaining it. */
fun MemorySegment.asMTLRenderCommandEncoder(): MTLRenderCommandEncoder = MTLRenderCommandEncoderPointerReceiver(this)
