@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: MTLComputePipelineState
 * Inherits protocols: MTLAllocation, NSObject
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
interface MTLComputePipelineState : MTLAllocation {
    /** @return id<MTLFunctionHandle> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun functionHandleWithName(name: MemorySegment): MemorySegment

    /** @return id<MTLFunctionHandle> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun functionHandleWithBinaryFunction(function: MemorySegment): MemorySegment

    /** @return id<MTLComputePipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newComputePipelineStateWithBinaryFunctions_error(additionalBinaryFunctions: MemorySegment, error: MemorySegment): MTLComputePipelineState?

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    fun imageblockMemoryLengthForDimensions(imageblockDimensions: MTLSize): Long

    /** @return id<MTLFunctionHandle> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun functionHandleWithFunction(function: MemorySegment): MemorySegment

    /** @return id<MTLComputePipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun newComputePipelineStateWithAdditionalBinaryFunctions_error(functions: MemorySegment, error: MemorySegment): MTLComputePipelineState?

    /** @return id<MTLVisibleFunctionTable> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun newVisibleFunctionTableWithDescriptor(descriptor: MemorySegment): MemorySegment

    /** @return id<MTLIntersectionFunctionTable> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun newIntersectionFunctionTableWithDescriptor(descriptor: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    fun recommendedPersistentThreadgroupsPerGridForThreadsPerThreadgroup(threadsPerThreadgroup: MTLSize): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun label(): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun reflection(): MemorySegment

    /** @return id<MTLDevice> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun device(): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun maxTotalThreadsPerThreadgroup(): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun threadExecutionWidth(): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    fun staticThreadgroupMemoryLength(): Long

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun supportIndirectCommandBuffers(): Boolean

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    fun gpuResourceID(): MTLResourceID

    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    fun shaderValidation(): MTLShaderValidation

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun requiredThreadsPerThreadgroup(): MTLSize

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    fun forwardProgressUsage(): MTLForwardProgressUsage

}

/**
 * Generated adapter for a borrowed Objective-C receiver conforming to [MTLComputePipelineState].
 * The caller owns the native pointer lifetime and must not retain this adapter past it.
 */
private class MTLComputePipelineStatePointerReceiver(private val ptr: MemorySegment) : MTLComputePipelineState, ObjCTypedReturnReceiver {
    override val objcTypedReturnPointer: MemorySegment get() = ptr

    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    override fun allocatedSize(): Long {
        val sel = ObjCRuntime.sel("allocatedSize")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun functionHandleWithName(name: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("functionHandleWithName:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, name) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun functionHandleWithBinaryFunction(function: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("functionHandleWithBinaryFunction:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, function) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun newComputePipelineStateWithBinaryFunctions_error(additionalBinaryFunctions: MemorySegment, error: MemorySegment): MTLComputePipelineState? {
        val sel = ObjCRuntime.sel("newComputePipelineStateWithBinaryFunctions:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, additionalBinaryFunctions, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLComputePipelineState() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 14, introducedMinor = 5, introducedSubminor = -1)
    override fun imageblockMemoryLengthForDimensions(imageblockDimensions: MTLSize): Long {
        val sel = ObjCRuntime.sel("imageblockMemoryLengthForDimensions:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, ObjCRuntime.ObjCStructArg(imageblockDimensions.segment, MTLSize.layout)) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun functionHandleWithFunction(function: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("functionHandleWithFunction:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, function) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun newComputePipelineStateWithAdditionalBinaryFunctions_error(functions: MemorySegment, error: MemorySegment): MTLComputePipelineState? {
        val sel = ObjCRuntime.sel("newComputePipelineStateWithAdditionalBinaryFunctions:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, functions, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLComputePipelineState() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun newVisibleFunctionTableWithDescriptor(descriptor: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newVisibleFunctionTableWithDescriptor:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun newIntersectionFunctionTableWithDescriptor(descriptor: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("newIntersectionFunctionTableWithDescriptor:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    override fun recommendedPersistentThreadgroupsPerGridForThreadsPerThreadgroup(threadsPerThreadgroup: MTLSize): Long {
        val sel = ObjCRuntime.sel("recommendedPersistentThreadgroupsPerGridForThreadsPerThreadgroup:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, ObjCRuntime.ObjCStructArg(threadsPerThreadgroup.segment, MTLSize.layout)) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun label(): MemorySegment {
        val sel = ObjCRuntime.sel("label")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun reflection(): MemorySegment {
        val sel = ObjCRuntime.sel("reflection")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun device(): MemorySegment {
        val sel = ObjCRuntime.sel("device")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun maxTotalThreadsPerThreadgroup(): Long {
        val sel = ObjCRuntime.sel("maxTotalThreadsPerThreadgroup")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun threadExecutionWidth(): Long {
        val sel = ObjCRuntime.sel("threadExecutionWidth")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 13, introducedSubminor = -1)
    override fun staticThreadgroupMemoryLength(): Long {
        val sel = ObjCRuntime.sel("staticThreadgroupMemoryLength")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "maccatalyst", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun supportIndirectCommandBuffers(): Boolean {
        val sel = ObjCRuntime.sel("supportIndirectCommandBuffers")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 13, introducedMinor = 0, introducedSubminor = -1)
    override fun gpuResourceID(): MTLResourceID {
        val sel = ObjCRuntime.sel("gpuResourceID")
        return MTLResourceID(ObjCRuntime.msgSendStruct(MTLResourceID.layout, ptr, sel))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 18, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    override fun shaderValidation(): MTLShaderValidation {
        val sel = ObjCRuntime.sel("shaderValidation")
        return MTLShaderValidation(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun requiredThreadsPerThreadgroup(): MTLSize {
        val sel = ObjCRuntime.sel("requiredThreadsPerThreadgroup")
        return MTLSize(ObjCRuntime.msgSendStruct(MTLSize.layout, ptr, sel))
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    override fun forwardProgressUsage(): MTLForwardProgressUsage {
        val sel = ObjCRuntime.sel("forwardProgressUsage")
        return MTLForwardProgressUsage(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }

}

/** Wraps this borrowed native receiver as [MTLComputePipelineState] without retaining it. */
fun MemorySegment.asMTLComputePipelineState(): MTLComputePipelineState = MTLComputePipelineStatePointerReceiver(this)

/**
 * Unwraps the borrowed native pointer behind this [MTLComputePipelineState].
 * Does not transfer ownership: the caller keeps the native lifetime rules.
 * Foreign implementations that do not wrap a native receiver are rejected.
 */
fun MTLComputePipelineState.asMemorySegment(): MemorySegment =
    (this as? ObjCTypedReturnReceiver)?.objcTypedReturnPointer
        ?: throw IllegalArgumentException("Object does not wrap a native MTLComputePipelineState receiver")
