@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLRenderPassStencilAttachmentDescriptor
 * Superclass: MTLRenderPassAttachmentDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
open class MTLRenderPassStencilAttachmentDescriptor(override val ptr: MemorySegment) : MTLRenderPassAttachmentDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLRenderPassStencilAttachmentDescriptor") } }

    }

    // @property clearStencil
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun clearStencil(): Int {
        val sel = ObjCRuntime.sel("clearStencil")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_INT, ptr, sel) as Int
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setClearStencil(value: Int) {
        val sel = ObjCRuntime.sel("setClearStencil:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property stencilResolveFilter
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    open fun stencilResolveFilter(): MTLMultisampleStencilResolveFilter {
        val sel = ObjCRuntime.sel("stencilResolveFilter")
        return MTLMultisampleStencilResolveFilter(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    open fun setStencilResolveFilter(value: MTLMultisampleStencilResolveFilter) {
        val sel = ObjCRuntime.sel("setStencilResolveFilter:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

}
