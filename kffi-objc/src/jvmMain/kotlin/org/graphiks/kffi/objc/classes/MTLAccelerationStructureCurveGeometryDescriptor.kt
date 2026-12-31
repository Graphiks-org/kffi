@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLAccelerationStructureCurveGeometryDescriptor
 * Superclass: MTLAccelerationStructureGeometryDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
open class MTLAccelerationStructureCurveGeometryDescriptor(override val ptr: MemorySegment) : MTLAccelerationStructureGeometryDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLAccelerationStructureCurveGeometryDescriptor") } }

        @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
        @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
        fun descriptor(): MemorySegment {
            val sel = ObjCRuntime.sel("descriptor")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel) as MemorySegment
        }

    }

    // @property controlPointBuffer
    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun controlPointBuffer(): MemorySegment {
        val sel = ObjCRuntime.sel("controlPointBuffer")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setControlPointBuffer(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setControlPointBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property controlPointBufferOffset
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun controlPointBufferOffset(): Long {
        val sel = ObjCRuntime.sel("controlPointBufferOffset")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setControlPointBufferOffset(value: Long) {
        val sel = ObjCRuntime.sel("setControlPointBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property controlPointCount
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun controlPointCount(): Long {
        val sel = ObjCRuntime.sel("controlPointCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setControlPointCount(value: Long) {
        val sel = ObjCRuntime.sel("setControlPointCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property controlPointStride
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun controlPointStride(): Long {
        val sel = ObjCRuntime.sel("controlPointStride")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setControlPointStride(value: Long) {
        val sel = ObjCRuntime.sel("setControlPointStride:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property controlPointFormat
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun controlPointFormat(): MTLAttributeFormat {
        val sel = ObjCRuntime.sel("controlPointFormat")
        return MTLAttributeFormat(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setControlPointFormat(value: MTLAttributeFormat) {
        val sel = ObjCRuntime.sel("setControlPointFormat:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property radiusBuffer
    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun radiusBuffer(): MemorySegment {
        val sel = ObjCRuntime.sel("radiusBuffer")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setRadiusBuffer(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setRadiusBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property radiusBufferOffset
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun radiusBufferOffset(): Long {
        val sel = ObjCRuntime.sel("radiusBufferOffset")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setRadiusBufferOffset(value: Long) {
        val sel = ObjCRuntime.sel("setRadiusBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property radiusFormat
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun radiusFormat(): MTLAttributeFormat {
        val sel = ObjCRuntime.sel("radiusFormat")
        return MTLAttributeFormat(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setRadiusFormat(value: MTLAttributeFormat) {
        val sel = ObjCRuntime.sel("setRadiusFormat:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property radiusStride
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun radiusStride(): Long {
        val sel = ObjCRuntime.sel("radiusStride")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setRadiusStride(value: Long) {
        val sel = ObjCRuntime.sel("setRadiusStride:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property indexBuffer
    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun indexBuffer(): MemorySegment {
        val sel = ObjCRuntime.sel("indexBuffer")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setIndexBuffer(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setIndexBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property indexBufferOffset
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun indexBufferOffset(): Long {
        val sel = ObjCRuntime.sel("indexBufferOffset")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setIndexBufferOffset(value: Long) {
        val sel = ObjCRuntime.sel("setIndexBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property indexType
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun indexType(): MTLIndexType {
        val sel = ObjCRuntime.sel("indexType")
        return MTLIndexType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setIndexType(value: MTLIndexType) {
        val sel = ObjCRuntime.sel("setIndexType:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property segmentCount
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun segmentCount(): Long {
        val sel = ObjCRuntime.sel("segmentCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setSegmentCount(value: Long) {
        val sel = ObjCRuntime.sel("setSegmentCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property segmentControlPointCount
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun segmentControlPointCount(): Long {
        val sel = ObjCRuntime.sel("segmentControlPointCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setSegmentControlPointCount(value: Long) {
        val sel = ObjCRuntime.sel("setSegmentControlPointCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property curveType
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun curveType(): MTLCurveType {
        val sel = ObjCRuntime.sel("curveType")
        return MTLCurveType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setCurveType(value: MTLCurveType) {
        val sel = ObjCRuntime.sel("setCurveType:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property curveBasis
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun curveBasis(): MTLCurveBasis {
        val sel = ObjCRuntime.sel("curveBasis")
        return MTLCurveBasis(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setCurveBasis(value: MTLCurveBasis) {
        val sel = ObjCRuntime.sel("setCurveBasis:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property curveEndCaps
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun curveEndCaps(): MTLCurveEndCaps {
        val sel = ObjCRuntime.sel("curveEndCaps")
        return MTLCurveEndCaps(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setCurveEndCaps(value: MTLCurveEndCaps) {
        val sel = ObjCRuntime.sel("setCurveEndCaps:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

}
