@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLCaptureManager
 * Superclass: NSObject
 */
@PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
open class MTLCaptureManager(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLCaptureManager") } }

        @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
        @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
        fun sharedCaptureManager(): MemorySegment {
            val sel = ObjCRuntime.sel("sharedCaptureManager")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel) as MemorySegment
        }

    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "macos", unavailable = true)
    open fun init(): MemorySegment {
        val sel = ObjCRuntime.sel("init")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    /** @return id<MTLCaptureScope> */
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    open fun newCaptureScopeWithDevice(device: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newCaptureScopeWithDevice:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, device) as MemorySegment
    }

    /** @return id<MTLCaptureScope> */
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    open fun newCaptureScopeWithCommandQueue(commandQueue: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newCaptureScopeWithCommandQueue:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, commandQueue) as MemorySegment
    }

    /** @return id<MTLCaptureScope> */
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    open fun newCaptureScopeWithMTL4CommandQueue(commandQueue: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newCaptureScopeWithMTL4CommandQueue:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, commandQueue) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    open fun supportsDestination(destination: MTLCaptureDestination): Boolean {
        val sel = ObjCRuntime.sel("supportsDestination:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel, destination.rawValue) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    open fun startCaptureWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): Boolean {
        val sel = ObjCRuntime.sel("startCaptureWithDescriptor:error:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel, descriptor, error) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use startCaptureWithDescriptor:error: instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 15, deprecatedSubminor = -1, message = "Use startCaptureWithDescriptor:error: instead")
    open fun startCaptureWithDevice(device: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("startCaptureWithDevice:")
        ObjCRuntime.msgSend(null, ptr, sel, device)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use startCaptureWithDescriptor:error: instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 15, deprecatedSubminor = -1, message = "Use startCaptureWithDescriptor:error: instead")
    open fun startCaptureWithCommandQueue(commandQueue: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("startCaptureWithCommandQueue:")
        ObjCRuntime.msgSend(null, ptr, sel, commandQueue)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 13, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use startCaptureWithDescriptor:error: instead")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 10, deprecatedMinor = 15, deprecatedSubminor = -1, message = "Use startCaptureWithDescriptor:error: instead")
    open fun startCaptureWithScope(captureScope: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("startCaptureWithScope:")
        ObjCRuntime.msgSend(null, ptr, sel, captureScope)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    open fun stopCapture(): Unit {
        val sel = ObjCRuntime.sel("stopCapture")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    // @property defaultCaptureScope
    /** @return id<MTLCaptureScope> */
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    open fun defaultCaptureScope(): MemorySegment {
        val sel = ObjCRuntime.sel("defaultCaptureScope")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    open fun setDefaultCaptureScope(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setDefaultCaptureScope:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property isCapturing
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    open fun isCapturing(): Boolean {
        val sel = ObjCRuntime.sel("isCapturing")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

}
