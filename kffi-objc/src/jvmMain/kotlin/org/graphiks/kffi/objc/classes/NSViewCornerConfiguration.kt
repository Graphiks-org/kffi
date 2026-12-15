@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: NSViewCornerConfiguration
 * Superclass: NSObject
 */
@PlatformAvailability(platform = "ios", unavailable = true)
@PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
open class NSViewCornerConfiguration(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("NSViewCornerConfiguration") } }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun configurationWithRadius(radius: MemorySegment): MemorySegment {
            val sel = ObjCRuntime.sel("configurationWithRadius:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, radius) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun configurationWithTopLeftRadius_topRightRadius_bottomLeftRadius_bottomRightRadius(topLeftRadius: MemorySegment, topRightRadius: MemorySegment, bottomLeftRadius: MemorySegment, bottomRightRadius: MemorySegment): MemorySegment {
            val sel = ObjCRuntime.sel("configurationWithTopLeftRadius:topRightRadius:bottomLeftRadius:bottomRightRadius:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, topLeftRadius, topRightRadius, bottomLeftRadius, bottomRightRadius) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun capsuleCornerConfigurationWithMaximumRadius(maximumRadius: Double): MemorySegment {
            val sel = ObjCRuntime.sel("capsuleCornerConfigurationWithMaximumRadius:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, maximumRadius) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun configurationWithUniformRadius(radius: MemorySegment): MemorySegment {
            val sel = ObjCRuntime.sel("configurationWithUniformRadius:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, radius) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun configurationWithUniformRadius_topLeftRadius_topRightRadius_bottomLeftRadius_bottomRightRadius(radius: MemorySegment, topLeftRadius: MemorySegment, topRightRadius: MemorySegment, bottomLeftRadius: MemorySegment, bottomRightRadius: MemorySegment): MemorySegment {
            val sel = ObjCRuntime.sel("configurationWithUniformRadius:topLeftRadius:topRightRadius:bottomLeftRadius:bottomRightRadius:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, radius, topLeftRadius, topRightRadius, bottomLeftRadius, bottomRightRadius) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun configurationWithUniformTopRadius_bottomRadius(topRadius: MemorySegment, bottomRadius: MemorySegment): MemorySegment {
            val sel = ObjCRuntime.sel("configurationWithUniformTopRadius:bottomRadius:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, topRadius, bottomRadius) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun configurationWithUniformLeftRadius_rightRadius(leftRadius: MemorySegment, rightRadius: MemorySegment): MemorySegment {
            val sel = ObjCRuntime.sel("configurationWithUniformLeftRadius:rightRadius:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, leftRadius, rightRadius) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun configurationWithUniformTopRadius_bottomLeftRadius_bottomRightRadius(topRadius: MemorySegment, bottomLeftRadius: MemorySegment, bottomRightRadius: MemorySegment): MemorySegment {
            val sel = ObjCRuntime.sel("configurationWithUniformTopRadius:bottomLeftRadius:bottomRightRadius:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, topRadius, bottomLeftRadius, bottomRightRadius) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun configurationWithUniformBottomRadius_topLeftRadius_topRightRadius(bottomRadius: MemorySegment, topLeftRadius: MemorySegment, topRightRadius: MemorySegment): MemorySegment {
            val sel = ObjCRuntime.sel("configurationWithUniformBottomRadius:topLeftRadius:topRightRadius:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, bottomRadius, topLeftRadius, topRightRadius) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun configurationWithUniformLeftRadius_topRightRadius_bottomRightRadius(leftRadius: MemorySegment, topRightRadius: MemorySegment, bottomRightRadius: MemorySegment): MemorySegment {
            val sel = ObjCRuntime.sel("configurationWithUniformLeftRadius:topRightRadius:bottomRightRadius:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, leftRadius, topRightRadius, bottomRightRadius) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun configurationWithUniformRightRadius_topLeftRadius_bottomLeftRadius(rightRadius: MemorySegment, topLeftRadius: MemorySegment, bottomLeftRadius: MemorySegment): MemorySegment {
            val sel = ObjCRuntime.sel("configurationWithUniformRightRadius:topLeftRadius:bottomLeftRadius:")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel, rightRadius, topLeftRadius, bottomLeftRadius) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        @PlatformAvailability(platform = "all", unavailable = true)
        fun new(): MemorySegment {
            val sel = ObjCRuntime.sel("new")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel) as MemorySegment
        }

        @PlatformAvailability(platform = "ios", unavailable = true)
        fun capsuleCornerConfiguration(): MemorySegment {
            val sel = ObjCRuntime.sel("capsuleCornerConfiguration")
            return ObjCRuntime.msgSend(ValueLayout.ADDRESS, _class, sel) as MemorySegment
        }

    }

    @PlatformAvailability(platform = "ios", unavailable = true)
    @PlatformAvailability(platform = "all", unavailable = true)
    open fun init(): MemorySegment {
        val sel = ObjCRuntime.sel("init")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

}
