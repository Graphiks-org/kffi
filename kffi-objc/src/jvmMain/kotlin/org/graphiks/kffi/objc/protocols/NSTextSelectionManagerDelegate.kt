@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: NSTextSelectionManagerDelegate
 * Inherits protocols: NSObject
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
interface NSTextSelectionManagerDelegate {
    @PlatformAvailability(platform = "ios", unavailable = true)
    // @optional
    fun selectionManager_shouldBeginSelectionAtPoint(selectionManager: MemorySegment, point: NSPoint): Boolean =
        throw UnsupportedOperationException("Optional ObjC method 'selectionManager:shouldBeginSelectionAtPoint:' not implemented")

    @PlatformAvailability(platform = "ios", unavailable = true)
    // @optional
    fun selectionManagerWillBeginSelection(selectionManager: MemorySegment): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'selectionManagerWillBeginSelection:' not implemented")

    @PlatformAvailability(platform = "ios", unavailable = true)
    // @optional
    fun selectionManagerDidEndSelection(selectionManager: MemorySegment): Unit =
        throw UnsupportedOperationException("Optional ObjC method 'selectionManagerDidEndSelection:' not implemented")

    /** @return id<NSTextLocation> */
    @PlatformAvailability(platform = "ios", unavailable = true)
    // @optional
    fun selectionManager_locationOfTextContainerAtPoint(selectionManager: MemorySegment, point: NSPoint): MemorySegment =
        throw UnsupportedOperationException("Optional ObjC method 'selectionManager:locationOfTextContainerAtPoint:' not implemented")

    @PlatformAvailability(platform = "ios", unavailable = true)
    // @optional
    fun selectionManager_frameOfTextContainerAtPoint(selectionManager: MemorySegment, point: NSPoint): NSRect =
        throw UnsupportedOperationException("Optional ObjC method 'selectionManager:frameOfTextContainerAtPoint:' not implemented")

    @PlatformAvailability(platform = "ios", unavailable = true)
    // @optional
    fun selectionManager_makeDraggingSessionWithGesture(selectionManager: MemorySegment, gesture: MemorySegment): MemorySegment =
        throw UnsupportedOperationException("Optional ObjC method 'selectionManager:makeDraggingSessionWithGesture:' not implemented")

    @PlatformAvailability(platform = "ios", unavailable = true)
    fun textSelection(): MemorySegment

    @PlatformAvailability(platform = "ios", unavailable = true)
    fun setTextSelection(textSelection: MemorySegment): Unit

}
