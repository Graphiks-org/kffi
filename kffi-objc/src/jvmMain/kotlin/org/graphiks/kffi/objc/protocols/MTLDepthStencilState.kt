@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: MTLDepthStencilState
 * Inherits protocols: NSObject
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
interface MTLDepthStencilState {
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun label(): MemorySegment

    /** @return id<MTLDevice> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun device(): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun gpuResourceID(): MTLResourceID

}

/**
 * Generated adapter for a borrowed Objective-C receiver conforming to [MTLDepthStencilState].
 * The caller owns the native pointer lifetime and must not retain this adapter past it.
 */
private class MTLDepthStencilStatePointerReceiver(private val ptr: MemorySegment) : MTLDepthStencilState, ObjCTypedReturnReceiver {
    override val objcTypedReturnPointer: MemorySegment get() = ptr

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun label(): MemorySegment {
        val sel = ObjCRuntime.sel("label")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun device(): MemorySegment {
        val sel = ObjCRuntime.sel("device")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun gpuResourceID(): MTLResourceID {
        val sel = ObjCRuntime.sel("gpuResourceID")
        return MTLResourceID(ObjCRuntime.msgSendStruct(MTLResourceID.layout, ptr, sel))
    }

}

/** Wraps this borrowed native receiver as [MTLDepthStencilState] without retaining it. */
fun MemorySegment.asMTLDepthStencilState(): MTLDepthStencilState = MTLDepthStencilStatePointerReceiver(this)

/**
 * Unwraps the borrowed native pointer behind this [MTLDepthStencilState].
 * Does not transfer ownership: the caller keeps the native lifetime rules.
 * Foreign implementations that do not wrap a native receiver are rejected.
 */
fun MTLDepthStencilState.asMemorySegment(): MemorySegment =
    (this as? ObjCTypedReturnReceiver)?.objcTypedReturnPointer
        ?: throw IllegalArgumentException("Object does not wrap a native MTLDepthStencilState receiver")
