@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc.managed

import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import org.graphiks.kffi.objc.ObjCRuntime

/**
 * The ownership half of Objective-C's creation rule.
 *
 * These are extensions rather than members because `ObjCRuntime.kt` is generated: `kextract` rewrites
 * it wholesale, and `scripts/gen-kffi-objc.sh` preserves only `managed` and `appkit`, so a member
 * added there disappears at the next regeneration. Everything else in this file is public API, so it
 * is declared here instead of being hidden in `ObjCManagedRuntime`.
 */

/**
 * Allocates an instance of [className] without initializing it.
 *
 * This is the `+alloc` half of the creation rule: the returned instance carries one retain that the
 * caller owns. Send an initializer next, then either hand the result to [takeOwnership] or give that
 * retain back with [release]. Generated bindings never expose `alloc`, which forced callers to spell
 * the selector by hand.
 */
fun ObjCRuntime.allocate(className: String): MemorySegment {
    val allocated = msgSend(ValueLayout.ADDRESS, getClass(className), sel("alloc")) as MemorySegment
    check(allocated != MemorySegment.NULL) { "$className alloc returned nil" }
    return allocated
}

/**
 * Sends `retain` and returns [receiver], so it chains into [takeOwnership].
 *
 * A null reference is returned untouched, which lets a caller clean up unconditionally.
 */
fun ObjCRuntime.retain(receiver: MemorySegment): MemorySegment {
    if (receiver == MemorySegment.NULL) return receiver
    return msgSend(ValueLayout.ADDRESS, receiver, sel("retain")) as MemorySegment
}

/**
 * Sends `release`, balancing [allocate], [retain], or anything `new`/`copy` returned with a +1.
 *
 * Releasing a null reference is a no-op.
 */
fun ObjCRuntime.release(receiver: MemorySegment) {
    if (receiver == MemorySegment.NULL) return
    msgSend(null, receiver, sel("release"))
}
