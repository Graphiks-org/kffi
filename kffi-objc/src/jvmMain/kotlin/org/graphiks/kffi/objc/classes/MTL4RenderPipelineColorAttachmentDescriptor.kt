@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTL4RenderPipelineColorAttachmentDescriptor
 * Superclass: NSObject
 * Protocols: NSCopying
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
open class MTL4RenderPipelineColorAttachmentDescriptor(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTL4RenderPipelineColorAttachmentDescriptor") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun reset(): Unit {
        val sel = ObjCRuntime.sel("reset")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    // @property pixelFormat
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun pixelFormat(): MTLPixelFormat {
        val sel = ObjCRuntime.sel("pixelFormat")
        return MTLPixelFormat(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setPixelFormat(value: MTLPixelFormat) {
        val sel = ObjCRuntime.sel("setPixelFormat:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property blendingState
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun blendingState(): MTL4BlendState {
        val sel = ObjCRuntime.sel("blendingState")
        return MTL4BlendState(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setBlendingState(value: MTL4BlendState) {
        val sel = ObjCRuntime.sel("setBlendingState:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property sourceRGBBlendFactor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun sourceRGBBlendFactor(): MTLBlendFactor {
        val sel = ObjCRuntime.sel("sourceRGBBlendFactor")
        return MTLBlendFactor(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setSourceRGBBlendFactor(value: MTLBlendFactor) {
        val sel = ObjCRuntime.sel("setSourceRGBBlendFactor:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property destinationRGBBlendFactor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun destinationRGBBlendFactor(): MTLBlendFactor {
        val sel = ObjCRuntime.sel("destinationRGBBlendFactor")
        return MTLBlendFactor(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setDestinationRGBBlendFactor(value: MTLBlendFactor) {
        val sel = ObjCRuntime.sel("setDestinationRGBBlendFactor:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property rgbBlendOperation
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun rgbBlendOperation(): MTLBlendOperation {
        val sel = ObjCRuntime.sel("rgbBlendOperation")
        return MTLBlendOperation(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setRgbBlendOperation(value: MTLBlendOperation) {
        val sel = ObjCRuntime.sel("setRgbBlendOperation:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property sourceAlphaBlendFactor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun sourceAlphaBlendFactor(): MTLBlendFactor {
        val sel = ObjCRuntime.sel("sourceAlphaBlendFactor")
        return MTLBlendFactor(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setSourceAlphaBlendFactor(value: MTLBlendFactor) {
        val sel = ObjCRuntime.sel("setSourceAlphaBlendFactor:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property destinationAlphaBlendFactor
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun destinationAlphaBlendFactor(): MTLBlendFactor {
        val sel = ObjCRuntime.sel("destinationAlphaBlendFactor")
        return MTLBlendFactor(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setDestinationAlphaBlendFactor(value: MTLBlendFactor) {
        val sel = ObjCRuntime.sel("setDestinationAlphaBlendFactor:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property alphaBlendOperation
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun alphaBlendOperation(): MTLBlendOperation {
        val sel = ObjCRuntime.sel("alphaBlendOperation")
        return MTLBlendOperation(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setAlphaBlendOperation(value: MTLBlendOperation) {
        val sel = ObjCRuntime.sel("setAlphaBlendOperation:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property writeMask
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun writeMask(): MTLColorWriteMask {
        val sel = ObjCRuntime.sel("writeMask")
        return MTLColorWriteMask(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setWriteMask(value: MTLColorWriteMask) {
        val sel = ObjCRuntime.sel("setWriteMask:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

}

/** Required by Objective-C protocol NSCopying. */
fun MTL4RenderPipelineColorAttachmentDescriptor.copyWithZone(zone: NSZonePointer): MemorySegment {
    val sel = ObjCRuntime.sel("copyWithZone:")
    return ObjCRuntime.msgSend(ValueLayout.ADDRESS, this.ptr, sel, zone.segment) as MemorySegment
}
