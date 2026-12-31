@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTL4StitchedFunctionDescriptor
 * Superclass: MTL4FunctionDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
open class MTL4StitchedFunctionDescriptor(override val ptr: MemorySegment) : MTL4FunctionDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTL4StitchedFunctionDescriptor") } }

    }

    // @property functionGraph
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun functionGraph(): MemorySegment {
        val sel = ObjCRuntime.sel("functionGraph")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setFunctionGraph(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setFunctionGraph:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property functionDescriptors
    /** @return NSArray<MTL4FunctionDescriptor *> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun functionDescriptors(): MemorySegment {
        val sel = ObjCRuntime.sel("functionDescriptors")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setFunctionDescriptors(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setFunctionDescriptors:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

}
