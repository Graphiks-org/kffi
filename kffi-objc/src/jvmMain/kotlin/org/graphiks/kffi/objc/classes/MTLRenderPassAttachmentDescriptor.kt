@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLRenderPassAttachmentDescriptor
 * Superclass: NSObject
 * Protocols: NSCopying
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
open class MTLRenderPassAttachmentDescriptor(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLRenderPassAttachmentDescriptor") } }

    }

    // @property texture
    /** @return id<MTLTexture> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun texture(): MemorySegment {
        val sel = ObjCRuntime.sel("texture")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setTexture(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setTexture:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property level
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun level(): Long {
        val sel = ObjCRuntime.sel("level")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setLevel(value: Long) {
        val sel = ObjCRuntime.sel("setLevel:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property slice
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun slice(): Long {
        val sel = ObjCRuntime.sel("slice")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setSlice(value: Long) {
        val sel = ObjCRuntime.sel("setSlice:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property depthPlane
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun depthPlane(): Long {
        val sel = ObjCRuntime.sel("depthPlane")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setDepthPlane(value: Long) {
        val sel = ObjCRuntime.sel("setDepthPlane:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property resolveTexture
    /** @return id<MTLTexture> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun resolveTexture(): MemorySegment {
        val sel = ObjCRuntime.sel("resolveTexture")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setResolveTexture(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setResolveTexture:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property resolveLevel
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun resolveLevel(): Long {
        val sel = ObjCRuntime.sel("resolveLevel")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setResolveLevel(value: Long) {
        val sel = ObjCRuntime.sel("setResolveLevel:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property resolveSlice
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun resolveSlice(): Long {
        val sel = ObjCRuntime.sel("resolveSlice")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setResolveSlice(value: Long) {
        val sel = ObjCRuntime.sel("setResolveSlice:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property resolveDepthPlane
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun resolveDepthPlane(): Long {
        val sel = ObjCRuntime.sel("resolveDepthPlane")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setResolveDepthPlane(value: Long) {
        val sel = ObjCRuntime.sel("setResolveDepthPlane:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property loadAction
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun loadAction(): MTLLoadAction {
        val sel = ObjCRuntime.sel("loadAction")
        return MTLLoadAction(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setLoadAction(value: MTLLoadAction) {
        val sel = ObjCRuntime.sel("setLoadAction:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property storeAction
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun storeAction(): MTLStoreAction {
        val sel = ObjCRuntime.sel("storeAction")
        return MTLStoreAction(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setStoreAction(value: MTLStoreAction) {
        val sel = ObjCRuntime.sel("setStoreAction:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property storeActionOptions
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    open fun storeActionOptions(): MTLStoreActionOptions {
        val sel = ObjCRuntime.sel("storeActionOptions")
        return MTLStoreActionOptions(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Store action options have no effect on Apple Silicon")
    open fun setStoreActionOptions(value: MTLStoreActionOptions) {
        val sel = ObjCRuntime.sel("setStoreActionOptions:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

}

/** Required by Objective-C protocol NSCopying. */
fun MTLRenderPassAttachmentDescriptor.copyWithZone(zone: NSZonePointer): MemorySegment {
    val sel = ObjCRuntime.sel("copyWithZone:")
    return ObjCRuntime.msgSend(ValueLayout.ADDRESS, this.ptr, sel, zone.segment) as MemorySegment
}
