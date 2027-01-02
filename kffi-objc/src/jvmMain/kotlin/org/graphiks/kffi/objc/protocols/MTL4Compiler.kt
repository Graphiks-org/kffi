@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: MTL4Compiler
 * Inherits protocols: NSObject
 */
@PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
interface MTL4Compiler {
    /** @return id<MTLLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newLibraryWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLDynamicLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newDynamicLibrary_error(library: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLDynamicLibrary> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newDynamicLibraryWithURL_error(url: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTLComputePipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newComputePipelineStateWithDescriptor_compilerTaskOptions_error(descriptor: MemorySegment, compilerTaskOptions: MemorySegment, error: MemorySegment): MTLComputePipelineState?

    /** @return id<MTLComputePipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newComputePipelineStateWithDescriptor_dynamicLinkingDescriptor_compilerTaskOptions_error(descriptor: MemorySegment, dynamicLinkingDescriptor: MemorySegment, compilerTaskOptions: MemorySegment, error: MemorySegment): MTLComputePipelineState?

    /** @return id<MTLRenderPipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newRenderPipelineStateWithDescriptor_compilerTaskOptions_error(descriptor: MemorySegment, compilerTaskOptions: MemorySegment, error: MemorySegment): MTLRenderPipelineState?

    /** @return id<MTLRenderPipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newRenderPipelineStateWithDescriptor_dynamicLinkingDescriptor_compilerTaskOptions_error(descriptor: MemorySegment, dynamicLinkingDescriptor: MemorySegment, compilerTaskOptions: MemorySegment, error: MemorySegment): MTLRenderPipelineState?

    /** @return id<MTLRenderPipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newRenderPipelineStateBySpecializationWithDescriptor_pipeline_error(descriptor: MemorySegment, pipeline: MemorySegment, error: MemorySegment): MTLRenderPipelineState?

    /** @return id<MTL4BinaryFunction> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newBinaryFunctionWithDescriptor_compilerTaskOptions_error(descriptor: MemorySegment, compilerTaskOptions: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTL4CompilerTask> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newLibraryWithDescriptor_completionHandler(descriptor: MemorySegment, completionHandler: MemorySegment): MemorySegment

    /** @return id<MTL4CompilerTask> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newDynamicLibrary_completionHandler(library: MemorySegment, completionHandler: MemorySegment): MemorySegment

    /** @return id<MTL4CompilerTask> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newDynamicLibraryWithURL_completionHandler(url: MemorySegment, completionHandler: MemorySegment): MemorySegment

    /** @return id<MTL4CompilerTask> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newComputePipelineStateWithDescriptor_compilerTaskOptions_completionHandler(descriptor: MemorySegment, compilerTaskOptions: MemorySegment, completionHandler: MemorySegment): MemorySegment

    /** @return id<MTL4CompilerTask> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newComputePipelineStateWithDescriptor_dynamicLinkingDescriptor_compilerTaskOptions_completionHandler(descriptor: MemorySegment, dynamicLinkingDescriptor: MemorySegment, compilerTaskOptions: MemorySegment, completionHandler: MemorySegment): MemorySegment

    /** @return id<MTL4CompilerTask> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newRenderPipelineStateWithDescriptor_compilerTaskOptions_completionHandler(descriptor: MemorySegment, compilerTaskOptions: MemorySegment, completionHandler: MemorySegment): MemorySegment

    /** @return id<MTL4CompilerTask> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newRenderPipelineStateWithDescriptor_dynamicLinkingDescriptor_compilerTaskOptions_completionHandler(descriptor: MemorySegment, dynamicLinkingDescriptor: MemorySegment, compilerTaskOptions: MemorySegment, completionHandler: MemorySegment): MemorySegment

    /** @return id<MTL4CompilerTask> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newRenderPipelineStateBySpecializationWithDescriptor_pipeline_completionHandler(descriptor: MemorySegment, pipeline: MemorySegment, completionHandler: MemorySegment): MemorySegment

    /** @return id<MTL4CompilerTask> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newBinaryFunctionWithDescriptor_compilerTaskOptions_completionHandler(descriptor: MemorySegment, compilerTaskOptions: MemorySegment, completionHandler: MemorySegment): MemorySegment

    /** @return id<MTL4MachineLearningPipelineState> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newMachineLearningPipelineStateWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MemorySegment

    /** @return id<MTL4CompilerTask> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun newMachineLearningPipelineStateWithDescriptor_completionHandler(descriptor: MemorySegment, completionHandler: MemorySegment): MemorySegment

    /** @return id<MTLDevice> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun device(): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun label(): MemorySegment

    /** @return id<MTL4PipelineDataSetSerializer> */
    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun pipelineDataSetSerializer(): MemorySegment

}
