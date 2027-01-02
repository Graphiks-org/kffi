@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: MTLComputeCommandEncoder
 * Inherits protocols: MTLCommandEncoder
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
interface MTLComputeCommandEncoder : MTLCommandEncoder {
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setComputePipelineState(state: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setBufferOffset_atIndex(offset: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    fun setBuffer_offset_attributeStride_atIndex(buffer: MemorySegment, offset: Long, stride: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    fun setBuffers_offsets_attributeStrides_withRange(buffers: MemorySegment, offsets: MemorySegment, strides: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    fun setBufferOffset_attributeStride_atIndex(offset: Long, stride: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    fun setBytes_length_attributeStride_atIndex(bytes: MemorySegment, length: Long, stride: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setVisibleFunctionTable_atBufferIndex(visibleFunctionTable: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setVisibleFunctionTables_withBufferRange(visibleFunctionTables: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setIntersectionFunctionTable_atBufferIndex(intersectionFunctionTable: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setIntersectionFunctionTables_withBufferRange(intersectionFunctionTables: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun setAccelerationStructure_atBufferIndex(accelerationStructure: MemorySegment, bufferIndex: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setTexture_atIndex(texture: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setTextures_withRange(textures: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setThreadgroupMemoryLength_atIndex(length: Long, index: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun setImageblockWidth_height(width: Long, height: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun setStageInRegion(region: MTLRegion): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun setStageInRegionWithIndirectBuffer_indirectBufferOffset(indirectBuffer: MemorySegment, indirectBufferOffset: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun dispatchThreadgroups_threadsPerThreadgroup(threadgroupsPerGrid: MTLSize, threadsPerThreadgroup: MTLSize): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun dispatchThreadgroupsWithIndirectBuffer_indirectBufferOffset_threadsPerThreadgroup(indirectBuffer: MemorySegment, indirectBufferOffset: Long, threadsPerThreadgroup: MTLSize): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun dispatchThreads_threadsPerThreadgroup(threadsPerGrid: MTLSize, threadsPerThreadgroup: MTLSize): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun updateFence(fence: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun waitForFence(fence: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun useResource_usage(resource: MemorySegment, usage: MTLResourceUsage): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun useResources_count_usage(resources: MemorySegment, count: Long, usage: MTLResourceUsage): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun useHeap(heap: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun useHeaps_count(heaps: MemorySegment, count: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun executeCommandsInBuffer_withRange(indirectCommandBuffer: MemorySegment, executionRange: NSRange): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun executeCommandsInBuffer_indirectBuffer_indirectBufferOffset(indirectCommandbuffer: MemorySegment, indirectRangeBuffer: MemorySegment, indirectBufferOffset: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun memoryBarrierWithScope(scope: MTLBarrierScope): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun memoryBarrierWithResources_count(resources: MemorySegment, count: Long): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    fun sampleCountersInBuffer_atSampleIndex_withBarrier(sampleBuffer: MemorySegment, sampleIndex: Long, barrier: Boolean): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    fun dispatchType(): MTLDispatchType

}

/**
 * Generated adapter for a borrowed Objective-C receiver conforming to [MTLComputeCommandEncoder].
 * The caller owns the native pointer lifetime and must not retain this adapter past it.
 */
private class MTLComputeCommandEncoderPointerReceiver(private val ptr: MemorySegment) : MTLComputeCommandEncoder, ObjCTypedReturnReceiver {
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
    override fun setComputePipelineState(state: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("setComputePipelineState:")
        ObjCRuntime.msgSend(null, ptr, sel, state)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setBytes_length_atIndex(bytes: MemorySegment, length: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setBytes:length:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, bytes, length, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setBuffer_offset_atIndex(buffer: MemorySegment, offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setBuffer:offset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setBufferOffset_atIndex(offset: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setBufferOffset:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, offset, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setBuffers_offsets_withRange(buffers: MemorySegment, offsets: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setBuffers:offsets:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, buffers, offsets, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    override fun setBuffer_offset_attributeStride_atIndex(buffer: MemorySegment, offset: Long, stride: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setBuffer:offset:attributeStride:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, offset, stride, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    override fun setBuffers_offsets_attributeStrides_withRange(buffers: MemorySegment, offsets: MemorySegment, strides: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setBuffers:offsets:attributeStrides:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, buffers, offsets, strides, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    override fun setBufferOffset_attributeStride_atIndex(offset: Long, stride: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setBufferOffset:attributeStride:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, offset, stride, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    override fun setBytes_length_attributeStride_atIndex(bytes: MemorySegment, length: Long, stride: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setBytes:length:attributeStride:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, bytes, length, stride, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setVisibleFunctionTable_atBufferIndex(visibleFunctionTable: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setVisibleFunctionTable:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, visibleFunctionTable, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setVisibleFunctionTables_withBufferRange(visibleFunctionTables: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setVisibleFunctionTables:withBufferRange:")
        ObjCRuntime.msgSend(null, ptr, sel, visibleFunctionTables, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setIntersectionFunctionTable_atBufferIndex(intersectionFunctionTable: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setIntersectionFunctionTable:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, intersectionFunctionTable, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setIntersectionFunctionTables_withBufferRange(intersectionFunctionTables: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setIntersectionFunctionTables:withBufferRange:")
        ObjCRuntime.msgSend(null, ptr, sel, intersectionFunctionTables, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun setAccelerationStructure_atBufferIndex(accelerationStructure: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setAccelerationStructure:atBufferIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, accelerationStructure, bufferIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setTexture_atIndex(texture: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setTexture:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, texture, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setTextures_withRange(textures: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setTextures:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, textures, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setSamplerState_atIndex(sampler: MemorySegment, index: Long): Unit {
        val sel = ObjCRuntime.sel("setSamplerState:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setSamplerStates_withRange(samplers: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setSamplerStates:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setSamplerState_lodMinClamp_lodMaxClamp_atIndex(sampler: MemorySegment, lodMinClamp: Float, lodMaxClamp: Float, index: Long): Unit {
        val sel = ObjCRuntime.sel("setSamplerState:lodMinClamp:lodMaxClamp:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, sampler, lodMinClamp, lodMaxClamp, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setSamplerStates_lodMinClamps_lodMaxClamps_withRange(samplers: MemorySegment, lodMinClamps: MemorySegment, lodMaxClamps: MemorySegment, range: NSRange): Unit {
        val sel = ObjCRuntime.sel("setSamplerStates:lodMinClamps:lodMaxClamps:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, samplers, lodMinClamps, lodMaxClamps, ObjCRuntime.ObjCStructArg(range.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setThreadgroupMemoryLength_atIndex(length: Long, index: Long): Unit {
        val sel = ObjCRuntime.sel("setThreadgroupMemoryLength:atIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, length, index)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun setImageblockWidth_height(width: Long, height: Long): Unit {
        val sel = ObjCRuntime.sel("setImageblockWidth:height:")
        ObjCRuntime.msgSend(null, ptr, sel, width, height)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun setStageInRegion(region: MTLRegion): Unit {
        val sel = ObjCRuntime.sel("setStageInRegion:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(region.segment, MTLRegion.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun setStageInRegionWithIndirectBuffer_indirectBufferOffset(indirectBuffer: MemorySegment, indirectBufferOffset: Long): Unit {
        val sel = ObjCRuntime.sel("setStageInRegionWithIndirectBuffer:indirectBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, indirectBuffer, indirectBufferOffset)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun dispatchThreadgroups_threadsPerThreadgroup(threadgroupsPerGrid: MTLSize, threadsPerThreadgroup: MTLSize): Unit {
        val sel = ObjCRuntime.sel("dispatchThreadgroups:threadsPerThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(threadgroupsPerGrid.segment, MTLSize.layout), ObjCRuntime.ObjCStructArg(threadsPerThreadgroup.segment, MTLSize.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun dispatchThreadgroupsWithIndirectBuffer_indirectBufferOffset_threadsPerThreadgroup(indirectBuffer: MemorySegment, indirectBufferOffset: Long, threadsPerThreadgroup: MTLSize): Unit {
        val sel = ObjCRuntime.sel("dispatchThreadgroupsWithIndirectBuffer:indirectBufferOffset:threadsPerThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, indirectBuffer, indirectBufferOffset, ObjCRuntime.ObjCStructArg(threadsPerThreadgroup.segment, MTLSize.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun dispatchThreads_threadsPerThreadgroup(threadsPerGrid: MTLSize, threadsPerThreadgroup: MTLSize): Unit {
        val sel = ObjCRuntime.sel("dispatchThreads:threadsPerThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(threadsPerGrid.segment, MTLSize.layout), ObjCRuntime.ObjCStructArg(threadsPerThreadgroup.segment, MTLSize.layout))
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

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun useResource_usage(resource: MemorySegment, usage: MTLResourceUsage): Unit {
        val sel = ObjCRuntime.sel("useResource:usage:")
        ObjCRuntime.msgSend(null, ptr, sel, resource, usage.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun useResources_count_usage(resources: MemorySegment, count: Long, usage: MTLResourceUsage): Unit {
        val sel = ObjCRuntime.sel("useResources:count:usage:")
        ObjCRuntime.msgSend(null, ptr, sel, resources, count, usage.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun useHeap(heap: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("useHeap:")
        ObjCRuntime.msgSend(null, ptr, sel, heap)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun useHeaps_count(heaps: MemorySegment, count: Long): Unit {
        val sel = ObjCRuntime.sel("useHeaps:count:")
        ObjCRuntime.msgSend(null, ptr, sel, heaps, count)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun executeCommandsInBuffer_withRange(indirectCommandBuffer: MemorySegment, executionRange: NSRange): Unit {
        val sel = ObjCRuntime.sel("executeCommandsInBuffer:withRange:")
        ObjCRuntime.msgSend(null, ptr, sel, indirectCommandBuffer, ObjCRuntime.ObjCStructArg(executionRange.segment, NSRange.layout))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun executeCommandsInBuffer_indirectBuffer_indirectBufferOffset(indirectCommandbuffer: MemorySegment, indirectRangeBuffer: MemorySegment, indirectBufferOffset: Long): Unit {
        val sel = ObjCRuntime.sel("executeCommandsInBuffer:indirectBuffer:indirectBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, indirectCommandbuffer, indirectRangeBuffer, indirectBufferOffset)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun memoryBarrierWithScope(scope: MTLBarrierScope): Unit {
        val sel = ObjCRuntime.sel("memoryBarrierWithScope:")
        ObjCRuntime.msgSend(null, ptr, sel, scope.rawValue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun memoryBarrierWithResources_count(resources: MemorySegment, count: Long): Unit {
        val sel = ObjCRuntime.sel("memoryBarrierWithResources:count:")
        ObjCRuntime.msgSend(null, ptr, sel, resources, count)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    override fun sampleCountersInBuffer_atSampleIndex_withBarrier(sampleBuffer: MemorySegment, sampleIndex: Long, barrier: Boolean): Unit {
        val sel = ObjCRuntime.sel("sampleCountersInBuffer:atSampleIndex:withBarrier:")
        ObjCRuntime.msgSend(null, ptr, sel, sampleBuffer, sampleIndex, barrier)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    override fun dispatchType(): MTLDispatchType {
        val sel = ObjCRuntime.sel("dispatchType")
        return MTLDispatchType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }

}

/** Wraps this borrowed native receiver as [MTLComputeCommandEncoder] without retaining it. */
fun MemorySegment.asMTLComputeCommandEncoder(): MTLComputeCommandEncoder = MTLComputeCommandEncoderPointerReceiver(this)

/**
 * Unwraps the borrowed native pointer behind this [MTLComputeCommandEncoder].
 * Does not transfer ownership: the caller keeps the native lifetime rules.
 * Foreign implementations that do not wrap a native receiver are rejected.
 */
fun MTLComputeCommandEncoder.asMemorySegment(): MemorySegment =
    (this as? ObjCTypedReturnReceiver)?.objcTypedReturnPointer
        ?: throw IllegalArgumentException("Object does not wrap a native MTLComputeCommandEncoder receiver")
