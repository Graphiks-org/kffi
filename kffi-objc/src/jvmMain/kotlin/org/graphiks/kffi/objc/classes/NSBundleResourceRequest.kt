@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: NSBundleResourceRequest
 * Superclass: NSObject
 * Protocols: NSProgressReporting
 */
@PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
@PlatformAvailability(platform = "macos", unavailable = true)
@PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
@PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
open class NSBundleResourceRequest(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("NSBundleResourceRequest") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "all", unavailable = true)
    open fun init(): MemorySegment {
        val sel = ObjCRuntime.sel("init")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    open fun initWithTags(tags: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("initWithTags:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, tags) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    open fun initWithTags_bundle(tags: MemorySegment, bundle: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("initWithTags:bundle:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, tags, bundle) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    open fun beginAccessingResourcesWithCompletionHandler(completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("beginAccessingResourcesWithCompletionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    open fun conditionallyBeginAccessingResourcesWithCompletionHandler(completionHandler: MemorySegment): Unit {
        val sel = ObjCRuntime.sel("conditionallyBeginAccessingResourcesWithCompletionHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, completionHandler)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    open fun endAccessingResources(): Unit {
        val sel = ObjCRuntime.sel("endAccessingResources")
        ObjCRuntime.msgSend(null, ptr, sel)
    }

    // @property loadingPriority
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    open fun loadingPriority(): Double {
        val sel = ObjCRuntime.sel("loadingPriority")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_DOUBLE, ptr, sel) as Double
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    open fun setLoadingPriority(value: Double) {
        val sel = ObjCRuntime.sel("setLoadingPriority:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

    // @property tags
    /** @return NSSet<NSString *> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    open fun tags(): MemorySegment {
        val sel = ObjCRuntime.sel("tags")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    // @property bundle
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    open fun bundle(): MemorySegment {
        val sel = ObjCRuntime.sel("bundle")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    // @property progress
    @PlatformAvailability(platform = "ios", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "macos", unavailable = true)
    @PlatformAvailability(platform = "tvos", introducedMajor = 9, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    @PlatformAvailability(platform = "watchos", introducedMajor = 2, introducedMinor = 0, introducedSubminor = -1, deprecated = true, deprecatedMajor = 27, deprecatedMinor = 0, deprecatedSubminor = -1, message = "Use Background Assets instead.")
    open fun progress(): MemorySegment {
        val sel = ObjCRuntime.sel("progress")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

}
