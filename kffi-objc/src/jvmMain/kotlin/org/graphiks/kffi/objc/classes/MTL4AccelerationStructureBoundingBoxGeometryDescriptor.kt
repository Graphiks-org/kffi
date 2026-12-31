@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTL4AccelerationStructureBoundingBoxGeometryDescriptor
 * Superclass: MTL4AccelerationStructureGeometryDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
open class MTL4AccelerationStructureBoundingBoxGeometryDescriptor(override val ptr: MemorySegment) : MTL4AccelerationStructureGeometryDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTL4AccelerationStructureBoundingBoxGeometryDescriptor") } }

    }

    // @property boundingBoxBuffer
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun boundingBoxBuffer(): MTL4BufferRange {
        val sel = ObjCRuntime.sel("boundingBoxBuffer")
        return MTL4BufferRange(ObjCRuntime.msgSendStruct(MTL4BufferRange.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setBoundingBoxBuffer(value: MTL4BufferRange) {
        val sel = ObjCRuntime.sel("setBoundingBoxBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTL4BufferRange.layout))
    }

    // @property boundingBoxStride
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun boundingBoxStride(): Long {
        val sel = ObjCRuntime.sel("boundingBoxStride")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setBoundingBoxStride(value: Long) {
        val sel = ObjCRuntime.sel("setBoundingBoxStride:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property boundingBoxCount
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun boundingBoxCount(): Long {
        val sel = ObjCRuntime.sel("boundingBoxCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setBoundingBoxCount(value: Long) {
        val sel = ObjCRuntime.sel("setBoundingBoxCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

}
