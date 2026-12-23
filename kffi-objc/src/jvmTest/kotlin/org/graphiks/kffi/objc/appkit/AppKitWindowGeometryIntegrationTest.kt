package org.graphiks.kffi.objc.appkit

import java.io.File
import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue
import org.graphiks.kffi.objc.CGDisplayBoundsTyped
import org.graphiks.kffi.objc.CGMainDisplayID
import org.graphiks.kffi.objc.NSApplication
import org.graphiks.kffi.objc.NSApplicationActivationPolicy
import org.graphiks.kffi.objc.NSBackingStoreType
import org.graphiks.kffi.objc.NSDate_dateWithTimeIntervalSinceNow
import org.graphiks.kffi.objc.NSDefaultRunLoopMode
import org.graphiks.kffi.objc.NSPoint
import org.graphiks.kffi.objc.NSRect
import org.graphiks.kffi.objc.NSRunLoop
import org.graphiks.kffi.objc.NSSize
import org.graphiks.kffi.objc.NSScreen
import org.graphiks.kffi.objc.NSThread
import org.graphiks.kffi.objc.NSWindow
import org.graphiks.kffi.objc.NSWindowStyleMask
import org.graphiks.kffi.objc.ObjCRuntime
import org.graphiks.kffi.objc.managed.allocate
import org.graphiks.kffi.objc.managed.release
import org.graphiks.kffi.objc.runMode_beforeDate
import org.junit.jupiter.api.Assumptions.assumeTrue

class AppKitWindowGeometryIntegrationTest {
    @Test
    fun movesARealWindowToGlobalPointsRegardlessOfScaleMetadata() {
        assumeTrue(
            System.getProperty("os.name")?.startsWith("Mac OS") == true,
            "AppKit window geometry integration requires macOS",
        )
        val macOsMajor = System.getProperty("os.version")?.substringBefore('.')?.toIntOrNull() ?: 0
        assumeTrue(macOsMajor >= 26, "AppKit window geometry integration requires macOS 26 or later")
        assumeTrue(
            System.getenv("KFFI_OBJC_INTEGRATION") == "1",
            "Set KFFI_OBJC_INTEGRATION=1 to run the AppKit window geometry integration test",
        )

        val process = ProcessBuilder(
            File(System.getProperty("java.home"), "bin/java").path,
            "-XstartOnFirstThread",
            "--enable-native-access=ALL-UNNAMED",
            "-cp",
            System.getProperty("java.class.path"),
            AppKitWindowGeometryIntegrationProbe::class.java.name,
        ).redirectErrorStream(true).start()
        val output = StringBuilder()
        val outputLock = Any()
        val outputReader = thread(
            start = true,
            isDaemon = true,
            name = "objc-window-geometry-probe-output",
        ) {
            process.inputStream.bufferedReader().use { reader ->
                val buffer = CharArray(4_096)
                while (true) {
                    val count = reader.read(buffer)
                    if (count < 0) break
                    synchronized(outputLock) {
                        output.append(buffer, 0, count)
                    }
                }
            }
        }
        fun capturedOutput(): String = synchronized(outputLock) { output.toString() }

        val completed = process.waitFor(30, TimeUnit.SECONDS)
        if (!completed) {
            process.destroyForcibly()
            assertTrue(
                process.waitFor(5, TimeUnit.SECONDS),
                "AppKit geometry probe did not terminate after destroyForcibly; output:\n${capturedOutput()}",
            )
            outputReader.join(5_000)
            error("AppKit geometry probe timed out after 30 seconds; output:\n${capturedOutput()}")
        }
        outputReader.join(5_000)
        assertTrue(
            !outputReader.isAlive,
            "AppKit geometry probe output reader did not finish; output:\n${capturedOutput()}",
        )
        assertEquals(0, process.exitValue(), capturedOutput())
    }
}

object AppKitWindowGeometryIntegrationProbe {
    @JvmStatic
    fun main(args: Array<String>) {
        ObjCRuntime.autoreleasePool {
            check(NSThread.isMainThread()) { "AppKit geometry probe must run on the native main thread" }

            val application = NSApplication(NSApplication.sharedApplication())
            check(
                application.setActivationPolicy(
                    NSApplicationActivationPolicy.NSApplicationActivationPolicyAccessory,
                ),
            ) { "AppKit geometry probe could not select accessory activation policy" }
            application.finishLaunching()

            val displayId = CGMainDisplayID()
            val screen = NSScreen(NSScreen.mainScreen())
            check(screen.CGDirectDisplayID() == displayId) {
                "AppKit geometry probe requires the main screen/display association"
            }
            val actualScale = screen.backingScaleFactor()
            val bounds = Arena.ofConfined().use { arena ->
                val rect = CGDisplayBoundsTyped(arena, displayId)
                CGDisplayBoundsSnapshot(
                    x = rect.origin.x,
                    y = rect.origin.y,
                    width = rect.size.width,
                    height = rect.size.height,
                )
            }
            check(bounds.width >= 640.0 && bounds.height >= 480.0) {
                "AppKit geometry probe requires a display of at least 640x480 points: $bounds"
            }
            println(
                "AppKit geometry probe: display=$displayId bounds=$bounds " +
                    "actualScale=$actualScale forcedScale=2.0",
            )

            val window = newWindow()
            try {
                window.orderFrontRegardless()
                // Map the window before the first mutation and Window Server readback.
                pumpRunLoop(0.1)

                val scaledX = (bounds.x + 160.0).toInt()
                val scaledY = (bounds.y + 140.0).toInt()
                val scaledResult = AppKitWindowGeometryServices.setOuterPosition(
                    window = window.ptr.address(),
                    x = scaledX,
                    y = scaledY,
                    native = FixedScaleNative(CocoaAppKitWindowGeometryNative, 2.0),
                )
                assertMovedAt(window, scaledResult, scaledX, scaledY, "forced-scale native path")

                val publicX = (bounds.x + 320.0).toInt()
                val publicY = (bounds.y + 240.0).toInt()
                val publicResult = AppKitWindowGeometryServices.setOuterPosition(
                    window = window,
                    x = publicX,
                    y = publicY,
                )
                assertMovedAt(window, publicResult, publicX, publicY, "public native path")

                println(
                    "AppKit geometry integration passed: scaled=($scaledX,$scaledY) " +
                        "public=($publicX,$publicY)",
                )
            } finally {
                try {
                    window.close()
                } finally {
                    ObjCRuntime.release(window.ptr)
                }
            }
        }
    }

    private fun newWindow(): NSWindow {
        val allocated = ObjCRuntime.allocate("NSWindow")
        val initialized = NSWindow(allocated).initWithContentRect_styleMask_backing_defer(
            contentRect = NSRect(
                origin = NSPoint(0.0, 0.0),
                size = NSSize(WINDOW_WIDTH, WINDOW_HEIGHT),
            ),
            style = NSWindowStyleMask.NSWindowStyleMaskBorderless,
            backingStoreType = NSBackingStoreType.NSBackingStoreBuffered,
            flag = false,
        )
        if (initialized == MemorySegment.NULL) {
            ObjCRuntime.release(allocated)
            error("NSWindow initialization returned nil")
        }
        val window = NSWindow(initialized)
        window.setReleasedWhenClosed(false)
        window.setHasShadow(false)
        return window
    }

    private fun pumpRunLoop(seconds: Double) {
        NSRunLoop(NSRunLoop.currentRunLoop()).runMode_beforeDate(
            NSDefaultRunLoopMode,
            NSDate_dateWithTimeIntervalSinceNow(seconds),
        )
    }

    private fun assertMovedAt(
        window: NSWindow,
        result: AppKitWindowGeometrySetResult,
        expectedX: Int,
        expectedY: Int,
        label: String,
    ) {
        assertIs<AppKitWindowGeometrySetResult.Moved>(result)

        // The immediate Moved.bounds can be stale. Certify the real position with a fresh readback.
        pumpRunLoop(0.1)
        val readback = assertIs<AppKitWindowGeometryReadResult.Read>(
            AppKitWindowGeometryServices.readOuterBounds(window),
        )
        assertEquals(
            expected = expectedX.toDouble(),
            actual = readback.bounds.x,
            absoluteTolerance = 1.0,
            message = "$label returned the wrong global x: $readback",
        )
        assertEquals(
            expected = expectedY.toDouble(),
            actual = readback.bounds.y,
            absoluteTolerance = 1.0,
            message = "$label returned the wrong global y: $readback",
        )
    }
}

private class FixedScaleNative(
    private val delegate: AppKitWindowGeometryNative,
    private val scale: Double,
) : AppKitWindowGeometryNative by delegate {
    override fun screen(displayId: Int): AppKitWindowGeometryScreen? =
        delegate.screen(displayId)?.copy(backingScaleFactor = scale)
}

private const val WINDOW_WIDTH = 120.0
private const val WINDOW_HEIGHT = 80.0
