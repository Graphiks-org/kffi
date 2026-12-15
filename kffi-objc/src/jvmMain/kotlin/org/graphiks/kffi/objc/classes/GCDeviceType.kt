@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: GCDeviceType
 * Superclass: NSObject
 * Protocols: NSCopying
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", unavailable = true)
@PlatformAvailability(platform = "tvos", unavailable = true)
@PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
open class GCDeviceType(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("GCDeviceType") } }

        @PlatformAvailability(platform = "ios", unavailable = true)
        @PlatformAvailability(platform = "macos", unavailable = true)
        @PlatformAvailability(platform = "tvos", unavailable = true)
        @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
        fun deviceTypeWithIdentifier(identifier: MemorySegment): MemorySegment {
            val sel = ObjCRuntime.sel("deviceTypeWithIdentifier:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, identifier) as MemorySegment
        }

        /** Convenience overload — accepts Kotlin [String] for NSString parameters. */
        @PlatformAvailability(platform = "ios", unavailable = true)
        @PlatformAvailability(platform = "macos", unavailable = true)
        @PlatformAvailability(platform = "tvos", unavailable = true)
        @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
        fun deviceTypeWithIdentifier(identifier: String): MemorySegment = deviceTypeWithIdentifier(ObjCRuntime.newNSString(Arena.global(), identifier))

    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "all", unavailable = true)
    open fun init(): MemorySegment {
        val sel = ObjCRuntime.sel("init")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    // @property localizedDescription
    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun localizedDescription(): MemorySegment {
        val sel = ObjCRuntime.sel("localizedDescription")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    /** Convenience overload — returns Kotlin [String] by converting the NSString via UTF8String. */
    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun localizedDescriptionAsString(): String = ObjCRuntime.toJavaString(localizedDescription())

}

/** Required by Objective-C protocol NSCopying. */
fun GCDeviceType.copyWithZone(zone: NSZonePointer): MemorySegment {
    val sel = ObjCRuntime.sel("copyWithZone:")
    return ObjCRuntime.msgSend(ValueLayout.ADDRESS, this.ptr, sel, zone.segment) as MemorySegment
}

// ── Category: CommonTypes on GCDeviceType ─────────────────────────────────────────

// Class method: +[GCDeviceType spatialAccessoryType]
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", unavailable = true)
@PlatformAvailability(platform = "tvos", unavailable = true)
@PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
fun GCDeviceType_spatialAccessoryType(): MemorySegment {
    val sel = ObjCRuntime.sel("spatialAccessoryType")
    val cls = ObjCRuntime.getClass("GCDeviceType")
    return ObjCRuntime.msgSend(ValueLayout.ADDRESS, cls, sel) as MemorySegment
}
