package org.graphiks.kffi.objc.managed

import org.graphiks.kffi.objc.NSObject
import org.graphiks.kffi.objc.ObjCRuntime
import java.lang.foreign.ValueLayout
import java.util.concurrent.atomic.AtomicBoolean

/** One explicit strong Objective-C ownership claim for [value]. */
class ObjCStrongRef<out T : NSObject> internal constructor(
    val value: T,
) : AutoCloseable {
    private val closed = AtomicBoolean()

    override fun close() {
        if (closed.compareAndSet(false, true)) {
            ObjCManagedRuntime.release(value.ptr)
        }
    }
}

/** Retains this Objective-C object and returns an idempotent owner for that retain. */
fun <T : NSObject> T.retainStrong(): ObjCStrongRef<T> {
    ObjCManagedRuntime.retain(ptr)
    return ObjCStrongRef(this)
}

/**
 * Takes ownership of an object that already carries the caller's +1.
 *
 * Use this for what `alloc`, `new`, `copy` or `mutableCopy` returned: [retainStrong] would add a
 * second retain and leave the original one to leak. Closing the returned owner spends that +1
 * exactly once, and closing it again does nothing.
 */
fun <T : NSObject> T.takeOwnership(): ObjCStrongRef<T> = ObjCStrongRef(this)

/** Queries the receiver through Objective-C's real `respondsToSelector:` dispatch. */
fun NSObject.respondsToSelector(selectorName: String): Boolean = ObjCRuntime.msgSend(
    ValueLayout.JAVA_BOOLEAN,
    ptr,
    ObjCRuntime.sel("respondsToSelector:"),
    ObjCRuntime.sel(selectorName),
) as Boolean
