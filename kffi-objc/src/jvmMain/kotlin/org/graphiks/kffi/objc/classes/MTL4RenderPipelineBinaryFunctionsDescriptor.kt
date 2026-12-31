@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTL4RenderPipelineBinaryFunctionsDescriptor
 * Superclass: NSObject
 * Protocols: NSCopying
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
open class MTL4RenderPipelineBinaryFunctionsDescriptor(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTL4RenderPipelineBinaryFunctionsDescriptor") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun reset(): Unit {
        val sel = ObjCRuntime.sel("reset")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    // @property vertexAdditionalBinaryFunctions
    /** @return NSArray<id<MTL4BinaryFunction>> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun vertexAdditionalBinaryFunctions(): MemorySegment {
        val sel = ObjCRuntime.sel("vertexAdditionalBinaryFunctions")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setVertexAdditionalBinaryFunctions(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setVertexAdditionalBinaryFunctions:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property fragmentAdditionalBinaryFunctions
    /** @return NSArray<id<MTL4BinaryFunction>> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun fragmentAdditionalBinaryFunctions(): MemorySegment {
        val sel = ObjCRuntime.sel("fragmentAdditionalBinaryFunctions")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setFragmentAdditionalBinaryFunctions(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setFragmentAdditionalBinaryFunctions:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property tileAdditionalBinaryFunctions
    /** @return NSArray<id<MTL4BinaryFunction>> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun tileAdditionalBinaryFunctions(): MemorySegment {
        val sel = ObjCRuntime.sel("tileAdditionalBinaryFunctions")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setTileAdditionalBinaryFunctions(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setTileAdditionalBinaryFunctions:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property objectAdditionalBinaryFunctions
    /** @return NSArray<id<MTL4BinaryFunction>> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun objectAdditionalBinaryFunctions(): MemorySegment {
        val sel = ObjCRuntime.sel("objectAdditionalBinaryFunctions")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setObjectAdditionalBinaryFunctions(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setObjectAdditionalBinaryFunctions:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property meshAdditionalBinaryFunctions
    /** @return NSArray<id<MTL4BinaryFunction>> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun meshAdditionalBinaryFunctions(): MemorySegment {
        val sel = ObjCRuntime.sel("meshAdditionalBinaryFunctions")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMeshAdditionalBinaryFunctions(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setMeshAdditionalBinaryFunctions:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

}

/** Required by Objective-C protocol NSCopying. */
fun MTL4RenderPipelineBinaryFunctionsDescriptor.copyWithZone(zone: NSZonePointer): MemorySegment {
    val sel = ObjCRuntime.sel("copyWithZone:")
    return ObjCRuntime.msgSend(ValueLayout.ADDRESS, this.ptr, sel, zone.segment) as MemorySegment
}
