@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTL4ComputePipelineDescriptor
 * Superclass: MTL4PipelineDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
open class MTL4ComputePipelineDescriptor(override val ptr: MemorySegment) : MTL4PipelineDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTL4ComputePipelineDescriptor") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun reset(): Unit {
        val sel = ObjCRuntime.sel("reset")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    // @property computeFunctionDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun computeFunctionDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("computeFunctionDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setComputeFunctionDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setComputeFunctionDescriptor:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property threadGroupSizeIsMultipleOfThreadExecutionWidth
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun threadGroupSizeIsMultipleOfThreadExecutionWidth(): Boolean {
        val sel = ObjCRuntime.sel("threadGroupSizeIsMultipleOfThreadExecutionWidth")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setThreadGroupSizeIsMultipleOfThreadExecutionWidth(value: Boolean) {
        val sel = ObjCRuntime.sel("setThreadGroupSizeIsMultipleOfThreadExecutionWidth:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxTotalThreadsPerThreadgroup
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun maxTotalThreadsPerThreadgroup(): Long {
        val sel = ObjCRuntime.sel("maxTotalThreadsPerThreadgroup")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxTotalThreadsPerThreadgroup(value: Long) {
        val sel = ObjCRuntime.sel("setMaxTotalThreadsPerThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property requiredThreadsPerThreadgroup
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun requiredThreadsPerThreadgroup(): MTLSize {
        val sel = ObjCRuntime.sel("requiredThreadsPerThreadgroup")
        return MTLSize(ObjCRuntime.msgSendStruct(MTLSize.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setRequiredThreadsPerThreadgroup(value: MTLSize) {
        val sel = ObjCRuntime.sel("setRequiredThreadsPerThreadgroup:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTLSize.layout))
    }

    // @property supportBinaryLinking
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun supportBinaryLinking(): Boolean {
        val sel = ObjCRuntime.sel("supportBinaryLinking")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setSupportBinaryLinking(value: Boolean) {
        val sel = ObjCRuntime.sel("setSupportBinaryLinking:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property staticLinkingDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun staticLinkingDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("staticLinkingDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setStaticLinkingDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setStaticLinkingDescriptor:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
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

    // @property forwardProgressUsage
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun forwardProgressUsage(): MTLForwardProgressUsage {
        val sel = ObjCRuntime.sel("forwardProgressUsage")
        return MTLForwardProgressUsage(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun setForwardProgressUsage(value: MTLForwardProgressUsage) {
        val sel = ObjCRuntime.sel("setForwardProgressUsage:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property contentionRelief
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun contentionRelief(): MTLContentionRelief {
        val sel = ObjCRuntime.sel("contentionRelief")
        return MTLContentionRelief(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun setContentionRelief(value: MTLContentionRelief) {
        val sel = ObjCRuntime.sel("setContentionRelief:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property optimizeForPersistentKernel
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun optimizeForPersistentKernel(): Boolean {
        val sel = ObjCRuntime.sel("optimizeForPersistentKernel")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun setOptimizeForPersistentKernel(value: Boolean) {
        val sel = ObjCRuntime.sel("setOptimizeForPersistentKernel:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

}
