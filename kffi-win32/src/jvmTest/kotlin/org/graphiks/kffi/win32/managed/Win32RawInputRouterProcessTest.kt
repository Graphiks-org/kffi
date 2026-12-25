package org.graphiks.kffi.win32.managed

import java.io.File
import java.util.Collections
import java.util.concurrent.TimeUnit
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import org.junit.jupiter.api.Assumptions.assumeTrue

/** Runs the process-lifetime registration scenario in a fresh native process. */
class Win32RawInputRouterProcessTest {
    @BeforeTest
    fun nativeGate() {
        assumeTrue(System.getProperty("os.name").startsWith("Windows"))
        assumeTrue(System.getenv("KFFI_WIN32_INTEGRATION") == "1")
    }

    @Test
    fun ownedRegistrationRetargetsAcrossHiddenWindows() {
        val java = File(System.getProperty("java.home"), "bin/java").path
        val process = ProcessBuilder(
            java,
            "--enable-native-access=ALL-UNNAMED",
            "-cp",
            System.getProperty("java.class.path"),
            "org.graphiks.kffi.win32.managed.Win32RawInputRouterDriverKt",
            "retarget",
        )
            .redirectErrorStream(true)
            .start()
        val lines = Collections.synchronizedList(mutableListOf<String>())
        val drain = Thread {
            process.inputStream.bufferedReader().forEachLine(lines::add)
        }.apply {
            name = "kffi-win32-raw-input-router-output"
            isDaemon = true
            start()
        }

        var finished = false
        var reaped = false
        try {
            finished = process.waitFor(SCENARIO_TIMEOUT_SECONDS, TimeUnit.SECONDS)
            if (!finished) process.destroyForcibly()
            reaped = process.waitFor(CLEANUP_TIMEOUT_SECONDS, TimeUnit.SECONDS)
        } finally {
            if (process.isAlive) {
                process.destroyForcibly()
                reaped = process.waitFor(CLEANUP_TIMEOUT_SECONDS, TimeUnit.SECONDS)
            }
            drain.join(TimeUnit.SECONDS.toMillis(CLEANUP_TIMEOUT_SECONDS))
        }

        val output = synchronized(lines) { lines.joinToString(System.lineSeparator()) }
        assertTrue(reaped && !process.isAlive, "could not reap the raw-input scenario:\n$output")
        assertTrue(drain.isAlive.not(), "the raw-input output drain did not finish:\n$output")
        assertTrue(finished, "the raw-input scenario exceeded ${SCENARIO_TIMEOUT_SECONDS}s:\n$output")
        assertEquals(0, process.exitValue(), "the raw-input scenario failed:\n$output")
        assertTrue("Exception in thread" !in output, "the raw-input scenario reported an uncaught exception:\n$output")
        assertTrue("RESULT ok" in output, "the raw-input scenario never reported RESULT ok:\n$output")
    }

    private companion object {
        const val SCENARIO_TIMEOUT_SECONDS: Long = 45L
        const val CLEANUP_TIMEOUT_SECONDS: Long = 5L
    }
}
