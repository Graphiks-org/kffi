@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLTextureDescriptor
 * Superclass: NSObject
 * Protocols: NSCopying
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
open class MTLTextureDescriptor(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLTextureDescriptor") } }

        @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
        @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
        fun texture2DDescriptorWithPixelFormat_width_height_mipmapped(pixelFormat: MTLPixelFormat, width: Long, height: Long, mipmapped: Boolean): MemorySegment {
            val sel = ObjCRuntime.sel("texture2DDescriptorWithPixelFormat:width:height:mipmapped:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, pixelFormat.rawValue, width, height, mipmapped) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
        @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
        fun textureCubeDescriptorWithPixelFormat_size_mipmapped(pixelFormat: MTLPixelFormat, size: Long, mipmapped: Boolean): MemorySegment {
            val sel = ObjCRuntime.sel("textureCubeDescriptorWithPixelFormat:size:mipmapped:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, pixelFormat.rawValue, size, mipmapped) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
        @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
        fun textureBufferDescriptorWithPixelFormat_width_resourceOptions_usage(pixelFormat: MTLPixelFormat, width: Long, resourceOptions: MTLResourceOptions, usage: MTLTextureUsage): MemorySegment {
            val sel = ObjCRuntime.sel("textureBufferDescriptorWithPixelFormat:width:resourceOptions:usage:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, pixelFormat.rawValue, width, resourceOptions.rawValue, usage.rawValue) as MemorySegment
        }

    }

    // @property textureType
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun textureType(): MTLTextureType {
        val sel = ObjCRuntime.sel("textureType")
        return MTLTextureType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setTextureType(value: MTLTextureType) {
        val sel = ObjCRuntime.sel("setTextureType:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property pixelFormat
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun pixelFormat(): MTLPixelFormat {
        val sel = ObjCRuntime.sel("pixelFormat")
        return MTLPixelFormat(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setPixelFormat(value: MTLPixelFormat) {
        val sel = ObjCRuntime.sel("setPixelFormat:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property width
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun width(): Long {
        val sel = ObjCRuntime.sel("width")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setWidth(value: Long) {
        val sel = ObjCRuntime.sel("setWidth:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property height
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun height(): Long {
        val sel = ObjCRuntime.sel("height")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setHeight(value: Long) {
        val sel = ObjCRuntime.sel("setHeight:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property depth
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun depth(): Long {
        val sel = ObjCRuntime.sel("depth")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setDepth(value: Long) {
        val sel = ObjCRuntime.sel("setDepth:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property mipmapLevelCount
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun mipmapLevelCount(): Long {
        val sel = ObjCRuntime.sel("mipmapLevelCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setMipmapLevelCount(value: Long) {
        val sel = ObjCRuntime.sel("setMipmapLevelCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property sampleCount
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun sampleCount(): Long {
        val sel = ObjCRuntime.sel("sampleCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setSampleCount(value: Long) {
        val sel = ObjCRuntime.sel("setSampleCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property arrayLength
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun arrayLength(): Long {
        val sel = ObjCRuntime.sel("arrayLength")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setArrayLength(value: Long) {
        val sel = ObjCRuntime.sel("setArrayLength:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property resourceOptions
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun resourceOptions(): MTLResourceOptions {
        val sel = ObjCRuntime.sel("resourceOptions")
        return MTLResourceOptions(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setResourceOptions(value: MTLResourceOptions) {
        val sel = ObjCRuntime.sel("setResourceOptions:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property cpuCacheMode
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun cpuCacheMode(): MTLCPUCacheMode {
        val sel = ObjCRuntime.sel("cpuCacheMode")
        return MTLCPUCacheMode(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setCpuCacheMode(value: MTLCPUCacheMode) {
        val sel = ObjCRuntime.sel("setCpuCacheMode:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property storageMode
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun storageMode(): MTLStorageMode {
        val sel = ObjCRuntime.sel("storageMode")
        return MTLStorageMode(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setStorageMode(value: MTLStorageMode) {
        val sel = ObjCRuntime.sel("setStorageMode:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property hazardTrackingMode
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    open fun hazardTrackingMode(): MTLHazardTrackingMode {
        val sel = ObjCRuntime.sel("hazardTrackingMode")
        return MTLHazardTrackingMode(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    open fun setHazardTrackingMode(value: MTLHazardTrackingMode) {
        val sel = ObjCRuntime.sel("setHazardTrackingMode:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property usage
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun usage(): MTLTextureUsage {
        val sel = ObjCRuntime.sel("usage")
        return MTLTextureUsage(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    open fun setUsage(value: MTLTextureUsage) {
        val sel = ObjCRuntime.sel("setUsage:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property allowGPUOptimizedContents
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun allowGPUOptimizedContents(): Boolean {
        val sel = ObjCRuntime.sel("allowGPUOptimizedContents")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun setAllowGPUOptimizedContents(value: Boolean) {
        val sel = ObjCRuntime.sel("setAllowGPUOptimizedContents:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property compressionType
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 5, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun compressionType(): MTLTextureCompressionType {
        val sel = ObjCRuntime.sel("compressionType")
        return MTLTextureCompressionType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 5, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    open fun setCompressionType(value: MTLTextureCompressionType) {
        val sel = ObjCRuntime.sel("setCompressionType:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property swizzle
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    open fun swizzle(): MTLTextureSwizzleChannels {
        val sel = ObjCRuntime.sel("swizzle")
        return MTLTextureSwizzleChannels(ObjCRuntime.msgSendStruct(MTLTextureSwizzleChannels.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 15, introducedSubminor = -1)
    open fun setSwizzle(value: MTLTextureSwizzleChannels) {
        val sel = ObjCRuntime.sel("setSwizzle:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTLTextureSwizzleChannels.layout))
    }

    // @property placementSparsePageSize
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun placementSparsePageSize(): MTLSparsePageSize {
        val sel = ObjCRuntime.sel("placementSparsePageSize")
        return MTLSparsePageSize(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setPlacementSparsePageSize(value: MTLSparsePageSize) {
        val sel = ObjCRuntime.sel("setPlacementSparsePageSize:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

}

/** Required by Objective-C protocol NSCopying. */
fun MTLTextureDescriptor.copyWithZone(zone: NSZonePointer): MemorySegment {
    val sel = ObjCRuntime.sel("copyWithZone:")
    return ObjCRuntime.msgSend(ValueLayout.ADDRESS, this.ptr, sel, zone.segment) as MemorySegment
}
