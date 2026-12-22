@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * {@snippet lang=c : TransformProcessType typedef OSStatus = Int((typedef ProcessSerialNumber = Declared(ProcessSerialNumber))*,typedef ProcessApplicationTransformState = UNSIGNED = Int)
 */
private val TransformProcessType_DESC: FunctionDescriptor = FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.ADDRESS, ValueLayout.JAVA_INT)
private val TransformProcessType_ADDR: MemorySegment by lazy { LOOKUP.find("TransformProcessType").orElseThrow() }
private val TransformProcessType_HANDLE: MethodHandle by lazy { Linker.nativeLinker().downcallHandle(TransformProcessType_ADDR, TransformProcessType_DESC) }

@PlatformAvailability(platform = "macos", introducedMajor = 10, introducedMinor = 3, introducedSubminor = -1)
fun TransformProcessType(arg0: MemorySegment, arg1: Int): Int {
    try {
        return TransformProcessType_HANDLE.invokeExact(arg0, arg1) as Int
    } catch (ex: Error) {
        throw ex
    } catch (ex: RuntimeException) {
        throw ex
    } catch (ex: Throwable) {
        throw AssertionError("should not reach here", ex)
    }
}
