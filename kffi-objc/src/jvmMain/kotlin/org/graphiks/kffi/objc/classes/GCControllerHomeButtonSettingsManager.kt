@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM wrapper for Objective-C class: GCControllerHomeButtonSettingsManager
 * Superclass: NSObject
 */
@PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
@PlatformAvailability(platform = "tvos", unavailable = true)
@PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
open class GCControllerHomeButtonSettingsManager(override val ptr: MemorySegment) : NSObject(ptr) {
    companion object {
        private val _class: MemorySegment by lazy { LOOKUP.let { ObjCRuntime.getClass("GCControllerHomeButtonSettingsManager") } }

    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun initWithQueue(queue: MemorySegment): MemorySegment {
        val sel = ObjCRuntime.sel("initWithQueue:")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel, queue) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun init(): MemorySegment {
        val sel = ObjCRuntime.sel("init")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun openControllerHomeButtonSettingsForActivity_error(activity: GCControllerHomeButtonSettingsCustomizationActivity, error: MemorySegment): Boolean {
        val sel = ObjCRuntime.sel("openControllerHomeButtonSettingsForActivity:error:")
        return ObjCRuntime.msgSend(ValueLayout.JAVA_BOOLEAN, ptr, sel, activity.rawValue, error) as Boolean
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun readControllerHomeButtonSystemAction_withError(customization: MemorySegment, error: MemorySegment): GCControllerHomeButtonSettingSystemAction {
        val sel = ObjCRuntime.sel("readControllerHomeButtonSystemAction:withError:")
        return GCControllerHomeButtonSettingSystemAction(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, customization, error) as Long)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun readControllerHomeButtonSystemActionWithError(error: MemorySegment): GCControllerHomeButtonSettingSystemAction {
        val sel = ObjCRuntime.sel("readControllerHomeButtonSystemActionWithError:")
        return GCControllerHomeButtonSettingSystemAction(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, error) as Long)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun readControllerHomeButtonInAppAction_withError(customization: MemorySegment, error: MemorySegment): GCControllerHomeButtonSettingInAppAction {
        val sel = ObjCRuntime.sel("readControllerHomeButtonInAppAction:withError:")
        return GCControllerHomeButtonSettingInAppAction(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, customization, error) as Long)
    }

    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun readControllerHomeButtonInAppActionWithError(error: MemorySegment): GCControllerHomeButtonSettingInAppAction {
        val sel = ObjCRuntime.sel("readControllerHomeButtonInAppActionWithError:")
        return GCControllerHomeButtonSettingInAppAction(ObjCRuntime.msgSend(ValueLayout.JAVA_LONG, ptr, sel, error) as Long)
    }

    // @property settingsDidChangeHandler
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun settingsDidChangeHandler(): MemorySegment {
        val sel = ObjCRuntime.sel("settingsDidChangeHandler")
        return ObjCRuntime.msgSend(ValueLayout.ADDRESS, ptr, sel) as MemorySegment
    }
    @PlatformAvailability(platform = "ios", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "macos", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    @PlatformAvailability(platform = "tvos", unavailable = true)
    @PlatformAvailability(platform = "xros", introducedMajor = 27, introducedMinor = 0, introducedSubminor = -1)
    open fun setSettingsDidChangeHandler(value: MemorySegment) {
        val sel = ObjCRuntime.sel("setSettingsDidChangeHandler:")
        ObjCRuntime.msgSend(null, ptr, sel, value)
    }

}
