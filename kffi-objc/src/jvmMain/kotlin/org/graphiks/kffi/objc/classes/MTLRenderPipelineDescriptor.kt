@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLRenderPipelineDescriptor
 * Superclass: NSObject
 * Protocols: NSCopying
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
open class MTLRenderPipelineDescriptor(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLRenderPipelineDescriptor") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun reset(): Unit {
        val sel = ObjCRuntime.sel("reset")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    // @property label
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun label(): MemorySegment {
        val sel = ObjCRuntime.sel("label")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setLabel(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setLabel:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    /** Convenience overload — returns Kotlin [String] by converting the NSString via UTF8String. */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun labelAsString(): String = ObjCRuntime.toJavaString(label())

    /** Convenience overload — accepts Kotlin [String] for the NSString property. */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setLabel(value: String) = setLabel(ObjCRuntime.newNSString(Arena.global(), value))

    // @property vertexFunction
    /** @return id<MTLFunction> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun vertexFunction(): MTLFunction? {
        val sel = ObjCRuntime.sel("vertexFunction")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLFunction() }
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setVertexFunction(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setVertexFunction:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property fragmentFunction
    /** @return id<MTLFunction> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun fragmentFunction(): MTLFunction? {
        val sel = ObjCRuntime.sel("fragmentFunction")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLFunction() }
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setFragmentFunction(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setFragmentFunction:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property vertexDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun vertexDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("vertexDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setVertexDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setVertexDescriptor:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property sampleCount
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    open fun sampleCount(): Long {
        val sel = ObjCRuntime.sel("sampleCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 16, deprecatedMinor = 0, deprecatedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1)
    open fun setSampleCount(value: Long) {
        val sel = ObjCRuntime.sel("setSampleCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property rasterSampleCount
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun rasterSampleCount(): Long {
        val sel = ObjCRuntime.sel("rasterSampleCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setRasterSampleCount(value: Long) {
        val sel = ObjCRuntime.sel("setRasterSampleCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property alphaToCoverageEnabled
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun isAlphaToCoverageEnabled(): Boolean {
        val sel = ObjCRuntime.sel("isAlphaToCoverageEnabled")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setAlphaToCoverageEnabled(value: Boolean) {
        val sel = ObjCRuntime.sel("setAlphaToCoverageEnabled:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property alphaToOneEnabled
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun isAlphaToOneEnabled(): Boolean {
        val sel = ObjCRuntime.sel("isAlphaToOneEnabled")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setAlphaToOneEnabled(value: Boolean) {
        val sel = ObjCRuntime.sel("setAlphaToOneEnabled:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property rasterizationEnabled
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun isRasterizationEnabled(): Boolean {
        val sel = ObjCRuntime.sel("isRasterizationEnabled")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setRasterizationEnabled(value: Boolean) {
        val sel = ObjCRuntime.sel("setRasterizationEnabled:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxVertexAmplificationCount
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun maxVertexAmplificationCount(): Long {
        val sel = ObjCRuntime.sel("maxVertexAmplificationCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxVertexAmplificationCount(value: Long) {
        val sel = ObjCRuntime.sel("setMaxVertexAmplificationCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property colorAttachments
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun colorAttachments(): MemorySegment {
        val sel = ObjCRuntime.sel("colorAttachments")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    // @property depthAttachmentPixelFormat
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun depthAttachmentPixelFormat(): MTLPixelFormat {
        val sel = ObjCRuntime.sel("depthAttachmentPixelFormat")
        return MTLPixelFormat(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setDepthAttachmentPixelFormat(value: MTLPixelFormat) {
        val sel = ObjCRuntime.sel("setDepthAttachmentPixelFormat:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property stencilAttachmentPixelFormat
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun stencilAttachmentPixelFormat(): MTLPixelFormat {
        val sel = ObjCRuntime.sel("stencilAttachmentPixelFormat")
        return MTLPixelFormat(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setStencilAttachmentPixelFormat(value: MTLPixelFormat) {
        val sel = ObjCRuntime.sel("setStencilAttachmentPixelFormat:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property inputPrimitiveTopology
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    open fun inputPrimitiveTopology(): MTLPrimitiveTopologyClass {
        val sel = ObjCRuntime.sel("inputPrimitiveTopology")
        return MTLPrimitiveTopologyClass(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    open fun setInputPrimitiveTopology(value: MTLPrimitiveTopologyClass) {
        val sel = ObjCRuntime.sel("setInputPrimitiveTopology:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property tessellationPartitionMode
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun tessellationPartitionMode(): MTLTessellationPartitionMode {
        val sel = ObjCRuntime.sel("tessellationPartitionMode")
        return MTLTessellationPartitionMode(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun setTessellationPartitionMode(value: MTLTessellationPartitionMode) {
        val sel = ObjCRuntime.sel("setTessellationPartitionMode:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property maxTessellationFactor
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun maxTessellationFactor(): Long {
        val sel = ObjCRuntime.sel("maxTessellationFactor")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun setMaxTessellationFactor(value: Long) {
        val sel = ObjCRuntime.sel("setMaxTessellationFactor:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property tessellationFactorScaleEnabled
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun isTessellationFactorScaleEnabled(): Boolean {
        val sel = ObjCRuntime.sel("isTessellationFactorScaleEnabled")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun setTessellationFactorScaleEnabled(value: Boolean) {
        val sel = ObjCRuntime.sel("setTessellationFactorScaleEnabled:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property tessellationFactorFormat
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun tessellationFactorFormat(): MTLTessellationFactorFormat {
        val sel = ObjCRuntime.sel("tessellationFactorFormat")
        return MTLTessellationFactorFormat(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun setTessellationFactorFormat(value: MTLTessellationFactorFormat) {
        val sel = ObjCRuntime.sel("setTessellationFactorFormat:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property tessellationControlPointIndexType
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun tessellationControlPointIndexType(): MTLTessellationControlPointIndexType {
        val sel = ObjCRuntime.sel("tessellationControlPointIndexType")
        return MTLTessellationControlPointIndexType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun setTessellationControlPointIndexType(value: MTLTessellationControlPointIndexType) {
        val sel = ObjCRuntime.sel("setTessellationControlPointIndexType:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property tessellationFactorStepFunction
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun tessellationFactorStepFunction(): MTLTessellationFactorStepFunction {
        val sel = ObjCRuntime.sel("tessellationFactorStepFunction")
        return MTLTessellationFactorStepFunction(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun setTessellationFactorStepFunction(value: MTLTessellationFactorStepFunction) {
        val sel = ObjCRuntime.sel("setTessellationFactorStepFunction:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property tessellationOutputWindingOrder
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun tessellationOutputWindingOrder(): MTLWinding {
        val sel = ObjCRuntime.sel("tessellationOutputWindingOrder")
        return MTLWinding(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    open fun setTessellationOutputWindingOrder(value: MTLWinding) {
        val sel = ObjCRuntime.sel("setTessellationOutputWindingOrder:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property vertexBuffers
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    open fun vertexBuffers(): MemorySegment {
        val sel = ObjCRuntime.sel("vertexBuffers")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    // @property fragmentBuffers
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    open fun fragmentBuffers(): MemorySegment {
        val sel = ObjCRuntime.sel("fragmentBuffers")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    // @property supportIndirectCommandBuffers
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun supportIndirectCommandBuffers(): Boolean {
        val sel = ObjCRuntime.sel("supportIndirectCommandBuffers")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun setSupportIndirectCommandBuffers(value: Boolean) {
        val sel = ObjCRuntime.sel("setSupportIndirectCommandBuffers:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property binaryArchives
    /** @return NSArray<id<MTLBinaryArchive>> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun binaryArchives(): MemorySegment {
        val sel = ObjCRuntime.sel("binaryArchives")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun setBinaryArchives(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setBinaryArchives:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property vertexPreloadedLibraries
    /** @return NSArray<id<MTLDynamicLibrary>> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    open fun vertexPreloadedLibraries(): MemorySegment {
        val sel = ObjCRuntime.sel("vertexPreloadedLibraries")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    open fun setVertexPreloadedLibraries(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setVertexPreloadedLibraries:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property fragmentPreloadedLibraries
    /** @return NSArray<id<MTLDynamicLibrary>> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    open fun fragmentPreloadedLibraries(): MemorySegment {
        val sel = ObjCRuntime.sel("fragmentPreloadedLibraries")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    open fun setFragmentPreloadedLibraries(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setFragmentPreloadedLibraries:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property vertexLinkedFunctions
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    open fun vertexLinkedFunctions(): MemorySegment {
        val sel = ObjCRuntime.sel("vertexLinkedFunctions")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    open fun setVertexLinkedFunctions(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setVertexLinkedFunctions:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property fragmentLinkedFunctions
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    open fun fragmentLinkedFunctions(): MemorySegment {
        val sel = ObjCRuntime.sel("fragmentLinkedFunctions")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    open fun setFragmentLinkedFunctions(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setFragmentLinkedFunctions:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property supportAddingVertexBinaryFunctions
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun supportAddingVertexBinaryFunctions(): Boolean {
        val sel = ObjCRuntime.sel("supportAddingVertexBinaryFunctions")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun setSupportAddingVertexBinaryFunctions(value: Boolean) {
        val sel = ObjCRuntime.sel("setSupportAddingVertexBinaryFunctions:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property supportAddingFragmentBinaryFunctions
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun supportAddingFragmentBinaryFunctions(): Boolean {
        val sel = ObjCRuntime.sel("supportAddingFragmentBinaryFunctions")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun setSupportAddingFragmentBinaryFunctions(value: Boolean) {
        val sel = ObjCRuntime.sel("setSupportAddingFragmentBinaryFunctions:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxVertexCallStackDepth
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun maxVertexCallStackDepth(): Long {
        val sel = ObjCRuntime.sel("maxVertexCallStackDepth")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxVertexCallStackDepth(value: Long) {
        val sel = ObjCRuntime.sel("setMaxVertexCallStackDepth:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxFragmentCallStackDepth
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun maxFragmentCallStackDepth(): Long {
        val sel = ObjCRuntime.sel("maxFragmentCallStackDepth")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxFragmentCallStackDepth(value: Long) {
        val sel = ObjCRuntime.sel("setMaxFragmentCallStackDepth:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property shaderValidation
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    open fun shaderValidation(): MTLShaderValidation {
        val sel = ObjCRuntime.sel("shaderValidation")
        return MTLShaderValidation(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    open fun setShaderValidation(value: MTLShaderValidation) {
        val sel = ObjCRuntime.sel("setShaderValidation:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

}

/** Required by Objective-C protocol NSCopying. */
fun MTLRenderPipelineDescriptor.copyWithZone(zone: NSZonePointer): MemorySegment {
    val sel = ObjCRuntime.sel("copyWithZone:")
    return ObjCRuntime.msgSend(ValueLayout.ADDRESS, this.ptr, sel, zone.segment) as MemorySegment
}
