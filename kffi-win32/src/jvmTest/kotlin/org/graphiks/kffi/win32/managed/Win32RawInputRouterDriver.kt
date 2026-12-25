package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.system.exitProcess
import org.graphiks.kffi.win32.generated.DefWindowProcW
import org.graphiks.kffi.win32.generated.GetLastError
import org.graphiks.kffi.win32.generated.GetRegisteredRawInputDevices
import org.graphiks.kffi.win32.generated.init
import org.graphiks.kffi.win32.generated.tagRAWINPUTDEVICE

/** Certifies owned raw-input retargeting without showing a window or injecting global input. */
public fun main(args: Array<String>): Unit {
    require(args.size == 1 && args.single() == "retarget") {
        "expected the Win32 raw-input retarget scenario"
    }
    check(System.getProperty("os.name").startsWith("Windows")) {
        "Win32 raw-input scenarios require Windows"
    }
    check(System.getenv("KFFI_WIN32_INTEGRATION") == "1") {
        "Win32 raw-input scenarios require KFFI_WIN32_INTEGRATION=1"
    }
    val failure = try {
        verifyRetarget()
        null
    } catch (error: Throwable) {
        error
    }
    val ok = failure == null
    println("${if (ok) "PASS" else "FAIL"}  retarget completed${failure?.let { "  [$it]" } ?: ""}")
    failure?.printStackTrace()
    println(if (ok) "RESULT ok" else "RESULT 1 failure(s)")
    exitProcess(if (ok) 0 else 1)
}

private fun verifyRetarget() {
    init()
    val initialRegistrations = readNativeRegistrations()
    check(initialRegistrations.isEmpty()) {
        "the raw-input child process must start without a registration: $initialRegistrations"
    }
    val first = Win32ManagedWindow.open("kffi-raw-input-routing-first") { hwnd, message, wParam, lParam ->
        DefWindowProcW(MemorySegment.ofAddress(hwnd), message, wParam, lParam)
    }
    val second = Win32ManagedWindow.open("kffi-raw-input-routing-second") { hwnd, message, wParam, lParam ->
        DefWindowProcW(MemorySegment.ofAddress(hwnd), message, wParam, lParam)
    }
    var router: Win32RawInputRouter? = null
    try {
        val initial = Win32RawInputRouter.acquire(first.hwnd)
        router = initial
        check(readNativeRegistrations() == listOf(nativeRegistration(first.hwnd))) {
            "initial native readback differs: ${readNativeRegistrations()}"
        }

        initial.retarget(second.hwnd)
        check(readNativeRegistrations() == listOf(nativeRegistration(second.hwnd))) {
            "retarget native readback differs: ${readNativeRegistrations()}"
        }
        initial.close()
        router = null

        val reacquired = Win32RawInputRouter.acquire(first.hwnd)
        router = reacquired
        check(readNativeRegistrations() == listOf(nativeRegistration(first.hwnd))) {
            "reacquire native readback differs: ${readNativeRegistrations()}"
        }
        reacquired.close()
        router = null
    } finally {
        try {
            router?.close()
        } finally {
            try {
                second.close()
            } finally {
                first.close()
            }
        }
    }
    println("PASS  owned raw-input acquire/retarget/reacquire, hidden HWND ${first.hwnd}/${second.hwnd}")
}

private data class NativeRegistration(
    val usagePage: Int,
    val usage: Int,
    val flags: Int,
    val hwnd: Long,
)

private fun nativeRegistration(hwnd: Long): NativeRegistration = NativeRegistration(
    usagePage = Win32RawInputFlags.USAGE_PAGE_GENERIC,
    usage = Win32RawInputFlags.USAGE_MOUSE,
    flags = 0,
    hwnd = hwnd,
)

/** Independent generated-API readback; it does not call the router's registration decoder. */
private fun readNativeRegistrations(): List<NativeRegistration> = Arena.ofConfined().use { arena ->
    val capacity = 8
    val buffer = tagRAWINPUTDEVICE.allocateArray(capacity.toLong(), arena)
    val countPointer = arena.allocate(ValueLayout.JAVA_INT)
    countPointer.set(ValueLayout.JAVA_INT, 0, capacity)
    val count = GetRegisteredRawInputDevices(buffer, countPointer, tagRAWINPUTDEVICE.byteSize.toInt())
    check(count >= 0) { "GetRegisteredRawInputDevices failed: ${GetLastError()}" }
    check(count <= capacity) { "unexpected native registration count: $count" }
    val device = tagRAWINPUTDEVICE()
    List(count) { index ->
        val slice = tagRAWINPUTDEVICE.asSlice(buffer, index.toLong())
        NativeRegistration(
            usagePage = device.usUsagePage(slice).toInt() and 0xFFFF,
            usage = device.usUsage(slice).toInt() and 0xFFFF,
            flags = device.dwFlags(slice),
            hwnd = device.hwndTarget(slice).address(),
        )
    }
}
