@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc.appkit

import java.lang.foreign.Arena
import org.graphiks.kffi.objc.ProcessSerialNumber
import org.graphiks.kffi.objc.TransformProcessType

/** Raw Process Manager status; zero (`noErr`) means the transformation was accepted. */
data class ProcessTransformResult(val status: Int) {
    val isSuccess: Boolean get() = status == 0
}

/** Process activation primitives for unbundled AppKit/JVM consumers. */
object AppKitProcessActivation {
    /**
     * Transforms the current process to a foreground application.
     *
     * Required launch order (activating after `sharedApplication()` fails):
     * 1. Call [transformCurrentProcessToForeground].
     * 2. Call `NSRunningApplication.currentApplication().activateWithOptions(...)`.
     * 3. Only then call `NSApplication.sharedApplication()` / `finishLaunching()`.
     *
     * Both activation steps must precede `NSApplication.sharedApplication()`.
     */
    fun transformCurrentProcessToForeground(): ProcessTransformResult =
        transformCurrentProcessToForeground(HIServicesProcessActivationNative)

    internal fun transformCurrentProcessToForeground(
        native: AppKitProcessActivationNative,
    ): ProcessTransformResult = ProcessTransformResult(
        native.transformProcessType(
            processHigh = CURRENT_PROCESS_HIGH,
            processLow = CURRENT_PROCESS_LOW,
            transformState = TRANSFORM_TO_FOREGROUND,
        ),
    )
}

internal interface AppKitProcessActivationNative {
    fun transformProcessType(processHigh: Int, processLow: Int, transformState: Int): Int
}

private object HIServicesProcessActivationNative : AppKitProcessActivationNative {
    override fun transformProcessType(processHigh: Int, processLow: Int, transformState: Int): Int =
        Arena.ofConfined().use { arena ->
            val psn = ProcessSerialNumber.allocate(arena)
            val layout = ProcessSerialNumber()
            layout.highLongOfPSN(psn, processHigh)
            layout.lowLongOfPSN(psn, processLow)
            TransformProcessType(psn, transformState)
        }
}

// Stable C ABI values from HIServices/Processes.h. Generated anonymous enum names embed the
// Xcode/SDK path and must not be referenced by handwritten code.
private const val CURRENT_PROCESS_HIGH = 0
private const val CURRENT_PROCESS_LOW = 2
private const val TRANSFORM_TO_FOREGROUND = 1
