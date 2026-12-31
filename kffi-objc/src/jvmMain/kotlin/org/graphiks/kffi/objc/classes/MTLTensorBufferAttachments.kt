@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLTensorBufferAttachments
 * Superclass: NSObject
 * Protocols: NSCopying
 */
@PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
open class MTLTensorBufferAttachments(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLTensorBufferAttachments") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun setBuffer_offset_forPlane(buffer: MemorySegment, offset: Long, plane: MTLTensorPlaneType): Unit {
        val sel = ObjCRuntime.sel("setBuffer:offset:forPlane:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, offset, plane.rawValue)
    }

    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun bufferForPlane(plane: MTLTensorPlaneType): MemorySegment {
        val sel = ObjCRuntime.sel("bufferForPlane:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, plane.rawValue) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun offsetForPlane(plane: MTLTensorPlaneType): Long {
        val sel = ObjCRuntime.sel("offsetForPlane:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, plane.rawValue) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun reset(): Unit {
        val sel = ObjCRuntime.sel("reset")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

}

/** Required by Objective-C protocol NSCopying. */
fun MTLTensorBufferAttachments.copyWithZone(zone: NSZonePointer): MemorySegment {
    val sel = ObjCRuntime.sel("copyWithZone:")
    return ObjCRuntime.msgSend(ValueLayout.ADDRESS, this.ptr, sel, zone.segment) as MemorySegment
}
