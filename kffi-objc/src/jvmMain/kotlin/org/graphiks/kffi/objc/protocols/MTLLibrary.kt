@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: MTLLibrary
 * Inherits protocols: NSObject
 */
@PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
interface MTLLibrary {
    /** @return id<MTLFunction> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun newFunctionWithName(functionName: MemorySegment): MTLFunction?

    /** @return id<MTLFunction> */
    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun newFunctionWithName_constantValues_error(name: MemorySegment, constantValues: MemorySegment, error: MemorySegment): MTLFunction?

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    fun newFunctionWithName_constantValues_completionHandler(name: MemorySegment, constantValues: MemorySegment, completionHandler: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    fun reflectionForFunctionWithName(functionName: MemorySegment): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun newFunctionWithDescriptor_completionHandler(descriptor: MemorySegment, completionHandler: MemorySegment): Unit

    /** @return id<MTLFunction> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun newFunctionWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MTLFunction?

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun newIntersectionFunctionWithDescriptor_completionHandler(descriptor: MemorySegment, completionHandler: MemorySegment): Unit

    /** @return id<MTLFunction> */
    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    fun newIntersectionFunctionWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MTLFunction?

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun label(): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun setLabel(label: MemorySegment): Unit

    /** @return id<MTLDevice> */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun device(): MemorySegment

    /** @return NSArray<NSString *> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    fun functionNames(): MemorySegment

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun type(): MTLLibraryType

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    fun installName(): MemorySegment

}

/**
 * Generated adapter for a borrowed Objective-C receiver conforming to [MTLLibrary].
 * The caller owns the native pointer lifetime and must not retain this adapter past it.
 */
private class MTLLibraryPointerReceiver(private val ptr: MemorySegment) : MTLLibrary, ObjCTypedReturnReceiver {
    override val objcTypedReturnPointer: MemorySegment get() = ptr

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun newFunctionWithName(functionName: MemorySegment): MTLFunction? {
        val sel = ObjCRuntime.sel("newFunctionWithName:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, functionName) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLFunction() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun newFunctionWithName_constantValues_error(name: MemorySegment, constantValues: MemorySegment, error: MemorySegment): MTLFunction? {
        val sel = ObjCRuntime.sel("newFunctionWithName:constantValues:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, name, constantValues, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLFunction() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 10, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 12, introducedSubminor = -1)
    override fun newFunctionWithName_constantValues_completionHandler(name: MemorySegment, constantValues: MemorySegment, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newFunctionWithName:constantValues:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, name, constantValues, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 26, introducedMinor = 0, introducedSubminor = -1)
    override fun reflectionForFunctionWithName(functionName: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("reflectionForFunctionWithName:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, functionName) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun newFunctionWithDescriptor_completionHandler(descriptor: MemorySegment, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newFunctionWithDescriptor:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, descriptor, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun newFunctionWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MTLFunction? {
        val sel = ObjCRuntime.sel("newFunctionWithDescriptor:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLFunction() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun newIntersectionFunctionWithDescriptor_completionHandler(descriptor: MemorySegment, completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("newIntersectionFunctionWithDescriptor:completionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, descriptor, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 16, introducedMinor = 0, introducedSubminor = -1)
    override fun newIntersectionFunctionWithDescriptor_error(descriptor: MemorySegment, error: MemorySegment): MTLFunction? {
        val sel = ObjCRuntime.sel("newIntersectionFunctionWithDescriptor:error:")
        return (ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, descriptor, error) as MemorySegment).let { value -> if (value == MemorySegment.NULL) null else value.asMTLFunction() }
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun label(): MemorySegment {
        val sel = ObjCRuntime.sel("label")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun setLabel(label: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("setLabel:")
        ObjCRuntime.msgSend(null, ptr, sel, label)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun device(): MemorySegment {
        val sel = ObjCRuntime.sel("device")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 8, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 11, introducedSubminor = -1)
    override fun functionNames(): MemorySegment {
        val sel = ObjCRuntime.sel("functionNames")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun type(): MTLLibraryType {
        val sel = ObjCRuntime.sel("type")
        return MTLLibraryType(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel) as Long)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 14, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 11, introducedMinor = 0, introducedSubminor = -1)
    override fun installName(): MemorySegment {
        val sel = ObjCRuntime.sel("installName")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

}

/** Wraps this borrowed native receiver as [MTLLibrary] without retaining it. */
fun MemorySegment.asMTLLibrary(): MTLLibrary = MTLLibraryPointerReceiver(this)
