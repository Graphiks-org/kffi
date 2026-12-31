@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLRenderPassColorAttachmentDescriptor
 * Superclass: MTLRenderPassAttachmentDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
open class MTLRenderPassColorAttachmentDescriptor(override val ptr: MemorySegment) : MTLRenderPassAttachmentDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLRenderPassColorAttachmentDescriptor") } }

    }

    // @property clearColor
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun clearColor(): MTLClearColor {
        val sel = ObjCRuntime.sel("clearColor")
        return MTLClearColor(ObjCRuntime.msgSendStruct(MTLClearColor.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setClearColor(value: MTLClearColor) {
        val sel = ObjCRuntime.sel("setClearColor:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTLClearColor.layout))
    }

}
