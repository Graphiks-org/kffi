@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTL4RenderPipelineDescriptor
 * Superclass: MTL4PipelineDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
open class MTL4RenderPipelineDescriptor(override val ptr: MemorySegment) : MTL4PipelineDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTL4RenderPipelineDescriptor") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun reset(): Unit {
        val sel = ObjCRuntime.sel("reset")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    // @property vertexFunctionDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun vertexFunctionDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("vertexFunctionDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setVertexFunctionDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setVertexFunctionDescriptor:")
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

    // @property vertexDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun vertexDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("vertexDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setVertexDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setVertexDescriptor:")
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

    // @property inputPrimitiveTopology
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun inputPrimitiveTopology(): MTLPrimitiveTopologyClass {
        val sel = ObjCRuntime.sel("inputPrimitiveTopology")
        return MTLPrimitiveTopologyClass(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInputPrimitiveTopology(value: MTLPrimitiveTopologyClass) {
        val sel = ObjCRuntime.sel("setInputPrimitiveTopology:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property vertexStaticLinkingDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun vertexStaticLinkingDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("vertexStaticLinkingDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setVertexStaticLinkingDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setVertexStaticLinkingDescriptor:")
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

    // @property supportVertexBinaryLinking
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun supportVertexBinaryLinking(): Boolean {
        val sel = ObjCRuntime.sel("supportVertexBinaryLinking")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setSupportVertexBinaryLinking(value: Boolean) {
        val sel = ObjCRuntime.sel("setSupportVertexBinaryLinking:")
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
