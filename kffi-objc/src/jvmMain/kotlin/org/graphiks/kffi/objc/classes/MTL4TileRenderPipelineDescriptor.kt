@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTL4TileRenderPipelineDescriptor
 * Superclass: MTL4PipelineDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
open class MTL4TileRenderPipelineDescriptor(override val ptr: MemorySegment) : MTL4PipelineDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTL4TileRenderPipelineDescriptor") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun reset(): Unit {
        val sel = ObjCRuntime.sel("reset")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    // @property tileFunctionDescriptor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun tileFunctionDescriptor(): MemorySegment {
        val sel = ObjCRuntime.sel("tileFunctionDescriptor")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setTileFunctionDescriptor(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setTileFunctionDescriptor:")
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

    // @property colorAttachments
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun colorAttachments(): MemorySegment {
        val sel = ObjCRuntime.sel("colorAttachments")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    // @property threadgroupSizeMatchesTileSize
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun threadgroupSizeMatchesTileSize(): Boolean {
        val sel = ObjCRuntime.sel("threadgroupSizeMatchesTileSize")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setThreadgroupSizeMatchesTileSize(value: Boolean) {
        val sel = ObjCRuntime.sel("setThreadgroupSizeMatchesTileSize:")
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

}
