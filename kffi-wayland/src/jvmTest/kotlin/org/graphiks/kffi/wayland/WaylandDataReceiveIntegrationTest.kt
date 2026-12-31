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

// display diagnostics wire patterns
private const val DISPLAY_SYNC_PATTERN = "wl_display@\\d+\\.sync\\(new id wl_callback@\\d+\\)"
private const val REGISTRY_PROTOCOL_ERROR_PATTERN = "wl_display@\\d+\\.error\\(wl_registry@(\\d+), (\\d+), \"[^\"]*\"\\)"
// libwayland prints a bind's new id last, and as [unknown] when the interface
// comes from the caller rather than the message signature.
private const val BAD_BIND_PATTERN = "wl_registry@\\d+\\.bind\\(1073741824, \"wl_seat\", 1, new id \\[unknown\\]@\\d+\\)"
private const val PROBE_REPORT_PATTERN = "probe: display-error kind=protocol code=(\\d+) interface=(\\S+) object-id=(\\d+) message=null"
private const val PROBE_LOCAL_ERROR_LINE = "probe: display-error kind=local code=9"
// proxy introspection: the seat's wire object id, and the probe's report of it
private const val SEAT_BIND_PATTERN = "wl_registry@\\d+\\.bind\\(\\d+, \"wl_seat\", \\d+, new id (?:wl_seat|\\[unknown\\])@(\\d+)\\)"
private const val PROBE_INTROSPECTION_PATTERN = "probe: introspection id=(\\d+) class=(\\S+)"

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
 *
 * The `display-*` sequences prove `WaylandClient.checkError` the same way:
 * `null` on a healthy display, the protocol code/interface/object id of a
 * compositor-posted error, and the errno of a local socket failure. The
 * `display-diagnostics` sequence also proves the proxy introspection: the
 * seat's reported id is the one on its `wl_registry.bind` wire line.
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

    /**
     * A healthy display reports nothing: `checkError()` stays `null` before
     * and after a roundtrip, and the sequence closes cleanly. The seat the
     * sequence binds afterwards introspects to the very object id of its
     * `wl_registry.bind` wire line and to the interface it was bound with.
     */
    @Test
    fun healthyDisplayDiagnosticsAndProxyIntrospection() {
        val log = runProbe("display-diagnostics")
        val lines = Files.readString(log).lines()
        val seatId = singleMatch(lines, Regex(SEAT_BIND_PATTERN), "wl_registry.bind of wl_seat", log).groupValues[1]
        val introspection = singleMatch(lines, Regex(PROBE_INTROSPECTION_PATTERN), "probe introspection report", log)
        assertEquals(
            seatId,
            introspection.groupValues[1],
            "proxyObjectId must report the object id of the wl_registry.bind wire line; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            "wl_seat",
            introspection.groupValues[2],
            "proxyClassName must report the interface the seat was bound with; log=$log\n${lines.joinToString("\n")}",
        )
        assertStrictlyIncreasing(
            listOf(
                firstIndex(lines, Regex(DISPLAY_SYNC_PATTERN)),
                phaseIndex(lines, "diagnostics-ok"),
                firstIndex(lines, Regex(SEAT_BIND_PATTERN)),
                firstIndex(lines, Regex(PROBE_INTROSPECTION_PATTERN)),
                phaseIndex(lines, "introspection-ok"),
                phaseIndex(lines, "client-close"),
                phaseIndex(lines, "client-closed"),
            ),
            "wire order wl_display.sync < PHASE diagnostics-ok < wl_registry.bind(wl_seat) < probe introspection report < " +
                "PHASE introspection-ok < PHASE client-close < PHASE client-closed",
            log,
            lines,
        )
        assertNoWaylandError(lines, log)
    }

    /**
     * The compositor rejects a `wl_registry.bind` on an unadvertised global
     * name with a `wl_display.error` on the registry. sway 1.9 posts
     * `wl_registry.error.invalid_object`, a code of 0: once the failed
     * roundtrip raised `hasError()`, `checkError()` must still report a
     * protocol error, with the very code and object id the compositor posted.
     */
    @Test
    fun checkErrorReportsACompositorProtocolError() {
        val log = runProbe("display-protocol-error")
        val lines = Files.readString(log).lines()
        val protocolError = singleMatch(lines, Regex(REGISTRY_PROTOCOL_ERROR_PATTERN), "wl_display.error", log)
        val postedOn = protocolError.groupValues[1]
        val postedCode = protocolError.groupValues[2]
        assertEquals(
            "0",
            postedCode,
            "sway is expected to post wl_registry.error.invalid_object for the unadvertised bind; log=$log\n${lines.joinToString("\n")}",
        )
        val report = singleMatch(lines, Regex(PROBE_REPORT_PATTERN), "probe report", log)
        assertEquals(
            postedCode,
            report.groupValues[1],
            "checkError must report the posted protocol code; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            "wl_registry",
            report.groupValues[2],
            "checkError must report the interface the error was posted on; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            postedOn,
            report.groupValues[3],
            "checkError must report the object id the error was posted on; log=$log\n${lines.joinToString("\n")}",
        )
        assertStrictlyIncreasing(
            listOf(
                firstIndex(lines, Regex(BAD_BIND_PATTERN)),
                firstIndex(lines, displayErrorPattern),
                firstIndex(lines, Regex(PROBE_REPORT_PATTERN)),
                phaseIndex(lines, "protocol-error-reported"),
                phaseIndex(lines, "client-close"),
                phaseIndex(lines, "client-closed"),
            ),
            "wire order wl_registry.bind(unadvertised name) < wl_display.error < probe report < " +
                "PHASE protocol-error-reported < PHASE client-close < PHASE client-closed",
            log,
            lines,
        )
    }

    /**
     * A closed display socket is a local failure: the next roundtrip fails
     * without any `wl_display.error`, and `checkError()` must report the
     * `EBADF` errno as a local error.
     */
    @Test
    fun checkErrorReportsALocalSocketFailure() {
        val log = runProbe("display-local-error")
        val lines = Files.readString(log).lines()
        assertTrue(
            lines.any { line -> line.contains(PROBE_LOCAL_ERROR_LINE) },
            "checkError must report the EBADF of the closed socket; log=$log\n${lines.joinToString("\n")}",
        )
        assertStrictlyIncreasing(
            listOf(
                firstIndex(lines, Regex(PROBE_LOCAL_ERROR_LINE)),
                phaseIndex(lines, "local-error-reported"),
                phaseIndex(lines, "client-close"),
                phaseIndex(lines, "client-closed"),
            ),
            "wire order probe report < PHASE local-error-reported < PHASE client-close < PHASE client-closed",
            log,
            lines,
        )
        assertNoWaylandError(lines, log)
    }
}
