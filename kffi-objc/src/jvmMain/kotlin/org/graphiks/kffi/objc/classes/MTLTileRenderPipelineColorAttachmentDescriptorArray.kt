@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLTileRenderPipelineColorAttachmentDescriptorArray
 * Superclass: NSObject
 */
@PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
open class MTLTileRenderPipelineColorAttachmentDescriptorArray(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLTileRenderPipelineColorAttachmentDescriptorArray") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    open fun objectAtIndexedSubscript(attachmentIndex: Long): MemorySegment {
        val sel = ObjCRuntime.sel("objectAtIndexedSubscript:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, attachmentIndex) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    open fun setObject_atIndexedSubscript(attachment: MemorySegment, attachmentIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setObject:atIndexedSubscript:")
        ObjCRuntime.msgSend(null, ptr, sel, attachment, attachmentIndex)
    }

}
