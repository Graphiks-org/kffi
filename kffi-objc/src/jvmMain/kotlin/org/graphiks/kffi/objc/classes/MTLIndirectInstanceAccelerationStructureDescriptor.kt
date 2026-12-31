@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLIndirectInstanceAccelerationStructureDescriptor
 * Superclass: MTLAccelerationStructureDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
open class MTLIndirectInstanceAccelerationStructureDescriptor(override val ptr: MemorySegment) : MTLAccelerationStructureDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLIndirectInstanceAccelerationStructureDescriptor") } }

        @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
        @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
        fun descriptor(): MemorySegment {
            val sel = ObjCRuntime.sel("descriptor")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel) as MemorySegment
        }

    }

    // @property instanceDescriptorBuffer
    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun instanceDescriptorBuffer(): MemorySegment {
        val sel = ObjCRuntime.sel("instanceDescriptorBuffer")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstanceDescriptorBuffer(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setInstanceDescriptorBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property instanceDescriptorBufferOffset
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun instanceDescriptorBufferOffset(): Long {
        val sel = ObjCRuntime.sel("instanceDescriptorBufferOffset")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstanceDescriptorBufferOffset(value: Long) {
        val sel = ObjCRuntime.sel("setInstanceDescriptorBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property instanceDescriptorStride
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun instanceDescriptorStride(): Long {
        val sel = ObjCRuntime.sel("instanceDescriptorStride")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstanceDescriptorStride(value: Long) {
        val sel = ObjCRuntime.sel("setInstanceDescriptorStride:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxInstanceCount
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun maxInstanceCount(): Long {
        val sel = ObjCRuntime.sel("maxInstanceCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxInstanceCount(value: Long) {
        val sel = ObjCRuntime.sel("setMaxInstanceCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property instanceCountBuffer
    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun instanceCountBuffer(): MemorySegment {
        val sel = ObjCRuntime.sel("instanceCountBuffer")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstanceCountBuffer(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setInstanceCountBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property instanceCountBufferOffset
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun instanceCountBufferOffset(): Long {
        val sel = ObjCRuntime.sel("instanceCountBufferOffset")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstanceCountBufferOffset(value: Long) {
        val sel = ObjCRuntime.sel("setInstanceCountBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property instanceDescriptorType
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun instanceDescriptorType(): MTLAccelerationStructureInstanceDescriptorType {
        val sel = ObjCRuntime.sel("instanceDescriptorType")
        return MTLAccelerationStructureInstanceDescriptorType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstanceDescriptorType(value: MTLAccelerationStructureInstanceDescriptorType) {
        val sel = ObjCRuntime.sel("setInstanceDescriptorType:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property motionTransformBuffer
    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun motionTransformBuffer(): MemorySegment {
        val sel = ObjCRuntime.sel("motionTransformBuffer")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setMotionTransformBuffer(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setMotionTransformBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property motionTransformBufferOffset
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun motionTransformBufferOffset(): Long {
        val sel = ObjCRuntime.sel("motionTransformBufferOffset")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setMotionTransformBufferOffset(value: Long) {
        val sel = ObjCRuntime.sel("setMotionTransformBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxMotionTransformCount
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun maxMotionTransformCount(): Long {
        val sel = ObjCRuntime.sel("maxMotionTransformCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxMotionTransformCount(value: Long) {
        val sel = ObjCRuntime.sel("setMaxMotionTransformCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property motionTransformCountBuffer
    /** @return id<MTLBuffer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun motionTransformCountBuffer(): MemorySegment {
        val sel = ObjCRuntime.sel("motionTransformCountBuffer")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setMotionTransformCountBuffer(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setMotionTransformCountBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property motionTransformCountBufferOffset
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun motionTransformCountBufferOffset(): Long {
        val sel = ObjCRuntime.sel("motionTransformCountBufferOffset")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setMotionTransformCountBufferOffset(value: Long) {
        val sel = ObjCRuntime.sel("setMotionTransformCountBufferOffset:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property instanceTransformationMatrixLayout
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun instanceTransformationMatrixLayout(): MTLMatrixLayout {
        val sel = ObjCRuntime.sel("instanceTransformationMatrixLayout")
        return MTLMatrixLayout(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun setInstanceTransformationMatrixLayout(value: MTLMatrixLayout) {
        val sel = ObjCRuntime.sel("setInstanceTransformationMatrixLayout:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property motionTransformType
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun motionTransformType(): MTLTransformType {
        val sel = ObjCRuntime.sel("motionTransformType")
        return MTLTransformType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun setMotionTransformType(value: MTLTransformType) {
        val sel = ObjCRuntime.sel("setMotionTransformType:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property motionTransformStride
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun motionTransformStride(): Long {
        val sel = ObjCRuntime.sel("motionTransformStride")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun setMotionTransformStride(value: Long) {
        val sel = ObjCRuntime.sel("setMotionTransformStride:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

}
