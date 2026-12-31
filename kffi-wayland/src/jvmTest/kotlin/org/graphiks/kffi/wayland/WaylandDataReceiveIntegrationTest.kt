package org.graphiks.kffi.wayland

import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.concurrent.TimeUnit
import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

private val displayErrorPattern = Regex("wl_display@\\d+\\.error")

/** Exact `PHASE <name>` marker position (wire lines never equal a marker line). */
private fun phaseIndex(lines: List<String>, name: String): Int =
    lines.indexOfFirst { line -> line.trim() == "PHASE $name" }

private fun matchingIndices(lines: List<String>, pattern: Regex): List<Int> =
    lines.indices.filter { index -> pattern.containsMatchIn(lines[index]) }

/** First wire line matching [pattern], `-1` when absent. */
private fun firstIndex(lines: List<String>, pattern: Regex): Int =
    matchingIndices(lines, pattern).firstOrNull() ?: -1

/** The single wire line matching [pattern] (its first capture group is an id or serial). */
private fun singleMatch(lines: List<String>, pattern: Regex, description: String, log: Path): MatchResult {
    val matches = lines.mapNotNull { line -> pattern.find(line) }
    assertEquals(
        1,
        matches.size,
        "expected exactly one $description line but got ${matches.size}; log=$log\n${lines.joinToString("\n")}",
    )
    return matches[0]
}

private fun assertStrictlyIncreasing(positions: List<Int>, description: String, log: Path, lines: List<String>) {
    assertTrue(
        positions.zipWithNext().all { (first, second) -> first >= 0 && first < second },
        "expected strictly increasing $description but got positions $positions; log=$log\n${lines.joinToString("\n")}",
    )
}

private fun assertNoWaylandError(lines: List<String>, log: Path) {
    assertTrue(
        lines.none { line -> displayErrorPattern.containsMatchIn(line) },
        "Wayland error present in the wire log; log=$log\n${lines.joinToString("\n")}",
    )
}

// ID-specific wire patterns: the trailing delimiter disambiguates @1 from @10.
private const val CREATE_DATA_SOURCE_PATTERN = "wl_data_device_manager@\\d+\\.create_data_source\\(new id wl_data_source@(\\d+)\\)"
private const val GET_DATA_DEVICE_PATTERN = "wl_data_device_manager@\\d+\\.get_data_device\\(new id wl_data_device@(\\d+), wl_seat@\\d+\\)"
private const val KEYBOARD_ENTER_PATTERN = "wl_keyboard@\\d+\\.enter\\((\\d+), wl_surface@\\d+"
private fun offerMimePatternFor(sourceId: Long): Regex = Regex("wl_data_source@$sourceId\\.offer\\(\"text/plain\"\\)")
private fun setSelectionPatternFor(sourceId: Long, deviceId: Long): Regex =
    Regex("wl_data_device@$deviceId\\.set_selection\\(wl_data_source@$sourceId, (\\d+)\\)")
private fun dataOfferPatternFor(deviceId: Long): Regex =
    Regex("wl_data_device@$deviceId\\.data_offer\\(new id wl_data_offer@(\\d+)\\)")
private fun selectionPatternFor(deviceId: Long, offerId: Long): Regex =
    Regex("wl_data_device@$deviceId\\.selection\\(wl_data_offer@$offerId\\)")
private fun receivePatternFor(offerId: Long): Regex =
    Regex("wl_data_offer@$offerId\\.receive\\(\"text/plain\", fd -?\\d+\\)")
private fun sendPatternFor(sourceId: Long): Regex = Regex("wl_data_source@$sourceId\\.send\\(\"text/plain\", fd -?\\d+\\)")

/**
 * Integration proof that `WaylandDataOffer.receive` reads a selection payload
 * through the real Wayland path: `pipe2`, `wl_data_offer.receive(mime, fd)`
 * marshaled with a `(string, fd)` argument pair, the client's write end
 * closed so the caller's read reaches EOF. Same contract as
 * [WaylandShmRetireIntegrationTest]: the runner starts the compositor and
 * exports `WAYLAND_DISPLAY`/`XDG_RUNTIME_DIR` before invoking this class (the
 * `waylandIntegrationTest` task). Wire evidence is produced by the child probe
 * [WaylandDataReceiveWireProbe]; this class only spawns it and asserts the
 * ordered log.
 */
class WaylandDataReceiveIntegrationTest {

    private fun requireCompositorEnvironment() {
        assumeTrue(
            System.getenv("KFFI_WAYLAND_INTEGRATION") == "1",
            "KFFI_WAYLAND_INTEGRATION must equal 1",
        )
        assumeTrue(
            !System.getenv("WAYLAND_DISPLAY").isNullOrBlank(),
            "WAYLAND_DISPLAY is missing; start the compositor runner first",
        )
        assumeTrue(
            !System.getenv("XDG_RUNTIME_DIR").isNullOrBlank(),
            "XDG_RUNTIME_DIR is missing; the test cannot locate the compositor socket",
        )
    }

    /**
     * Spawns the wire probe for the requested [sequence] under the compositor
     * environment and returns its ordered log path after requiring a clean
     * child exit.
     */
    private fun runProbe(sequence: String): Path {
        requireCompositorEnvironment()
        val classpath = System.getProperty("kffi.wayland.testClasspath")
        val artifactDir = System.getProperty("kffi.wayland.defaultArtifactDir")
        assumeTrue(!classpath.isNullOrBlank(), "kffi.wayland.testClasspath is missing")
        assumeTrue(!artifactDir.isNullOrBlank(), "kffi.wayland.defaultArtifactDir is missing")
        val directory = Paths.get(artifactDir.orEmpty())
        Files.createDirectories(directory)
        val log = directory.resolve("data-receive-$sequence.log")
        Files.deleteIfExists(log)
        val javaExecutable = Paths.get(System.getProperty("java.home"), "bin", "java").toString()
        val builder = ProcessBuilder(
            javaExecutable,
            "--enable-native-access=ALL-UNNAMED",
            "-cp",
            classpath.orEmpty(),
            "org.graphiks.kffi.wayland.WaylandDataReceiveWireProbe",
            sequence,
        )
        builder.environment()["WAYLAND_DEBUG"] = "1"
        builder.redirectErrorStream(true)
        builder.redirectOutput(log.toFile())
        val process = builder.start()
        val finished = process.waitFor(30, TimeUnit.SECONDS)
        if (!finished) {
            process.destroyForcibly()
            process.waitFor(5, TimeUnit.SECONDS)
        }
        val output = Files.readString(log)
        assertTrue(finished, "wire probe timed out (a pipe write end was never closed?); log=$log\n$output")
        assertEquals(0, process.exitValue(), "wire probe failed; log=$log\n$output")
        return log
    }

    /**
     * The self-contained clipboard round trip: the selection we set with the
     * focus enter serial is relayed back with an offer, `receive` marshals
     * `(string, fd)` twice, the compositor asks our source for the payload,
     * and both pipes reach EOF with the payload on the first one.
     */
    @Test
    fun dataOfferReceiveReadsTheSelectionPayload() {
        val log = runProbe("data-offer-receive")
        val lines = Files.readString(log).lines()
        // object ids are uint32: server-created proxies (the offer) start at 0xff000000
        val sourceId = singleMatch(lines, Regex(CREATE_DATA_SOURCE_PATTERN), "create_data_source", log).groupValues[1].toLong()
        val deviceId = singleMatch(lines, Regex(GET_DATA_DEVICE_PATTERN), "get_data_device", log).groupValues[1].toLong()
        val dataOffer = dataOfferPatternFor(deviceId)
        val offerId = singleMatch(lines, dataOffer, "data_offer", log).groupValues[1].toLong()
        val setSelection = setSelectionPatternFor(sourceId, deviceId)
        val receives = matchingIndices(lines, receivePatternFor(offerId))
        val sends = matchingIndices(lines, sendPatternFor(sourceId))
        assertEquals(
            2,
            receives.size,
            "expected exactly two wl_data_offer@$offerId.receive(\"text/plain\", fd) requests; log=$log\n${lines.joinToString("\n")}",
        )
        assertTrue(
            sends.isNotEmpty(),
            "the compositor never asked wl_data_source@$sourceId for the payload (no send event); log=$log\n${lines.joinToString("\n")}",
        )
        // wlroots rejects set_selection unless the serial is one it issued to
        // this client: the probe must reuse the wl_keyboard.enter serial.
        val enterSerial = singleMatch(lines, Regex(KEYBOARD_ENTER_PATTERN), "wl_keyboard.enter", log).groupValues[1]
        assertEquals(
            enterSerial,
            singleMatch(lines, setSelection, "set_selection", log).groupValues[1],
            "set_selection must reuse the wl_keyboard.enter serial; log=$log\n${lines.joinToString("\n")}",
        )
        assertStrictlyIncreasing(
            listOf(
                firstIndex(lines, Regex(KEYBOARD_ENTER_PATTERN)),
                firstIndex(lines, offerMimePatternFor(sourceId)),
                firstIndex(lines, setSelection),
                firstIndex(lines, dataOffer),
                firstIndex(lines, selectionPatternFor(deviceId, offerId)),
                phaseIndex(lines, "selection-seen"),
                receives[0],
                receives[1],
                phaseIndex(lines, "receive-done"),
                sends[0],
                phaseIndex(lines, "payload-read"),
                phaseIndex(lines, "client-close"),
                phaseIndex(lines, "client-closed"),
            ),
            "wire order wl_keyboard.enter($enterSerial) < wl_data_source@$sourceId.offer < " +
                "wl_data_device@$deviceId.set_selection(wl_data_source@$sourceId, $enterSerial) < " +
                "wl_data_device@$deviceId.data_offer(new id wl_data_offer@$offerId) < " +
                "wl_data_device@$deviceId.selection(wl_data_offer@$offerId) < PHASE selection-seen < " +
                "first wl_data_offer@$offerId.receive(\"text/plain\", fd) < second receive < PHASE receive-done < " +
                "first wl_data_source@$sourceId.send(\"text/plain\", fd) < PHASE payload-read < " +
                "PHASE client-close < PHASE client-closed",
            log,
            lines,
        )
        assertTrue(
            lines.any { line -> line.contains("probe: payload first=\"clipboard-payload\"") },
            "the first pipe must deliver the source payload; log=$log\n${lines.joinToString("\n")}",
        )
        assertNoWaylandError(lines, log)
    }
}
