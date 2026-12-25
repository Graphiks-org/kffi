package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import org.graphiks.kffi.win32.generated.DefWindowProcW
import org.graphiks.kffi.win32.generated.GetLastError
import org.graphiks.kffi.win32.generated.GetRegisteredRawInputDevices
import org.graphiks.kffi.win32.generated.init
import org.graphiks.kffi.win32.generated.tagRAWINPUTDEVICE
import org.junit.jupiter.api.Assumptions.assumeTrue

class Win32RawInputRouterIntegrationTest {
    @BeforeTest
    fun nativeGate() {
        assumeTrue(System.getProperty("os.name").startsWith("Windows"))
        assumeTrue(System.getenv("KFFI_WIN32_INTEGRATION") == "1")
    }

    @Test
    fun ownedRegistrationRetargetsAcrossHiddenWindows() {
        init()
        val initialRegistrations = readNativeRegistrations()
        assertTrue(initialRegistrations.isEmpty(), "the test process must start without a registration")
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
            assertEquals(listOf(nativeRegistration(first.hwnd)), readNativeRegistrations())

            initial.retarget(second.hwnd)
            assertEquals(listOf(nativeRegistration(second.hwnd)), readNativeRegistrations())
            initial.close()
            router = null

            val reacquired = Win32RawInputRouter.acquire(first.hwnd)
            router = reacquired
            assertEquals(listOf(nativeRegistration(first.hwnd)), readNativeRegistrations())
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
    }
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
