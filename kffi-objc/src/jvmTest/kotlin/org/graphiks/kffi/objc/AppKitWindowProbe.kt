@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.foreign.Arena
import java.lang.foreign.FunctionDescriptor
import java.lang.foreign.Linker
import java.lang.foreign.MemorySegment
import java.lang.foreign.SymbolLookup
import java.lang.foreign.ValueLayout
import kotlin.system.exitProcess
import org.graphiks.kffi.objc.appkit.AppKitWindowGeometryReadResult
import org.graphiks.kffi.objc.appkit.AppKitWindowGeometryServices
import org.graphiks.kffi.objc.appkit.WindowOuterBoundsSnapshot

/**
 * Liveness probe for the AppKit windowing path.
 *
 * Answers one question the type-level bindings cannot: can a real, on-screen `NSWindow` be
 * created, ordered front, and given a `CAMetalLayer` from FFM, on the process main thread.
 * Every claim is checked against an external oracle (the Window Server via
 * [AppKitWindowGeometryServices]) rather than by reading back an AppKit boolean.
 */
private var failures = 0

private fun report(label: String, ok: Boolean, detail: String = "") {
    if (!ok) failures++
    val status = if (ok) "PASS" else "FAIL"
    val suffix = if (detail.isEmpty()) "" else "  [$detail]"
    println("$status  $label$suffix")
}

fun main() {
    println("thread=${Thread.currentThread().name} pthread_main_np=${pthreadMainNp()}")
    check(System.getProperty("os.name").startsWith("Mac OS")) { "AppKit probe requires macOS" }

    try {
        ObjCRuntime.autoreleasePool { probe() }
    } catch (error: Throwable) {
        println("FAIL  probe threw ${error::class.simpleName}: ${error.message}")
        error.printStackTrace()
        exitProcess(1)
    }

    println(if (failures == 0) "RESULT ok" else "RESULT $failures failure(s)")
    exitProcess(if (failures == 0) 0 else 1)
}

private fun probe() {
    val application = NSApplication(NSApplication.sharedApplication())
    report("NSApplication.sharedApplication is non-nil", application.ptr != MemorySegment.NULL)
    application.setActivationPolicy(NSApplicationActivationPolicy.NSApplicationActivationPolicyAccessory)
    application.finishLaunching()

    val allocated = ObjCRuntime.msgSend(
        ValueLayout.ADDRESS,
        ObjCRuntime.getClass("NSWindow"),
        ObjCRuntime.sel("alloc"),
    ) as MemorySegment
    report("NSWindow alloc is non-nil", allocated != MemorySegment.NULL)

    val style = NSWindowStyleMask(
        NSWindowStyleMask.NSWindowStyleMaskTitled.rawValue or
            NSWindowStyleMask.NSWindowStyleMaskClosable.rawValue or
            NSWindowStyleMask.NSWindowStyleMaskResizable.rawValue,
    )
    val initialized = NSWindow(allocated).initWithContentRect_styleMask_backing_defer(
        CGRect(CGPoint(120.0, 120.0), CGSize(800.0, 500.0)),
        style,
        NSBackingStoreType.NSBackingStoreBuffered,
        false,
    )
    val window = NSWindow(initialized)
    report("initWithContentRect returned non-nil", window.ptr != MemorySegment.NULL)
    window.setTitle("kadre appkit probe")
    report("backingScaleFactor is positive", window.backingScaleFactor() > 0.0, window.backingScaleFactor().toString())

    application.activateIgnoringOtherApps(true)
    window.makeKeyAndOrderFront(MemorySegment.NULL)
    window.orderFrontRegardless()

    val windowNumber = window.windowNumber()
    report("windowNumber assigned by Window Server", windowNumber > 0, windowNumber.toString())
    report("isVisible", window.isVisible())

    val mapped = awaitWindowServerBounds(window, "Window Server maps the window on screen") {
        it.width in 790.0..810.0 && it.height in 500.0..540.0
    } ?: return

    // CAMetalLayer is not bound by kffi-objc: QuartzCore must be loaded before objc_getClass sees it.
    runCatching {
        SymbolLookup.libraryLookup("/System/Library/Frameworks/QuartzCore.framework/QuartzCore", Arena.global())
    }.onFailure { println("note: QuartzCore load reported ${it.message}") }

    val metalLayerClass = ObjCRuntime.getClass("CAMetalLayer")
    report("objc_getClass(\"CAMetalLayer\") resolves", metalLayerClass != MemorySegment.NULL)
    if (metalLayerClass == MemorySegment.NULL) return

    val layer = ObjCRuntime.msgSend(ValueLayout.ADDRESS, metalLayerClass, ObjCRuntime.sel("layer")) as MemorySegment
    report("[CAMetalLayer layer] returns a layer", layer != MemorySegment.NULL)
    if (layer == MemorySegment.NULL) return

    val layerClass = ObjCRuntime.msgSend(ValueLayout.ADDRESS, layer, ObjCRuntime.sel("class")) as MemorySegment
    report("layer is a CAMetalLayer instance", layerClass == metalLayerClass)

    val contentView = NSView(window.contentView())
    report("contentView is non-nil", contentView.ptr != MemorySegment.NULL)
    contentView.setWantsLayer(true)
    contentView.setLayer(layer)
    val attached = ObjCRuntime.msgSend(ValueLayout.ADDRESS, contentView.ptr, ObjCRuntime.sel("layer")) as MemorySegment
    report("contentView.layer is our layer", attached == layer)

    val scale = window.backingScaleFactor()
    ObjCRuntime.msgSend(null, layer, ObjCRuntime.sel("setContentsScale:"), scale)
    val initialBounds = contentView.bounds()
    setLayerFrame(layer, initialBounds)
    report(
        "layer frame matches view bounds before resize",
        sameSize(layerFrame(layer), initialBounds),
        "layer=${size(layerFrame(layer))} bounds=${size(initialBounds)}",
    )

    window.setContentSize(NSSize(1024.0, 640.0))
    val resizedBounds = contentView.bounds()
    report(
        "view bounds followed setContentSize",
        sameSize(resizedBounds, CGRect.allocate(Arena.ofAuto()).also { it.size(CGSize(1024.0, 640.0)) }),
        "bounds=${size(resizedBounds)}",
    )
    report(
        "layer frame followed the resize without manual update",
        sameSize(layerFrame(layer), resizedBounds),
        "layer=${size(layerFrame(layer))} bounds=${size(resizedBounds)}",
    )

    // Only the Window Server readback proves the resize reached the display. Reading it once and
    // calling any answer a success would pass while the window still reports its old width.
    awaitWindowServerBounds(window, "Window Server sees the resized window") { bounds ->
        bounds.width > mapped.width + 100.0
    }

    window.orderOut(MemorySegment.NULL)
    report("window is hidden after orderOut", !window.isVisible())
    window.close()
}

private fun layerFrame(layer: MemorySegment): CGRect =
    CGRect(ObjCRuntime.msgSendStruct(CGRect.layout, layer, ObjCRuntime.sel("frame")))

private fun setLayerFrame(layer: MemorySegment, frame: CGRect) {
    ObjCRuntime.msgSend(null, layer, ObjCRuntime.sel("setFrame:"), ObjCRuntime.ObjCStructArg(frame.segment, CGRect.layout))
}

private fun sameSize(a: CGRect, b: CGRect): Boolean =
    a.size.width == b.size.width && a.size.height == b.size.height

private fun size(rect: CGRect): String = "${rect.size.width}x${rect.size.height}"

/**
 * Turns the current thread's run loop for [seconds]. Ordering a window front only queues the
 * transaction that maps it; until the run loop spins, no layer is committed and the Window Server
 * keeps reporting the window as off-screen.
 */
private fun pumpRunLoop(seconds: Double) {
    val deadline = ObjCRuntime.msgSend(
        ValueLayout.ADDRESS,
        ObjCRuntime.getClass("NSDate"),
        ObjCRuntime.sel("dateWithTimeIntervalSinceNow:"),
        seconds,
    ) as MemorySegment
    ObjCRuntime.msgSend(null, NSRunLoop.currentRunLoop(), ObjCRuntime.sel("runUntilDate:"), deadline)
}

/**
 * The Window Server publishes a window's entry in `CGWindowListCopyWindowInfo` some time after
 * `orderFront`, so a single immediate read races the registration. Poll until the entry appears
 * and, when it never does, dump what the Window Server does report instead of guessing.
 */
private fun awaitWindowServerBounds(
    window: NSWindow,
    label: String,
    accept: (WindowOuterBoundsSnapshot) -> Boolean,
): WindowOuterBoundsSnapshot? {
    var last: AppKitWindowGeometryReadResult = AppKitWindowGeometryReadResult.Unavailable
    repeat(20) { attempt ->
        pumpRunLoop(0.05)
        last = AppKitWindowGeometryServices.readOuterBounds(window)
        if (last is AppKitWindowGeometryReadResult.Read && accept(last.bounds)) {
            report(label, true, "attempt ${attempt + 1}: ${last.bounds}")
            return last.bounds
        }
    }
    report(label, false, "$last after 20 attempts")
    dumpWindowServerState(window.windowNumber())
    return null
}

private fun windowNumbers(option: CGWindowListOption): Set<Int> {
    val info = CGWindowListCopyWindowInfo(option, 0)
    if (info == MemorySegment.NULL) return emptySet()
    return try {
        (0 until CFArrayGetCount(info))
            .mapNotNull { index ->
                val number = CFDictionaryGetValue(CFArrayGetValueAtIndex(info, index), kCGWindowNumber)
                if (number == MemorySegment.NULL) null else NSNumber(number).intValue()
            }
            .toSet()
    } finally {
        CFRelease(info)
    }
}

private fun dumpWindowServerState(windowNumber: Long) {    val all = windowNumbers(CGWindowListOption.kCGWindowListOptionAll)
    val onScreen = windowNumbers(CGWindowListOption.kCGWindowListOptionOnScreenOnly)
    val wanted = windowNumber.toInt()
    println(
        "note: CGWindowList all=${all.size} onScreen=${onScreen.size} " +
            "contains#$windowNumber=${all.contains(wanted)}/${onScreen.contains(wanted)}",
    )
}

/**
 * AppKit decides "main thread" with `pthread_main_np()`, not with the JVM's thread name.
 * The JDK launcher runs `main()` on a thread it starts itself, so this returns 0 unless the
 * JVM is launched with `-XstartOnFirstThread`.
 */
private fun pthreadMainNp(): Int {
    val linker = Linker.nativeLinker()
    val symbol = linker.defaultLookup().find("pthread_main_np").orElseThrow {
        UnsatisfiedLinkError("pthread_main_np not found")
    }
    return linker.downcallHandle(symbol, FunctionDescriptor.of(ValueLayout.JAVA_INT)).invoke() as Int
}
