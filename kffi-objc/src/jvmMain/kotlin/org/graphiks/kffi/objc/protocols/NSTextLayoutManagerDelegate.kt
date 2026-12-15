@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: NSTextLayoutManagerDelegate
 * Inherits protocols: NSObject
 */
@PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "watchos", unavailable = true)
@PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
interface NSTextLayoutManagerDelegate {
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "watchos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun textLayoutManager_textLayoutFragmentForLocation_inTextElement(textLayoutManager: MemorySegment, location: MemorySegment, textElement: MemorySegment): MemorySegment =
        throw UnsupportedOperationException("Optional ObjC method 'textLayoutManager:textLayoutFragmentForLocation:inTextElement:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "watchos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun textLayoutManager_shouldBreakLineBeforeLocation_hyphenating(textLayoutManager: MemorySegment, location: MemorySegment, hyphenating: Boolean): Boolean =
        throw UnsupportedOperationException("Optional ObjC method 'textLayoutManager:shouldBreakLineBeforeLocation:hyphenating:' not implemented")

    /** @return NSDictionary<NSAttributedStringKey,id> * */
    @PlatformAvailability(platform = "ios", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 12, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 15, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "watchos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 1, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun textLayoutManager_renderingAttributesForLink_atLocation_defaultAttributes(textLayoutManager: MemorySegment, link: MemorySegment, location: MemorySegment, renderingAttributes: MemorySegment): MemorySegment =
        throw UnsupportedOperationException("Optional ObjC method 'textLayoutManager:renderingAttributesForLink:atLocation:defaultAttributes:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "watchos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun textLayoutManager_cacheTextAttachmentViewProvider_forTextAttachment(textLayoutManager: MemorySegment, viewProvider: MemorySegment, textAttachment: MemorySegment): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'textLayoutManager:cacheTextAttachmentViewProvider:forTextAttachment:' not implemented")

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "watchos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    // @optional
    fun textLayoutManager_retrieveCachedTextAttachmentViewProviderForTextAttachment(textLayoutManager: MemorySegment, attachment: MemorySegment): MemorySegment =
        throw UnsupportedOperationException("Optional ObjC method 'textLayoutManager:retrieveCachedTextAttachmentViewProviderForTextAttachment:' not implemented")

}
