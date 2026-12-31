@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTL4InstanceAccelerationStructureDescriptor
 * Superclass: MTL4AccelerationStructureDescriptor
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
open class MTL4InstanceAccelerationStructureDescriptor(override val ptr: MemorySegment) : MTL4AccelerationStructureDescriptor(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTL4InstanceAccelerationStructureDescriptor") } }

    }

    // @property instanceDescriptorBuffer
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun instanceDescriptorBuffer(): MTL4BufferRange {
        val sel = ObjCRuntime.sel("instanceDescriptorBuffer")
        return MTL4BufferRange(ObjCRuntime.msgSendStruct(MTL4BufferRange.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstanceDescriptorBuffer(value: MTL4BufferRange) {
        val sel = ObjCRuntime.sel("setInstanceDescriptorBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTL4BufferRange.layout))
    }

    // @property instanceDescriptorStride
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun instanceDescriptorStride(): Long {
        val sel = ObjCRuntime.sel("instanceDescriptorStride")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstanceDescriptorStride(value: Long) {
        val sel = ObjCRuntime.sel("setInstanceDescriptorStride:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property instanceCount
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun instanceCount(): Long {
        val sel = ObjCRuntime.sel("instanceCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstanceCount(value: Long) {
        val sel = ObjCRuntime.sel("setInstanceCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property instanceDescriptorType
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun instanceDescriptorType(): MTLAccelerationStructureInstanceDescriptorType {
        val sel = ObjCRuntime.sel("instanceDescriptorType")
        return MTLAccelerationStructureInstanceDescriptorType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstanceDescriptorType(value: MTLAccelerationStructureInstanceDescriptorType) {
        val sel = ObjCRuntime.sel("setInstanceDescriptorType:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property motionTransformBuffer
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun motionTransformBuffer(): MTL4BufferRange {
        val sel = ObjCRuntime.sel("motionTransformBuffer")
        return MTL4BufferRange(ObjCRuntime.msgSendStruct(MTL4BufferRange.layout, ptr, sel))
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMotionTransformBuffer(value: MTL4BufferRange) {
        val sel = ObjCRuntime.sel("setMotionTransformBuffer:")
        ObjCRuntime.msgSend(null, ptr, sel, ObjCRuntime.ObjCStructArg(value.segment, MTL4BufferRange.layout))
    }

    // @property motionTransformCount
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun motionTransformCount(): Long {
        val sel = ObjCRuntime.sel("motionTransformCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMotionTransformCount(value: Long) {
        val sel = ObjCRuntime.sel("setMotionTransformCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property instanceTransformationMatrixLayout
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun instanceTransformationMatrixLayout(): MTLMatrixLayout {
        val sel = ObjCRuntime.sel("instanceTransformationMatrixLayout")
        return MTLMatrixLayout(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInstanceTransformationMatrixLayout(value: MTLMatrixLayout) {
        val sel = ObjCRuntime.sel("setInstanceTransformationMatrixLayout:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property motionTransformType
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun motionTransformType(): MTLTransformType {
        val sel = ObjCRuntime.sel("motionTransformType")
        return MTLTransformType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMotionTransformType(value: MTLTransformType) {
        val sel = ObjCRuntime.sel("setMotionTransformType:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property motionTransformStride
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun motionTransformStride(): Long {
        val sel = ObjCRuntime.sel("motionTransformStride")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setMotionTransformStride(value: Long) {
        val sel = ObjCRuntime.sel("setMotionTransformStride:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

}
