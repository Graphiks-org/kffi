@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: CAMetalDrawable
 * Inherits protocols: MTLDrawable
 */
interface CAMetalDrawable : MTLDrawable {
    /** @return id<MTLTexture> */
    fun texture(): MemorySegment

    fun layer(): MemorySegment

}

/**
 * Generated adapter for a borrowed Objective-C receiver conforming to [CAMetalDrawable].
 * The caller owns the native pointer lifetime and must not retain this adapter past it.
 */
private class CAMetalDrawablePointerReceiver(private val ptr: MemorySegment) : CAMetalDrawable, ObjCTypedReturnReceiver {
    override val objcTypedReturnPointer: MemorySegment get() = ptr

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun present(): Unit {
        val sel = ObjCRuntime.sel("present")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun presentAtTime(presentationTime: Double): Unit {
        val sel = ObjCRuntime.sel("presentAtTime:")
        ObjCRuntime.msgSend(null, ptr, sel, presentationTime)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    override fun presentAfterMinimumDuration(duration: Double): Unit {
        val sel = ObjCRuntime.sel("presentAfterMinimumDuration:")
        ObjCRuntime.msgSend(null, ptr, sel, duration)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    override fun addPresentedHandler(block: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("addPresentedHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, block)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    override fun presentedTime(): Double {
        val sel = ObjCRuntime.sel("presentedTime")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_DOUBLE, ptr, sel) as Double
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 13, introducedMinor = 4, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = 4)
    override fun drawableID(): Long {
        val sel = ObjCRuntime.sel("drawableID")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    override fun texture(): MemorySegment {
        val sel = ObjCRuntime.sel("texture")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    override fun layer(): MemorySegment {
        val sel = ObjCRuntime.sel("layer")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

}

/** Wraps this borrowed native receiver as [CAMetalDrawable] without retaining it. */
fun MemorySegment.asCAMetalDrawable(): CAMetalDrawable = CAMetalDrawablePointerReceiver(this)
