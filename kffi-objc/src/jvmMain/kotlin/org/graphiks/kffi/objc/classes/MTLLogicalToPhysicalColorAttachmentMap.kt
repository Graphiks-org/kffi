@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLLogicalToPhysicalColorAttachmentMap
 * Superclass: NSObject
 * Protocols: NSCopying
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
open class MTLLogicalToPhysicalColorAttachmentMap(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLLogicalToPhysicalColorAttachmentMap") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setPhysicalIndex_forLogicalIndex(physicalIndex: Long, logicalIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setPhysicalIndex:forLogicalIndex:")
        ObjCRuntime.msgSend(null, ptr, sel, physicalIndex, logicalIndex)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun getPhysicalIndexForLogicalIndex(logicalIndex: Long): Long {
        val sel = ObjCRuntime.sel("getPhysicalIndexForLogicalIndex:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, logicalIndex) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun reset(): Unit {
        val sel = ObjCRuntime.sel("reset")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

}

/** Required by Objective-C protocol NSCopying. */
fun MTLLogicalToPhysicalColorAttachmentMap.copyWithZone(zone: NSZonePointer): MemorySegment {
    val sel = ObjCRuntime.sel("copyWithZone:")
    return ObjCRuntime.msgSend(ValueLayout.ADDRESS, this.ptr, sel, zone.segment) as MemorySegment
}
