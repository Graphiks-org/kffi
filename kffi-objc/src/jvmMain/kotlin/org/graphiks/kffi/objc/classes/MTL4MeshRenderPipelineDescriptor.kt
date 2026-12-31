@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTL4MeshRenderPipelineDescriptor
 * Superclass: MTL4PipelineDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
open class MTL4MeshRenderPipelineDescriptor(override val ptr: MemorySegment) : MTL4PipelineDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTL4MeshRenderPipelineDescriptor") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun reset(): Unit {
        val sel = ObjCRuntime.sel("reset")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    // @property objectFunctionDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun objectFunctionDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("objectFunctionDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setObjectFunctionDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setObjectFunctionDescriptor:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property meshFunctionDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun meshFunctionDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("meshFunctionDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMeshFunctionDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setMeshFunctionDescriptor:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property fragmentFunctionDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun fragmentFunctionDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("fragmentFunctionDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setFragmentFunctionDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setFragmentFunctionDescriptor:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxTotalThreadsPerObjectThreadgroup
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun maxTotalThreadsPerObjectThreadgroup(): Long {
        val sel = ObjCRuntime.sel("maxTotalThreadsPerObjectThreadgroup")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxTotalThreadsPerObjectThreadgroup(value: Long) {
        val sel = ObjCRuntime.sel("setMaxTotalThreadsPerObjectThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxTotalThreadsPerMeshThreadgroup
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun maxTotalThreadsPerMeshThreadgroup(): Long {
        val sel = ObjCRuntime.sel("maxTotalThreadsPerMeshThreadgroup")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxTotalThreadsPerMeshThreadgroup(value: Long) {
        val sel = ObjCRuntime.sel("setMaxTotalThreadsPerMeshThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property requiredThreadsPerObjectThreadgroup
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun requiredThreadsPerObjectThreadgroup(): MTLSize {
        val sel = ObjCRuntime.sel("requiredThreadsPerObjectThreadgroup")
        return MTLSize(ObjCRuntime.msgSendStruct(MTLSize.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setRequiredThreadsPerObjectThreadgroup(value: MTLSize) {
        val sel = ObjCRuntime.sel("setRequiredThreadsPerObjectThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTLSize.layout))
    }

    // @property requiredThreadsPerMeshThreadgroup
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun requiredThreadsPerMeshThreadgroup(): MTLSize {
        val sel = ObjCRuntime.sel("requiredThreadsPerMeshThreadgroup")
        return MTLSize(ObjCRuntime.msgSendStruct(MTLSize.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setRequiredThreadsPerMeshThreadgroup(value: MTLSize) {
        val sel = ObjCRuntime.sel("setRequiredThreadsPerMeshThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTLSize.layout))
    }

    // @property objectThreadgroupSizeIsMultipleOfThreadExecutionWidth
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun objectThreadgroupSizeIsMultipleOfThreadExecutionWidth(): Boolean {
        val sel = ObjCRuntime.sel("objectThreadgroupSizeIsMultipleOfThreadExecutionWidth")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setObjectThreadgroupSizeIsMultipleOfThreadExecutionWidth(value: Boolean) {
        val sel = ObjCRuntime.sel("setObjectThreadgroupSizeIsMultipleOfThreadExecutionWidth:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property meshThreadgroupSizeIsMultipleOfThreadExecutionWidth
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun meshThreadgroupSizeIsMultipleOfThreadExecutionWidth(): Boolean {
        val sel = ObjCRuntime.sel("meshThreadgroupSizeIsMultipleOfThreadExecutionWidth")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMeshThreadgroupSizeIsMultipleOfThreadExecutionWidth(value: Boolean) {
        val sel = ObjCRuntime.sel("setMeshThreadgroupSizeIsMultipleOfThreadExecutionWidth:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property payloadMemoryLength
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun payloadMemoryLength(): Long {
        val sel = ObjCRuntime.sel("payloadMemoryLength")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setPayloadMemoryLength(value: Long) {
        val sel = ObjCRuntime.sel("setPayloadMemoryLength:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxTotalThreadgroupsPerMeshGrid
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun maxTotalThreadgroupsPerMeshGrid(): Long {
        val sel = ObjCRuntime.sel("maxTotalThreadgroupsPerMeshGrid")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxTotalThreadgroupsPerMeshGrid(value: Long) {
        val sel = ObjCRuntime.sel("setMaxTotalThreadgroupsPerMeshGrid:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property rasterSampleCount
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun rasterSampleCount(): Long {
        val sel = ObjCRuntime.sel("rasterSampleCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setRasterSampleCount(value: Long) {
        val sel = ObjCRuntime.sel("setRasterSampleCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property alphaToCoverageState
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun alphaToCoverageState(): MTL4AlphaToCoverageState {
        val sel = ObjCRuntime.sel("alphaToCoverageState")
        return MTL4AlphaToCoverageState(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setAlphaToCoverageState(value: MTL4AlphaToCoverageState) {
        val sel = ObjCRuntime.sel("setAlphaToCoverageState:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property alphaToOneState
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun alphaToOneState(): MTL4AlphaToOneState {
        val sel = ObjCRuntime.sel("alphaToOneState")
        return MTL4AlphaToOneState(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setAlphaToOneState(value: MTL4AlphaToOneState) {
        val sel = ObjCRuntime.sel("setAlphaToOneState:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property rasterizationEnabled
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun isRasterizationEnabled(): Boolean {
        val sel = ObjCRuntime.sel("isRasterizationEnabled")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setRasterizationEnabled(value: Boolean) {
        val sel = ObjCRuntime.sel("setRasterizationEnabled:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxVertexAmplificationCount
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun maxVertexAmplificationCount(): Long {
        val sel = ObjCRuntime.sel("maxVertexAmplificationCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxVertexAmplificationCount(value: Long) {
        val sel = ObjCRuntime.sel("setMaxVertexAmplificationCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property colorAttachments
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun colorAttachments(): MemorySegment {
        val sel = ObjCRuntime.sel("colorAttachments")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    // @property objectStaticLinkingDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun objectStaticLinkingDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("objectStaticLinkingDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setObjectStaticLinkingDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setObjectStaticLinkingDescriptor:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property meshStaticLinkingDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun meshStaticLinkingDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("meshStaticLinkingDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMeshStaticLinkingDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setMeshStaticLinkingDescriptor:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property fragmentStaticLinkingDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun fragmentStaticLinkingDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("fragmentStaticLinkingDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setFragmentStaticLinkingDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setFragmentStaticLinkingDescriptor:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property supportObjectBinaryLinking
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun supportObjectBinaryLinking(): Boolean {
        val sel = ObjCRuntime.sel("supportObjectBinaryLinking")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setSupportObjectBinaryLinking(value: Boolean) {
        val sel = ObjCRuntime.sel("setSupportObjectBinaryLinking:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property supportMeshBinaryLinking
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun supportMeshBinaryLinking(): Boolean {
        val sel = ObjCRuntime.sel("supportMeshBinaryLinking")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setSupportMeshBinaryLinking(value: Boolean) {
        val sel = ObjCRuntime.sel("setSupportMeshBinaryLinking:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property supportFragmentBinaryLinking
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun supportFragmentBinaryLinking(): Boolean {
        val sel = ObjCRuntime.sel("supportFragmentBinaryLinking")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setSupportFragmentBinaryLinking(value: Boolean) {
        val sel = ObjCRuntime.sel("setSupportFragmentBinaryLinking:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property colorAttachmentMappingState
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun colorAttachmentMappingState(): MTL4LogicalToPhysicalColorAttachmentMappingState {
        val sel = ObjCRuntime.sel("colorAttachmentMappingState")
        return MTL4LogicalToPhysicalColorAttachmentMappingState(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setColorAttachmentMappingState(value: MTL4LogicalToPhysicalColorAttachmentMappingState) {
        val sel = ObjCRuntime.sel("setColorAttachmentMappingState:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property supportIndirectCommandBuffers
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun supportIndirectCommandBuffers(): MTL4IndirectCommandBufferSupportState {
        val sel = ObjCRuntime.sel("supportIndirectCommandBuffers")
        return MTL4IndirectCommandBufferSupportState(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setSupportIndirectCommandBuffers(value: MTL4IndirectCommandBufferSupportState) {
        val sel = ObjCRuntime.sel("setSupportIndirectCommandBuffers:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

}
