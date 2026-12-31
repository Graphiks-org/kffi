@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLPipelineBufferDescriptorArray
 * Superclass: NSObject
 */
@PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
open class MTLPipelineBufferDescriptorArray(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLPipelineBufferDescriptorArray") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    open fun objectAtIndexedSubscript(bufferIndex: Long): MemorySegment {
        val sel = ObjCRuntime.sel("objectAtIndexedSubscript:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, bufferIndex) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    open fun setObject_atIndexedSubscript(buffer: MemorySegment, bufferIndex: Long): Unit {
        val sel = ObjCRuntime.sel("setObject:atIndexedSubscript:")
        ObjCRuntime.msgSend(null, ptr, sel, buffer, bufferIndex)
    }

}
