package org.graphiks.kffi.win32.managed

import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicReference
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertNull
import kotlin.test.assertTrue
import org.graphiks.kffi.win32.generated.tagRAWINPUTDEVICE

class Win32RawInputRouterTest {
    @Test
    fun acquireRetargetAndReacquireCertifyTheOwnedRegistration() {
        val port = FakePort()
        val broker = Win32RawInputBroker(port)
        val first = Win32RawInputRouter.acquireForTesting(11L, broker)

        assertEquals(listOf(registration(11L)), port.registrations)
        assertEquals(1, port.registerCalls.get())
        first.retarget(11L)
        assertEquals(1, port.registerCalls.get(), "an unchanged target needs no native write")

        first.retarget(22L)
        assertEquals(listOf(registration(22L)), port.registrations)
        assertEquals(2, port.registerCalls.get())
        first.close()
        first.close()
        assertEquals(2, port.registerCalls.get(), "close never removes or rewrites the registration")

        val second = Win32RawInputRouter.acquireForTesting(33L, broker)
        assertEquals(listOf(registration(33L)), port.registrations)
        assertEquals(3, port.registerCalls.get())
        assertTrue(first.closed)
        second.close()
    }

    @Test
    fun zeroRegistrationResultIgnoresTheUnchangedInputCounter() {
        val port = FakePort()
        val broker = Win32RawInputBroker(port)

        val router = Win32RawInputRouter.acquireForTesting(11L, broker)

        assertEquals(listOf(registration(11L)), port.registrations)
        assertEquals(1, port.registerCalls.get())
        router.close()
    }

    @Test
    fun secondActiveHandleIsRefusedWithoutTouchingTheOwner() {
        val port = FakePort()
        val broker = Win32RawInputBroker(port)
        val first = Win32RawInputRouter.acquireForTesting(11L, broker)

        val failure = assertFailsWith<Win32RawInputException> {
            Win32RawInputRouter.acquireForTesting(22L, broker)
        }

        assertEquals(Win32RawInputException.ALREADY_REGISTERED, failure.code)
        assertEquals(1, port.registerCalls.get())
        assertEquals(listOf(registration(11L)), port.registrations)
        assertTrue(!first.closed)
        first.retarget(22L)
        assertEquals(listOf(registration(22L)), port.registrations)
        first.close()
    }

    @Test
    fun foreignPreexistingRegistrationIsNeverOverwritten() {
        val port = FakePort().apply {
            registrations = mutableListOf(registration(77L))
        }
        val broker = Win32RawInputBroker(port)

        val failure = assertFailsWith<Win32RawInputException> {
            Win32RawInputRouter.acquireForTesting(11L, broker)
        }

        assertEquals(Win32RawInputException.ALREADY_REGISTERED, failure.code)
        assertEquals(0, port.registerCalls.get())
        assertEquals(listOf(registration(77L)), port.registrations)
    }

    @Test
    fun foreignReplacementRevokesOwnershipBeforeAnotherWrite() {
        val port = FakePort()
        val broker = Win32RawInputBroker(port)
        val router = Win32RawInputRouter.acquireForTesting(11L, broker)
        port.registrations = mutableListOf(registration(99L))

        val failure = assertFailsWith<Win32RawInputException> {
            router.retarget(22L)
        }

        assertEquals(Win32RawInput.OWNERSHIP_UNPROVEN, failure.code)
        assertEquals(1, port.registerCalls.get())
        assertEquals(listOf(registration(99L)), port.registrations)
        assertTrue(router.closed)
        val reacquire = assertFailsWith<Win32RawInputException> {
            Win32RawInputRouter.acquireForTesting(33L, broker)
        }
        assertEquals(Win32RawInputException.ALREADY_REGISTERED, reacquire.code)
        assertEquals(1, port.registerCalls.get())
    }

    @Test
    fun readbackMismatchDoesNotCauseACompensatingWrite() {
        val port = FakePort().apply {
            onRegister = {
                if (registerCalls.get() == 2) {
                    registrations = mutableListOf(registration(99L))
                }
            }
        }
        val broker = Win32RawInputBroker(port)
        val router = Win32RawInputRouter.acquireForTesting(11L, broker)

        val failure = assertFailsWith<Win32RawInputException> {
            router.retarget(22L)
        }

        assertEquals(Win32RawInput.OWNERSHIP_UNPROVEN, failure.code)
        assertEquals(2, port.registerCalls.get())
        assertEquals(listOf(registration(99L)), port.registrations)
        assertTrue(router.closed)
    }

    @Test
    fun readDeliversRelativeMotionOnlyForTheCurrentTargetAndGeneration() {
        val port = FakePort()
        val readCalls = AtomicInteger()
        port.readBehavior = { buffer, sizePointer ->
            readCalls.incrementAndGet()
            val payload = syntheticRawInput(dwType = 0, hDevice = 0x1234L, usFlags = 0, lastX = -7, lastY = 13)
            sizePointer.set(ValueLayout.JAVA_INT, 0, payload.size)
            MemorySegment.copy(MemorySegment.ofArray(payload), 0, buffer, 0, payload.size.toLong())
            payload.size
        }
        val broker = Win32RawInputBroker(port)
        val router = Win32RawInputRouter.acquireForTesting(11L, broker)

        val motion = router.read(11L, 1L)
        assertEquals(-7, motion?.deltaX)
        assertEquals(13, motion?.deltaY)
        assertEquals(0x1234L, motion?.device)
        assertNull(router.read(22L, 1L))
        assertEquals(1, readCalls.get())

        router.retarget(22L)
        assertNull(router.read(11L, 1L), "the previous HWND is stale after retarget")
        assertEquals(-7, router.read(22L, 1L)?.deltaX)
        assertEquals(2, readCalls.get())
        router.close()
        assertNull(router.read(22L, 1L))
        assertEquals(2, readCalls.get())
    }

    @Test
    fun nativeReadFailureSurfacesItsTypedCode() {
        val port = FakePort().apply {
            lastErrorCode = 5
            readBehavior = { _, _ -> -1 }
        }
        val broker = Win32RawInputBroker(port)
        val router = Win32RawInputRouter.acquireForTesting(11L, broker)

        val failure = assertFailsWith<Win32RawInputException> {
            router.read(11L, 1L)
        }

        assertEquals(5, failure.code)
        router.close()
    }

    @Test
    fun closedRegistrationCanBeAcquiredOnAnotherThread() {
        val port = FakePort()
        val broker = Win32RawInputBroker(port)
        val first = Win32RawInputRouter.acquireForTesting(11L, broker)
        first.close()
        val failure = AtomicReference<Throwable?>()
        val second = AtomicReference<Win32RawInputRouter?>()

        val worker = Thread {
            try {
                val router = Win32RawInputRouter.acquireForTesting(22L, broker)
                second.set(router)
                assertEquals(listOf(registration(22L)), port.registrations)
                router.close()
            } catch (error: Throwable) {
                failure.set(error)
            }
        }
        worker.start()
        worker.join(5_000L)

        assertTrue(!worker.isAlive)
        assertNull(failure.get())
        assertEquals(2, port.registerCalls.get())
        assertEquals(listOf(registration(22L)), port.registrations)
        assertTrue(second.get()?.closed == true)
        assertNull(first.read(11L, 1L))
    }

    @Test
    fun wrongThreadIsRejectedBeforeNativeAccess() {
        val port = FakePort()
        val broker = Win32RawInputBroker(port)
        val router = Win32RawInputRouter.acquireForTesting(11L, broker)
        val failure = AtomicReference<Throwable?>()

        val worker = Thread {
            failure.set(runCatching { router.read(11L, 1L) }.exceptionOrNull())
        }
        worker.start()
        worker.join(5_000L)

        assertTrue(!worker.isAlive)
        assertEquals(
            Win32RawInput.WRONG_THREAD,
            assertIs<Win32RawInputException>(failure.get()).code,
        )
        assertEquals(0, port.readCalls.get())
        router.close()
    }

    private class FakePort : Win32RawInputNativePort {
        var registrations = mutableListOf<Win32RawInputRegistration>()
        var registrationAnswer = 1
        var registeredAnswer: Int? = null
        var lastErrorCode = 0
        var onRegister: () -> Unit = {}
        var readBehavior: ((MemorySegment, MemorySegment) -> Int)? = null
        val registerCalls = AtomicInteger()
        val readCalls = AtomicInteger()

        override fun registerDevices(devices: MemorySegment, count: Int, structSize: Int): Int {
            registerCalls.incrementAndGet()
            if (registrationAnswer == 0) return 0
            val next = Win32RawInputRegistration(
                usagePage = devices.get(ValueLayout.JAVA_SHORT, 0).toInt() and 0xFFFF,
                usage = devices.get(ValueLayout.JAVA_SHORT, 2).toInt() and 0xFFFF,
                flags = devices.get(ValueLayout.JAVA_INT, 4),
                hwnd = devices.get(ValueLayout.ADDRESS, 8).address(),
            )
            registrations = mutableListOf(next)
            onRegister()
            return registrationAnswer
        }

        override fun registeredDevices(
            output: MemorySegment,
            countPointer: MemorySegment,
            structSize: Int,
        ): Int {
            registeredAnswer?.let { return it }
            val count = registrations.size
            // The observed native host leaves the input capacity untouched when zero entries are written.
            if (count > 0) countPointer.set(ValueLayout.JAVA_INT, 0, count)
            registrations.forEachIndexed { index, registration ->
                val base = tagRAWINPUTDEVICE.byteSize * index
                output.set(ValueLayout.JAVA_SHORT, base, registration.usagePage.toShort())
                output.set(ValueLayout.JAVA_SHORT, base + 2, registration.usage.toShort())
                output.set(ValueLayout.JAVA_INT, base + 4, registration.flags)
                output.set(ValueLayout.ADDRESS, base + 8, MemorySegment.ofAddress(registration.hwnd))
            }
            return count
        }

        override fun readData(
            lParam: Long,
            command: Int,
            buffer: MemorySegment,
            sizePointer: MemorySegment,
            headerSize: Int,
        ): Int {
            readCalls.incrementAndGet()
            return readBehavior?.invoke(buffer, sizePointer) ?: -1
        }

        override fun lastError(): Int = lastErrorCode
    }

    private companion object {
        fun registration(hwnd: Long): Win32RawInputRegistration = Win32RawInputRegistration(
            usagePage = Win32RawInputFlags.USAGE_PAGE_GENERIC,
            usage = Win32RawInputFlags.USAGE_MOUSE,
            flags = 0,
            hwnd = hwnd,
        )

        fun syntheticRawInput(
            dwType: Int,
            hDevice: Long,
            usFlags: Int,
            lastX: Int,
            lastY: Int,
        ): ByteArray {
            val bytes = ByteArray(48)
            fun int(offset: Int, value: Int) {
                bytes[offset] = (value and 0xFF).toByte()
                bytes[offset + 1] = ((value shr 8) and 0xFF).toByte()
                bytes[offset + 2] = ((value shr 16) and 0xFF).toByte()
                bytes[offset + 3] = ((value shr 24) and 0xFF).toByte()
            }
            int(0, dwType)
            int(4, 48)
            for (index in 0 until 8) {
                bytes[8 + index] = ((hDevice ushr (index * 8)) and 0xFF).toByte()
            }
            int(24, usFlags)
            int(36, lastX)
            int(40, lastY)
            return bytes
        }
    }
}
