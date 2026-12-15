@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: NSTextSelectionManager
 * Superclass: NSObject
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
open class NSTextSelectionManager(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("NSTextSelectionManager") } }

    }

    // @property textSelectionMode
    @PlatformAvailability(platform = "ios", unavailable = true)
    open fun textSelectionMode(): NSTextSelectionMode {
        val sel = ObjCRuntime.sel("textSelectionMode")
        return NSTextSelectionMode(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", unavailable = true)
    open fun setTextSelectionMode(value: NSTextSelectionMode) {
        val sel = ObjCRuntime.sel("setTextSelectionMode:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property delegate
    /** @return id<NSTextSelectionManagerDelegate> */
    @PlatformAvailability(platform = "ios", unavailable = true)
    open fun delegate(): MemorySegment {
        val sel = ObjCRuntime.sel("delegate")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", unavailable = true)
    open fun setDelegate(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setDelegate:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property textSelectionDataSource
    /** @return id<NSTextSelectionDataSource> */
    @PlatformAvailability(platform = "ios", unavailable = true)
    open fun textSelectionDataSource(): MemorySegment {
        val sel = ObjCRuntime.sel("textSelectionDataSource")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", unavailable = true)
    open fun setTextSelectionDataSource(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setTextSelectionDataSource:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property gesturesForFailureRequirements
    /** @return NSArray<NSGestureRecognizer *> * */
    @PlatformAvailability(platform = "ios", unavailable = true)
    open fun gesturesForFailureRequirements(): MemorySegment {
        val sel = ObjCRuntime.sel("gesturesForFailureRequirements")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

}
