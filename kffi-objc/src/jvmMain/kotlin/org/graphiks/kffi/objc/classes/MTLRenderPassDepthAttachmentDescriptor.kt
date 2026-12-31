@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLRenderPassDepthAttachmentDescriptor
 * Superclass: MTLRenderPassAttachmentDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
open class MTLRenderPassDepthAttachmentDescriptor(override val ptr: MemorySegment) : MTLRenderPassAttachmentDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLRenderPassDepthAttachmentDescriptor") } }

    }

    // @property clearDepth
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun clearDepth(): Double {
        val sel = ObjCRuntime.sel("clearDepth")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_DOUBLE, ptr, sel) as Double
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setClearDepth(value: Double) {
        val sel = ObjCRuntime.sel("setClearDepth:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property depthResolveFilter
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun depthResolveFilter(): MTLMultisampleDepthResolveFilter {
        val sel = ObjCRuntime.sel("depthResolveFilter")
        return MTLMultisampleDepthResolveFilter(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun setDepthResolveFilter(value: MTLMultisampleDepthResolveFilter) {
        val sel = ObjCRuntime.sel("setDepthResolveFilter:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

}
