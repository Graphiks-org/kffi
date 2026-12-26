package org.graphiks.kffi.win32.managed

import java.util.concurrent.atomic.AtomicReference
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertSame
import kotlin.test.assertTrue

class Win32ExclusiveWindowPresentationTest {
    @Test
    fun openCapturesSnapshotWithoutMutationAndRejectsDuplicate() {
        val harness = WindowPresentationHarness()

        val lease = harness.open()

        assertEquals(presentationInitial().properties, lease.initial.properties)
        assertEquals(presentationInitial().placement, lease.initial.placement)
        assertEquals(presentationInitial().topmost, lease.initial.topmost)
        assertEquals(listOf("owner", "read"), harness.port.operations)
        assertIs<Win32WindowPresentationOpenResult.DuplicateWindowLease>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )
        assertEquals(listOf("owner", "read", "owner"), harness.port.operations)
    }

    @Test
    fun openRejectsUnsupportedPlatformBeforeNativeWork() {
        val harness = WindowPresentationHarness(
            port = FakeWindowPresentationPort(isSupported = false),
        )

        assertIs<Win32WindowPresentationOpenResult.UnavailablePlatform>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )
        assertTrue(harness.port.operations.isEmpty())
    }

    @Test
    fun openRejectsGoneWindowBeforeSnapshot() {
        val harness = WindowPresentationHarness()
        harness.port.live = false

        assertIs<Win32WindowPresentationOpenResult.WindowGone>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )
        assertTrue(harness.port.operations.isEmpty())
    }

    @Test
    fun openRejectsWrongNativeThreadBeforeSnapshot() {
        val harness = WindowPresentationHarness()
        harness.port.ownerThread = false

        assertIs<Win32WindowPresentationOpenResult.WrongThread>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )
        assertEquals(listOf("owner"), harness.port.operations)
    }

    @Test
    fun snapshotFailureIsTypedAndDoesNotRetainDuplicateGuard() {
        val harness = WindowPresentationHarness()
        harness.port.failureOperation = "read"
        harness.port.failure = Win32WindowPresentationNativeException(87, "denied")

        val failed = assertIs<Win32WindowPresentationOpenResult.Failed>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )

        assertEquals(Win32WindowPresentationOperation.Snapshot, failed.failure.operation)
        assertEquals(87, failed.failure.code)
        harness.port.failureOperation = null
        assertIs<Win32WindowPresentationOpenResult.Opened>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )
    }

    @Test
    fun presentAppliesCompleteTargetInOrderAndCertifiesReadback() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        val target = presentationTarget()
        harness.port.clearOperations()

        val presented = assertIs<Win32WindowPresentationResult.Presented>(lease.present(target))

        assertEquals(
            listOf("style", "bounds", "extendedStyle", "topmost", "visible", "read"),
            harness.port.operations,
        )
        assertEquals(target.bounds, presented.readback.properties.outer)
        assertEquals(target.style, presented.readback.properties.style)
        assertEquals(target.extendedStyle, presented.readback.properties.extendedStyle)
        assertEquals(target.visible, presented.readback.properties.visible)
        assertEquals(target.topmost, presented.readback.topmost)
        assertEquals(presentationInitial().properties, lease.initial.properties)
    }

    @Test
    fun presentReadbackRestoreRejectWrongThreadWithoutNativeWork() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        harness.port.clearOperations()

        assertIs<Win32WindowPresentationResult.WrongThread>(
            offThread { lease.present(presentationTarget()) },
        )
        assertIs<Win32WindowPresentationReadbackResult.WrongThread>(
            offThread { lease.readback() },
        )
        assertIs<Win32WindowPresentationRestoreResult.WrongThread>(
            offThread { lease.restore() },
        )
        assertTrue(harness.port.operations.isEmpty())
    }

    @Test
    fun presentFailureIsTypedAndPartialWriteCanBeRestored() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        val target = presentationTarget()
        harness.port.failureOperation = "bounds"
        harness.port.failure = Win32WindowPresentationNativeException(87, "bounds")

        val failed = assertIs<Win32WindowPresentationResult.Failed>(lease.present(target))

        assertEquals(Win32WindowPresentationOperation.PresentBounds, failed.failure.operation)
        assertEquals(87, failed.failure.code)
        assertEquals(target.style, harness.port.current.properties.style)
        assertEquals(presentationInitial().properties.outer, harness.port.current.properties.outer)
        harness.port.failureOperation = null
        val restored = assertIs<Win32WindowPresentationRestoreResult.Restored>(lease.restore())
        assertRestored(restored.readback, lease.initial)
    }

    @Test
    fun presentReadbackMismatchCanBeRolledBack() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        harness.port.onRead = {
            harness.port.current = harness.port.current.copy(
                properties = harness.port.current.properties.copy(style = 0x12345678),
            )
            harness.port.onRead = null
        }

        val mismatch = assertIs<Win32WindowPresentationResult.TargetReadbackMismatch>(
            lease.present(presentationTarget()),
        )

        assertEquals(presentationTarget(), mismatch.expected)
        assertEquals(0x12345678, mismatch.actual.properties.style)
        val restored = assertIs<Win32WindowPresentationRestoreResult.Restored>(lease.restore())
        assertRestored(restored.readback, lease.initial)
    }

    @Test
    fun certifiedExternalDivergenceIsNotOverwritten() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        lease.present(presentationTarget())
        val divergent = harness.port.current.copy(
            properties = harness.port.current.properties.copy(
                outer = presentationRect(7, 8, 100, 100),
                style = 0x12345678,
                visible = false,
            ),
        )
        harness.port.current = divergent
        harness.port.clearOperations()

        val partial = assertIs<Win32WindowPresentationRestoreResult.PartiallyRestored>(
            lease.restore(),
        )

        assertEquals(divergent, harness.port.current)
        assertEquals(listOf("read"), harness.port.operations)
        assertEquals(Win32WindowPresentationOperation.Readback, partial.failures.single().operation)
        assertTrue(partial.failures.single().message.contains("no compensating write"))
    }

    @Test
    fun restoreWhenAlreadyInitialOnlyReads() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        harness.port.clearOperations()

        val restored = assertIs<Win32WindowPresentationRestoreResult.Restored>(lease.restore())

        assertRestored(restored.readback, lease.initial)
        assertEquals(listOf("read"), harness.port.operations)
    }

    @Test
    fun partialRestorationAggregatesFailureAndCanBeRetried() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        lease.present(presentationTarget())
        harness.port.failureOperation = "placement"
        harness.port.failure = Win32WindowPresentationNativeException(87, "placement")
        harness.port.clearOperations()

        val partial = assertIs<Win32WindowPresentationRestoreResult.PartiallyRestored>(
            lease.restore(),
        )

        assertEquals(Win32WindowPresentationOperation.RestorePlacement, partial.failures.single().operation)
        assertEquals(87, partial.failures.single().code)
        assertEquals(
            listOf("read", "style", "placement", "extendedStyle", "topmost", "visible", "read"),
            harness.port.operations,
        )
        harness.port.failureOperation = null
        val restored = assertIs<Win32WindowPresentationRestoreResult.Restored>(lease.restore())
        assertRestored(restored.readback, lease.initial)
    }

    @Test
    fun restoreReadFailureDoesNotMutateCurrentState() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        lease.present(presentationTarget())
        val before = harness.port.current
        harness.port.failureOperation = "read"
        harness.port.clearOperations()

        val partial = assertIs<Win32WindowPresentationRestoreResult.PartiallyRestored>(
            lease.restore(),
        )

        assertEquals(before, harness.port.current)
        assertEquals(listOf("read"), harness.port.operations)
        assertEquals(Win32WindowPresentationOperation.Readback, partial.failures.single().operation)
    }

    @Test
    fun readbackReportsNativeFailure() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        harness.port.failureOperation = "read"
        harness.port.failure = Win32WindowPresentationNativeException(5, "read")

        val failed = assertIs<Win32WindowPresentationReadbackResult.Failed>(lease.readback())

        assertEquals(Win32WindowPresentationOperation.Readback, failed.failure.operation)
        assertEquals(5, failed.failure.code)
    }

    @Test
    fun closeIsTerminalCachedAndReleasesDuplicateGuard() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        lease.present(presentationTarget())

        val closed = assertIs<Win32WindowPresentationCloseResult.Terminated>(lease.close())

        assertIs<Win32WindowPresentationTerminalRestoration.Restored>(closed.restoration)
        assertSame(closed, lease.close())
        assertSame(closed, offThread { lease.close() })
        assertIs<Win32WindowPresentationResult.Closed>(lease.present(presentationTarget()))
        assertIs<Win32WindowPresentationReadbackResult.Closed>(lease.readback())
        assertIs<Win32WindowPresentationRestoreResult.Closed>(lease.restore())
        val reopened = assertIs<Win32WindowPresentationOpenResult.Opened>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )
        reopened.lease.close()
    }

    @Test
    fun wrongThreadCloseRetainsGuardUntilOwnerClose() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()

        assertIs<Win32WindowPresentationCloseResult.WrongThread>(offThread { lease.close() })
        assertIs<Win32WindowPresentationOpenResult.DuplicateWindowLease>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )
        assertIs<Win32WindowPresentationCloseResult.Terminated>(lease.close())
        assertIs<Win32WindowPresentationOpenResult.Opened>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )
    }

    @Test
    fun reentrantCloseReturnsClosingWhileOuterCloseCompletes() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        lease.present(presentationTarget())
        val inner = AtomicReference<Win32WindowPresentationCloseResult?>()
        harness.port.afterStep = { operation ->
            if (operation == "style") {
                inner.set(lease.close())
                harness.port.afterStep = null
            }
        }

        val outer = assertIs<Win32WindowPresentationCloseResult.Terminated>(lease.close())

        assertIs<Win32WindowPresentationCloseResult.Closing>(inner.get())
        assertIs<Win32WindowPresentationTerminalRestoration.Restored>(outer.restoration)
    }

    @Test
    fun closeAfterDivergenceReportsPartialAndReleasesGuard() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        lease.present(presentationTarget())
        harness.port.current = harness.port.current.copy(
            properties = harness.port.current.properties.copy(style = 0x12345678),
        )

        val closed = assertIs<Win32WindowPresentationCloseResult.Terminated>(lease.close())

        val restoration = assertIs<Win32WindowPresentationTerminalRestoration.PartiallyRestored>(
            closed.restoration,
        )
        assertTrue(restoration.failures.isNotEmpty())
        assertIs<Win32WindowPresentationOpenResult.Opened>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )
    }

    @Test
    fun closeAfterWindowGoneReleasesGuard() {
        val harness = WindowPresentationHarness()
        val lease = harness.open()
        lease.present(presentationTarget())
        harness.port.live = false

        val closed = assertIs<Win32WindowPresentationCloseResult.Terminated>(lease.close())

        assertIs<Win32WindowPresentationTerminalRestoration.WindowGone>(closed.restoration)
        assertIs<Win32WindowPresentationOpenResult.WindowGone>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )
        harness.port.live = true
        assertIs<Win32WindowPresentationOpenResult.Opened>(
            harness.broker.open(PRESENTATION_HWND, Thread.currentThread()),
        )
    }

    @Test
    fun targetRejectsNonPositiveBounds() {
        assertFailsWith<IllegalArgumentException> {
            presentationTarget().copy(bounds = presentationRect(width = 0))
        }
        assertFailsWith<IllegalArgumentException> {
            presentationTarget().copy(bounds = presentationRect(height = -1))
        }
        assertFailsWith<IllegalArgumentException> {
            presentationTarget().copy(topmost = false)
        }
        assertFailsWith<IllegalArgumentException> {
            presentationTarget().copy(extendedStyle = 0x00000080)
        }
    }
}

private fun assertRestored(
    actual: Win32WindowPresentationReadback,
    initial: Win32WindowPresentationSnapshot,
) {
    assertEquals(initial.placement.normalPosition, actual.placement.normalPosition)
    assertEquals(initial.properties.style, actual.properties.style)
    assertEquals(initial.properties.extendedStyle, actual.properties.extendedStyle)
    assertEquals(initial.properties.visible, actual.properties.visible)
    assertEquals(initial.properties.clientWidth, actual.properties.clientWidth)
    assertEquals(initial.properties.clientHeight, actual.properties.clientHeight)
    assertEquals(initial.topmost, actual.topmost)
}

private fun <T> offThread(block: () -> T): T {
    val result = AtomicReference<Any?>()
    val failure = AtomicReference<Throwable?>()
    val thread = Thread {
        try {
            result.set(block())
        } catch (error: Throwable) {
            failure.set(error)
        }
    }
    thread.start()
    thread.join()
    failure.get()?.let { throw it }
    @Suppress("UNCHECKED_CAST")
    return result.get() as T
}
