@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: MTLIndirectCommandBufferDescriptor
 * Superclass: NSObject
 * Protocols: NSCopying
 */
@PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
open class MTLIndirectCommandBufferDescriptor(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("MTLIndirectCommandBufferDescriptor") } }

    }

    // @property commandTypes
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun commandTypes(): MTLIndirectCommandType {
        val sel = ObjCRuntime.sel("commandTypes")
        return MTLIndirectCommandType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun setCommandTypes(value: MTLIndirectCommandType) {
        val sel = ObjCRuntime.sel("setCommandTypes:")
        ObjCRuntime.msgSend(null, ptr, sel, value.rawValue)
    }

    // @property inheritPipelineState
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun inheritPipelineState(): Boolean {
        val sel = ObjCRuntime.sel("inheritPipelineState")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun setInheritPipelineState(value: Boolean) {
        val sel = ObjCRuntime.sel("setInheritPipelineState:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property inheritBuffers
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun inheritBuffers(): Boolean {
        val sel = ObjCRuntime.sel("inheritBuffers")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun setInheritBuffers(value: Boolean) {
        val sel = ObjCRuntime.sel("setInheritBuffers:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property inheritDepthStencilState
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun inheritDepthStencilState(): Boolean {
        val sel = ObjCRuntime.sel("inheritDepthStencilState")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInheritDepthStencilState(value: Boolean) {
        val sel = ObjCRuntime.sel("setInheritDepthStencilState:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property inheritDepthBias
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun inheritDepthBias(): Boolean {
        val sel = ObjCRuntime.sel("inheritDepthBias")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInheritDepthBias(value: Boolean) {
        val sel = ObjCRuntime.sel("setInheritDepthBias:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property inheritDepthClipMode
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun inheritDepthClipMode(): Boolean {
        val sel = ObjCRuntime.sel("inheritDepthClipMode")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInheritDepthClipMode(value: Boolean) {
        val sel = ObjCRuntime.sel("setInheritDepthClipMode:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property inheritCullMode
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun inheritCullMode(): Boolean {
        val sel = ObjCRuntime.sel("inheritCullMode")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInheritCullMode(value: Boolean) {
        val sel = ObjCRuntime.sel("setInheritCullMode:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property inheritFrontFacingWinding
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun inheritFrontFacingWinding(): Boolean {
        val sel = ObjCRuntime.sel("inheritFrontFacingWinding")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInheritFrontFacingWinding(value: Boolean) {
        val sel = ObjCRuntime.sel("setInheritFrontFacingWinding:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property inheritTriangleFillMode
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun inheritTriangleFillMode(): Boolean {
        val sel = ObjCRuntime.sel("inheritTriangleFillMode")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setInheritTriangleFillMode(value: Boolean) {
        val sel = ObjCRuntime.sel("setInheritTriangleFillMode:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxVertexBufferBindCount
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun maxVertexBufferBindCount(): Long {
        val sel = ObjCRuntime.sel("maxVertexBufferBindCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun setMaxVertexBufferBindCount(value: Long) {
        val sel = ObjCRuntime.sel("setMaxVertexBufferBindCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxFragmentBufferBindCount
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun maxFragmentBufferBindCount(): Long {
        val sel = ObjCRuntime.sel("maxFragmentBufferBindCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 14, introducedSubminor = -1)
    open fun setMaxFragmentBufferBindCount(value: Long) {
        val sel = ObjCRuntime.sel("setMaxFragmentBufferBindCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxKernelBufferBindCount
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun maxKernelBufferBindCount(): Long {
        val sel = ObjCRuntime.sel("maxKernelBufferBindCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxKernelBufferBindCount(value: Long) {
        val sel = ObjCRuntime.sel("setMaxKernelBufferBindCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxKernelThreadgroupMemoryBindCount
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun maxKernelThreadgroupMemoryBindCount(): Long {
        val sel = ObjCRuntime.sel("maxKernelThreadgroupMemoryBindCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setMaxKernelThreadgroupMemoryBindCount(value: Long) {
        val sel = ObjCRuntime.sel("setMaxKernelThreadgroupMemoryBindCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxObjectBufferBindCount
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun maxObjectBufferBindCount(): Long {
        val sel = ObjCRuntime.sel("maxObjectBufferBindCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun setMaxObjectBufferBindCount(value: Long) {
        val sel = ObjCRuntime.sel("setMaxObjectBufferBindCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxMeshBufferBindCount
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun maxMeshBufferBindCount(): Long {
        val sel = ObjCRuntime.sel("maxMeshBufferBindCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun setMaxMeshBufferBindCount(value: Long) {
        val sel = ObjCRuntime.sel("setMaxMeshBufferBindCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property maxObjectThreadgroupMemoryBindCount
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun maxObjectThreadgroupMemoryBindCount(): Long {
        val sel = ObjCRuntime.sel("maxObjectThreadgroupMemoryBindCount")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 18, introducedMinor = 1, introducedSubminor = -1)
    @PlatformAvailability(platform = "xros", introducedMajor = 2, introducedMinor = 1, introducedSubminor = -1)
    open fun setMaxObjectThreadgroupMemoryBindCount(value: Long) {
        val sel = ObjCRuntime.sel("setMaxObjectThreadgroupMemoryBindCount:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property supportRayTracing
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    open fun supportRayTracing(): Boolean {
        val sel = ObjCRuntime.sel("supportRayTracing")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    open fun setSupportRayTracing(value: Boolean) {
        val sel = ObjCRuntime.sel("setSupportRayTracing:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property supportDynamicAttributeStride
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun supportDynamicAttributeStride(): Boolean {
        val sel = ObjCRuntime.sel("supportDynamicAttributeStride")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 17, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    open fun setSupportDynamicAttributeStride(value: Boolean) {
        val sel = ObjCRuntime.sel("setSupportDynamicAttributeStride:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property supportColorAttachmentMapping
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun supportColorAttachmentMapping(): Boolean {
        val sel = ObjCRuntime.sel("supportColorAttachmentMapping")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    open fun setSupportColorAttachmentMapping(value: Boolean) {
        val sel = ObjCRuntime.sel("setSupportColorAttachmentMapping:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

}

/** Required by Objective-C protocol NSCopying. */
fun MTLIndirectCommandBufferDescriptor.copyWithZone(zone: NSZonePointer): MemorySegment {
    val sel = ObjCRuntime.sel("copyWithZone:")
    return ObjCRuntime.msgSend(ValueLayout.ADDRESS, this.ptr, sel, zone.segment) as MemorySegment
}
