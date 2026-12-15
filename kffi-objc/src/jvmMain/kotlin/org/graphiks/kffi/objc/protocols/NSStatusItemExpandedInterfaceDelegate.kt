@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: NSStatusItemExpandedInterfaceDelegate
 * Inherits protocols: NSObject
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
interface NSStatusItemExpandedInterfaceDelegate {
    @PlatformAvailability(platform = "ios", unavailable = true)
    fun statusItem_didBeginExpandedInterfaceSession(statusItem: MemorySegment, expandedInterfaceSession: MemorySegment): Unit

    @PlatformAvailability(platform = "ios", unavailable = true)
    fun statusItemDidEndExpandedInterfaceSession_animated(statusItem: MemorySegment, animated: Boolean): Unit

}
