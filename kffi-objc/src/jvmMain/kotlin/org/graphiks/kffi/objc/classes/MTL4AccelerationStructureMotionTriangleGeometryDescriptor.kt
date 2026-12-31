@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTL4AccelerationStructureMotionTriangleGeometryDescriptor
 * Superclass: MTL4AccelerationStructureGeometryDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
open class MTL4AccelerationStructureMotionTriangleGeometryDescriptor(override val ptr: MemorySegment) : MTL4AccelerationStructureGeometryDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTL4AccelerationStructureMotionTriangleGeometryDescriptor") } }

    }

    // @property vertexBuffers
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun vertexBuffers(): MTL4BufferRange {
        val sel = ObjCRuntime.sel("vertexBuffers")
        return MTL4BufferRange(ObjCRuntime.msgSendStruct(MTL4BufferRange.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setVertexBuffers(value: MTL4BufferRange) {
        val sel = ObjCRuntime.sel("setVertexBuffers:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTL4BufferRange.layout))
    }

    // @property vertexFormat
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun vertexFormat(): MTLAttributeFormat {
        val sel = ObjCRuntime.sel("vertexFormat")
        return MTLAttributeFormat(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setVertexFormat(value: MTLAttributeFormat) {
        val sel = ObjCRuntime.sel("setVertexFormat:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property vertexStride
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun vertexStride(): Long {
        val sel = ObjCRuntime.sel("vertexStride")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setVertexStride(value: Long) {
        val sel = ObjCRuntime.sel("setVertexStride:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property indexBuffer
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun indexBuffer(): MTL4BufferRange {
        val sel = ObjCRuntime.sel("indexBuffer")
        return MTL4BufferRange(ObjCRuntime.msgSendStruct(MTL4BufferRange.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setIndexBuffer(value: MTL4BufferRange) {
        val sel = ObjCRuntime.sel("setIndexBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTL4BufferRange.layout))
    }

    // @property indexType
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun indexType(): MTLIndexType {
        val sel = ObjCRuntime.sel("indexType")
        return MTLIndexType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setIndexType(value: MTLIndexType) {
        val sel = ObjCRuntime.sel("setIndexType:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property triangleCount
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun triangleCount(): Long {
        val sel = ObjCRuntime.sel("triangleCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setTriangleCount(value: Long) {
        val sel = ObjCRuntime.sel("setTriangleCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property transformationMatrixBuffer
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun transformationMatrixBuffer(): MTL4BufferRange {
        val sel = ObjCRuntime.sel("transformationMatrixBuffer")
        return MTL4BufferRange(ObjCRuntime.msgSendStruct(MTL4BufferRange.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setTransformationMatrixBuffer(value: MTL4BufferRange) {
        val sel = ObjCRuntime.sel("setTransformationMatrixBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTL4BufferRange.layout))
    }

    // @property transformationMatrixLayout
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun transformationMatrixLayout(): MTLMatrixLayout {
        val sel = ObjCRuntime.sel("transformationMatrixLayout")
        return MTLMatrixLayout(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setTransformationMatrixLayout(value: MTLMatrixLayout) {
        val sel = ObjCRuntime.sel("setTransformationMatrixLayout:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

}
