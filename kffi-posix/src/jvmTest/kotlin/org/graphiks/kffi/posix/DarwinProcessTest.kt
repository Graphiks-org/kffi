package org.graphiks.kffi.posix

import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse

class DarwinProcessTest {
    @Test
    fun isMainThreadReportsFalseFromEveryReachableJvmThread() {
        if (!isDarwin()) return

        // The JVM runs Java main on a thread of its own, so neither the test
        // worker nor a thread spawned from it is the process's first thread.
        assertFalse(DarwinProcess.isMainThread())
        assertFalse(DarwinProcess.isMainThread(), "the cached handle must report the same thread again")

        var fromSpawnedThread: Boolean? = null
        val thread = Thread { fromSpawnedThread = DarwinProcess.isMainThread() }
        thread.start()
        thread.join()

        assertEquals(false, fromSpawnedThread)
    }

    @Test
    fun isMainThreadFailsWhereTheDarwinSymbolDoesNotExist() {
        if (isDarwin()) return

        repeat(2) {
            val failure = assertFailsWith<IllegalStateException> { DarwinProcess.isMainThread() }

            assertContains(failure.message.orEmpty(), "pthread_main_np")
            assertContains(failure.message.orEmpty(), "Darwin-only")
            assertContains(failure.message.orEmpty(), "macOS")
        }
    }

    private fun isDarwin(): Boolean = System.getProperty("os.name").startsWith("Mac")
}
