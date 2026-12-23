package org.graphiks.kffi.wayland

import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.concurrent.TimeUnit
import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

private val bufferDestroyPattern = Regex("wl_buffer@\\d+\\.destroy")
private val poolDestroyPattern = Regex("wl_shm_pool@\\d+\\.destroy")
private val bufferReleasePattern = Regex("wl_buffer@\\d+\\.release")
private val surfaceAttachPattern = Regex("wl_surface@\\d+\\.attach")
private val displayErrorPattern = Regex("wl_display@\\d+\\.error")

/** Exact `PHASE <name>` marker position (wire lines never equal a marker line). */
private fun phaseIndex(lines: List<String>, name: String): Int =
    lines.indexOfFirst { line -> line.trim() == "PHASE $name" }

/** Pool and buffer object IDs of one created buffer, parsed from the wire log. */
private data class WireBufferIds(val poolId: Int, val bufferId: Int)

/** IDs of the buffer whose `create_buffer` request precedes the given creation marker. */
private fun wireBufferIdsBefore(lines: List<String>, marker: String): WireBufferIds {
    val markerIndex = phaseIndex(lines, marker)
    assertTrue(markerIndex >= 0, "PHASE $marker missing from the wire log")
    val createPattern = Regex("wl_shm_pool@(\\d+)\\.create_buffer\\(new id wl_buffer@(\\d+)")
    for (index in markerIndex - 1 downTo 0) {
        val match = createPattern.find(lines[index])
        if (match != null) {
            return WireBufferIds(match.groupValues[1].toInt(), match.groupValues[2].toInt())
        }
    }
    throw AssertionError("no wl_shm_pool.create_buffer line before PHASE $marker")
}

// ID-specific wire patterns: the trailing delimiter disambiguates @1 from @10.
private fun attachPatternFor(bufferId: Int): Regex = Regex("wl_surface@\\d+\\.attach\\(wl_buffer@$bufferId,")
private fun releasePatternFor(bufferId: Int): Regex = Regex("wl_buffer@$bufferId\\.release\\(\\)")
private fun bufferDestroyPatternFor(bufferId: Int): Regex = Regex("wl_buffer@$bufferId\\.destroy\\(\\)")
private fun poolDestroyPatternFor(poolId: Int): Regex = Regex("wl_shm_pool@$poolId\\.destroy\\(\\)")

private fun matchingIndices(lines: List<String>, pattern: Regex): List<Int> =
    lines.indices.filter { index -> pattern.containsMatchIn(lines[index]) }

/** Lines before the first `PHASE cleanup` marker, so replacement teardown is out of scope. */
private fun preCleanupScope(lines: List<String>, log: Path): List<String> {
    val cleanup = phaseIndex(lines, "cleanup")
    assertTrue(cleanup >= 0, "PHASE cleanup missing; log=$log\n${lines.joinToString("\n")}")
    return lines.subList(0, cleanup)
}

private fun assertStrictlyIncreasing(positions: List<Int>, description: String, log: Path, lines: List<String>) {
    assertTrue(
        positions.zipWithNext().all { (first, second) -> first >= 0 && first < second },
        "expected strictly increasing $description but got positions $positions; log=$log\n${lines.joinToString("\n")}",
    )
}

private fun assertNoReleaseDeadline(lines: List<String>, log: Path) {
    assertTrue(
        lines.none { line -> line.trim() == "PHASE release-deadline" },
        "PHASE release-deadline present; no release was observed before the deadline; log=$log\n${lines.joinToString("\n")}",
    )
}

private fun assertNoWaylandError(lines: List<String>, log: Path) {
    assertTrue(
        lines.none { line -> displayErrorPattern.containsMatchIn(line) },
        "Wayland error present in the wire log; log=$log\n${lines.joinToString("\n")}",
    )
}

/** Indices strictly between two ordered `PHASE` markers; both must exist and be ordered. */
private fun indicesBetween(lines: List<String>, startMarker: String, endMarker: String, log: Path): IntRange {
    val start = phaseIndex(lines, startMarker)
    val end = phaseIndex(lines, endMarker)
    assertTrue(start >= 0, "PHASE $startMarker missing; log=$log\n${lines.joinToString("\n")}")
    assertTrue(end >= 0, "PHASE $endMarker missing; log=$log\n${lines.joinToString("\n")}")
    assertTrue(
        start < end,
        "PHASE $startMarker ($start) must precede PHASE $endMarker ($end); log=$log\n${lines.joinToString("\n")}",
    )
    return (start + 1) until end
}

/**
 * Integration proofs for release-aware `WaylandShmBuffer.retire()` against a
 * real compositor. Same contract as [WaylandClientIntegrationTest]: the runner
 * starts the compositor and exports `WAYLAND_DISPLAY`/`XDG_RUNTIME_DIR` before
 * invoking this class (the `waylandIntegrationTest` task). Wire evidence is
 * produced by the child probe [WaylandShmRetireWireProbe]; this class only
 * spawns it and asserts the ordered log.
 */
class WaylandShmRetireIntegrationTest {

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
     * Spawns the wire probe for [scenario] under the compositor environment
     * and returns its ordered log path after requiring a clean child exit.
     */
    private fun runProbe(scenario: String): Path {
        requireCompositorEnvironment()
        val classpath = System.getProperty("kffi.wayland.testClasspath")
        val artifactDir = System.getProperty("kffi.wayland.defaultArtifactDir")
        assumeTrue(!classpath.isNullOrBlank(), "kffi.wayland.testClasspath is missing")
        assumeTrue(!artifactDir.isNullOrBlank(), "kffi.wayland.defaultArtifactDir is missing")
        val directory = Paths.get(artifactDir.orEmpty())
        Files.createDirectories(directory)
        val log = directory.resolve("shm-retire-$scenario.log")
        Files.deleteIfExists(log)
        val javaExecutable = Paths.get(System.getProperty("java.home"), "bin", "java").toString()
        val builder = ProcessBuilder(
            javaExecutable,
            "--enable-native-access=ALL-UNNAMED",
            "-cp",
            classpath.orEmpty(),
            "org.graphiks.kffi.wayland.WaylandShmRetireWireProbe",
            scenario,
            log.toAbsolutePath().toString(),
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
        assertTrue(finished, "wire probe timed out; log=$log\n$output")
        assertEquals(0, process.exitValue(), "wire probe failed; log=$log\n$output")
        return log
    }

    @Test
    fun neverAttachedRetireDestroysImmediately() {
        val log = runProbe("never-attached")
        val lines = Files.readString(log).lines()
        val before = lines.indexOfFirst { line -> line.contains("PHASE before-retire") }
        val after = lines.indexOfFirst { line -> line.contains("PHASE after-retire") }
        assertTrue(
            before >= 0 && after >= 0 && before < after,
            "phase markers missing or out of order (before=$before after=$after); log=$log",
        )
        val bufferDestroys = lines.indices.filter { index -> bufferDestroyPattern.containsMatchIn(lines[index]) }
        val poolDestroys = lines.indices.filter { index -> poolDestroyPattern.containsMatchIn(lines[index]) }
        assertEquals(
            1,
            bufferDestroys.size,
            "expected exactly one wl_buffer destroy; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            1,
            poolDestroys.size,
            "expected exactly one wl_shm_pool destroy; log=$log\n${lines.joinToString("\n")}",
        )
        assertTrue(
            bufferDestroys[0] > before && bufferDestroys[0] < after,
            "wl_buffer destroy at line ${bufferDestroys[0]} is not between the phase markers " +
                "($before, $after); log=$log",
        )
        assertTrue(
            poolDestroys[0] > before && poolDestroys[0] < after,
            "wl_shm_pool destroy at line ${poolDestroys[0]} is not between the phase markers " +
                "($before, $after); log=$log",
        )
    }

    @Test
    fun pendingRetireWaitsForRelease() {
        val log = runProbe("pending-retire")
        val lines = Files.readString(log).lines()
        val cleanup = lines.indexOfFirst { line -> line.contains("PHASE cleanup") }
        assertTrue(
            cleanup >= 0,
            "PHASE cleanup marker missing; log=$log\n${lines.joinToString("\n")}",
        )
        // Only lines before PHASE cleanup are evaluated, so the replacement
        // buffer's teardown destroys are not counted as retired-buffer destroys.
        val scope = lines.subList(0, cleanup)
        val attach = scope.indexOfFirst { line -> surfaceAttachPattern.containsMatchIn(line) }
        val retirePending = scope.indexOfFirst { line -> line.contains("PHASE retire-pending") }
        val replacementAttached = scope.indexOfFirst { line -> line.contains("PHASE replacement-attached") }
        val release = scope.indexOfFirst { line -> bufferReleasePattern.containsMatchIn(line) }
        val bufferDestroy = scope.indexOfFirst { line -> bufferDestroyPattern.containsMatchIn(line) }
        val poolDestroy = scope.indexOfFirst { line -> poolDestroyPattern.containsMatchIn(line) }
        val positions = listOf(attach, retirePending, replacementAttached, release, bufferDestroy, poolDestroy)
        assertTrue(
            positions.zipWithNext().all { (first, second) -> first >= 0 && first < second },
            "expected strictly increasing wire order first wl_surface.attach < PHASE retire-pending < " +
                "PHASE replacement-attached < first wl_buffer.release < wl_buffer.destroy < " +
                "wl_shm_pool.destroy within the pre-cleanup scope but got positions " +
                "$positions (attach, retire-pending, replacement-attached, release, buffer-destroy, " +
                "pool-destroy); log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            1,
            scope.count { line -> bufferDestroyPattern.containsMatchIn(line) },
            "expected exactly one wl_buffer destroy before PHASE cleanup; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            1,
            scope.count { line -> poolDestroyPattern.containsMatchIn(line) },
            "expected exactly one wl_shm_pool destroy before PHASE cleanup; log=$log\n${lines.joinToString("\n")}",
        )
        assertTrue(
            lines.none { line -> displayErrorPattern.containsMatchIn(line) },
            "Wayland error present in the wire log; log=$log\n${lines.joinToString("\n")}",
        )
        assertTrue(
            scope.any { line -> line.contains("PHASE release-observed") },
            "PHASE release-observed missing from the pre-cleanup scope; log=$log\n${lines.joinToString("\n")}",
        )
        assertTrue(
            lines.none { line -> line.contains("PHASE release-deadline") },
            "PHASE release-deadline present; no release was observed before the deadline; " +
                "log=$log\n${lines.joinToString("\n")}",
        )
    }

    /** Proof 1: a normally released (not retired) buffer is destroyed immediately by retire(). */
    @Test
    fun releaseBeforeRetireDestroysImmediately() {
        val log = runProbe("release-before-retire")
        val lines = Files.readString(log).lines()
        val scope = preCleanupScope(lines, log)
        val ids = wireBufferIdsBefore(scope, "buffer-a-created")
        val attaches = matchingIndices(scope, attachPatternFor(ids.bufferId))
        val releases = matchingIndices(scope, releasePatternFor(ids.bufferId))
        val bufferDestroys = matchingIndices(scope, bufferDestroyPatternFor(ids.bufferId))
        val poolDestroys = matchingIndices(scope, poolDestroyPatternFor(ids.poolId))
        assertEquals(1, attaches.size, "expected exactly one attach of wl_buffer@${ids.bufferId}; log=$log")
        assertEquals(1, releases.size, "expected exactly one release of wl_buffer@${ids.bufferId}; log=$log")
        assertEquals(1, bufferDestroys.size, "expected exactly one destroy of wl_buffer@${ids.bufferId} before cleanup; log=$log")
        assertEquals(1, poolDestroys.size, "expected exactly one destroy of wl_shm_pool@${ids.poolId} before cleanup; log=$log")
        // Pre-retire marker = PHASE released, retire marker = PHASE retiring (printed
        // immediately before the call because libwayland logs outgoing requests at
        // marshal time); PHASE retired after the call brackets the destroys inside
        // retire(), which is the immediacy evidence.
        assertStrictlyIncreasing(
            listOf(
                releases[0],
                phaseIndex(scope, "released"),
                phaseIndex(scope, "retiring"),
                bufferDestroys[0],
                poolDestroys[0],
                phaseIndex(scope, "retired"),
            ),
            "wire order release < PHASE released < PHASE retiring < wl_buffer@${ids.bufferId}.destroy" +
                " < wl_shm_pool@${ids.poolId}.destroy < PHASE retired",
            log,
            lines,
        )
        assertTrue(
            scope.any { line -> line.contains("probe: release consumer invocations=1") },
            "the active consumer must observe the pre-retire release exactly once; log=$log",
        )
        assertNoReleaseDeadline(lines, log)
        assertNoWaylandError(lines, log)
    }

    /** Proof 2: content stays usable after a normal release; re-attach resets the cycle. */
    @Test
    fun contentAfterReleaseAndReattachResetsCycle() {
        val log = runProbe("reattach-cycle")
        val lines = Files.readString(log).lines()
        val scope = preCleanupScope(lines, log)
        val ids = wireBufferIdsBefore(scope, "buffer-a-created")
        val attaches = matchingIndices(scope, attachPatternFor(ids.bufferId))
        val releases = matchingIndices(scope, releasePatternFor(ids.bufferId))
        val bufferDestroys = matchingIndices(scope, bufferDestroyPatternFor(ids.bufferId))
        val poolDestroys = matchingIndices(scope, poolDestroyPatternFor(ids.poolId))
        assertEquals(2, attaches.size, "expected exactly two attaches of wl_buffer@${ids.bufferId}; log=$log")
        assertEquals(2, releases.size, "expected exactly two releases of wl_buffer@${ids.bufferId}; log=$log")
        assertEquals(1, bufferDestroys.size, "expected exactly one destroy of wl_buffer@${ids.bufferId} before cleanup; log=$log")
        assertEquals(1, poolDestroys.size, "expected exactly one destroy of wl_shm_pool@${ids.poolId} before cleanup; log=$log")
        val reattached = phaseIndex(scope, "reattached")
        assertStrictlyIncreasing(
            listOf(
                releases[0],
                phaseIndex(scope, "first-release-observed"),
                phaseIndex(scope, "content-after-release"),
                reattached,
                phaseIndex(scope, "retire-second"),
                releases[1],
                bufferDestroys[0],
                poolDestroys[0],
                phaseIndex(scope, "second-release-observed"),
            ),
            "wire order first release < PHASE first-release-observed < PHASE content-after-release" +
                " < PHASE reattached < PHASE retire-second < second release < wl_buffer@${ids.bufferId}.destroy" +
                " < wl_shm_pool@${ids.poolId}.destroy < PHASE second-release-observed",
            log,
            lines,
        )
        assertTrue(
            bufferDestroys.none { index -> index > releases[0] && index < reattached },
            "no wl_buffer@${ids.bufferId} destroy may occur between the first release and the re-attach; log=$log",
        )
        assertTrue(
            scope.any { line -> line.contains("probe: consumer invocations=1") },
            "the consumer revoked by retire() must not run for the second release; log=$log",
        )
        assertNoReleaseDeadline(lines, log)
        assertNoWaylandError(lines, log)
    }

    /** Proof 3a: pending retire forced by close(); repeated close/retire calls are no-ops. */
    @Test
    fun forcedCloseAfterPendingRetireIsIdempotent() {
        val log = runProbe("force-close")
        val lines = Files.readString(log).lines()
        val scope = preCleanupScope(lines, log)
        val ids = wireBufferIdsBefore(scope, "buffer-a-created")
        val attaches = matchingIndices(scope, attachPatternFor(ids.bufferId))
        val releases = matchingIndices(scope, releasePatternFor(ids.bufferId))
        val bufferDestroys = matchingIndices(scope, bufferDestroyPatternFor(ids.bufferId))
        val poolDestroys = matchingIndices(scope, poolDestroyPatternFor(ids.poolId))
        assertEquals(1, attaches.size, "expected exactly one attach of wl_buffer@${ids.bufferId}; log=$log")
        assertEquals(0, releases.size, "no release may be involved in the forced close; log=$log")
        assertEquals(1, bufferDestroys.size, "expected exactly one destroy of wl_buffer@${ids.bufferId} before cleanup; log=$log")
        assertEquals(1, poolDestroys.size, "expected exactly one destroy of wl_shm_pool@${ids.poolId} before cleanup; log=$log")
        assertStrictlyIncreasing(
            listOf(attaches[0], phaseIndex(scope, "force-close"), bufferDestroys[0], poolDestroys[0], phaseIndex(scope, "forced")),
            "wire order attach < PHASE force-close < wl_buffer@${ids.bufferId}.destroy" +
                " < wl_shm_pool@${ids.poolId}.destroy < PHASE forced (no destroy before the force marker)",
            log,
            lines,
        )
        assertNoWaylandError(lines, log)
    }

    /** Proof 3b: never-attached close() then retire()/close() again destroys exactly once. */
    @Test
    fun closeThenRetireNeverAttachedIsIdempotent() {
        val log = runProbe("close-then-retire")
        val lines = Files.readString(log).lines()
        val scope = preCleanupScope(lines, log)
        val ids = wireBufferIdsBefore(scope, "buffer-a-created")
        val releases = matchingIndices(scope, releasePatternFor(ids.bufferId))
        val bufferDestroys = matchingIndices(scope, bufferDestroyPatternFor(ids.bufferId))
        val poolDestroys = matchingIndices(scope, poolDestroyPatternFor(ids.poolId))
        assertEquals(0, releases.size, "a never-attached buffer must not be released; log=$log")
        assertEquals(1, bufferDestroys.size, "expected exactly one destroy of wl_buffer@${ids.bufferId} before cleanup; log=$log")
        assertEquals(1, poolDestroys.size, "expected exactly one destroy of wl_shm_pool@${ids.poolId} before cleanup; log=$log")
        assertEquals(1, matchingIndices(lines, bufferDestroyPatternFor(ids.bufferId)).size, "exactly one wl_buffer destroy in the whole log; log=$log")
        assertEquals(1, matchingIndices(lines, poolDestroyPatternFor(ids.poolId)).size, "exactly one wl_shm_pool destroy in the whole log; log=$log")
        assertStrictlyIncreasing(
            listOf(phaseIndex(scope, "before-close"), bufferDestroys[0], poolDestroys[0], phaseIndex(scope, "after-close")),
            "wire order PHASE before-close < wl_buffer@${ids.bufferId}.destroy" +
                " < wl_shm_pool@${ids.poolId}.destroy < PHASE after-close",
            log,
            lines,
        )
        assertNoWaylandError(lines, log)
    }

    /** Proof 4: content/addReleaseListener/attachAndCommit guards reject without marshaling. */
    @Test
    fun guardsRejectWithoutMarshaling() {
        val log = runProbe("guards")
        val lines = Files.readString(log).lines()
        val scope = preCleanupScope(lines, log)
        val ids = wireBufferIdsBefore(scope, "buffer-a-created")
        val attaches = matchingIndices(scope, attachPatternFor(ids.bufferId))
        val bufferDestroys = matchingIndices(scope, bufferDestroyPatternFor(ids.bufferId))
        val poolDestroys = matchingIndices(scope, poolDestroyPatternFor(ids.poolId))
        assertEquals(
            1,
            attaches.size,
            "the rejected attach calls must marshal nothing; expected exactly one attach of wl_buffer@${ids.bufferId}; log=$log",
        )
        assertEquals(1, bufferDestroys.size, "no additional destroy after the repeated guarded calls; log=$log")
        assertEquals(1, poolDestroys.size, "no additional destroy after the repeated guarded calls; log=$log")
        assertStrictlyIncreasing(
            listOf(
                phaseIndex(scope, "retire-pending"),
                phaseIndex(scope, "guards-pending-ok"),
                bufferDestroys[0],
                poolDestroys[0],
                phaseIndex(scope, "guards-closed-ok"),
            ),
            "wire order PHASE retire-pending < PHASE guards-pending-ok < wl_buffer@${ids.bufferId}.destroy" +
                " < wl_shm_pool@${ids.poolId}.destroy < PHASE guards-closed-ok",
            log,
            lines,
        )
        assertNoWaylandError(lines, log)
    }

    /** Proof 5a: two consumers fan out on the first release; revocation quiesces the revoked one. */
    @Test
    fun twoListenersFanOutAndRevocationQuiesces() {
        val log = runProbe("two-listeners")
        val lines = Files.readString(log).lines()
        val scope = preCleanupScope(lines, log)
        val ids = wireBufferIdsBefore(scope, "buffer-a-created")
        val attaches = matchingIndices(scope, attachPatternFor(ids.bufferId))
        val releases = matchingIndices(scope, releasePatternFor(ids.bufferId))
        val bufferDestroys = matchingIndices(scope, bufferDestroyPatternFor(ids.bufferId))
        val poolDestroys = matchingIndices(scope, poolDestroyPatternFor(ids.poolId))
        assertEquals(2, attaches.size, "expected exactly two attaches of wl_buffer@${ids.bufferId}; log=$log")
        assertEquals(2, releases.size, "expected two real releases of wl_buffer@${ids.bufferId}; log=$log")
        assertEquals(0, bufferDestroys.size, "buffer A is only closed during cleanup; log=$log")
        assertEquals(0, poolDestroys.size, "buffer A's pool is only destroyed during cleanup; log=$log")
        assertStrictlyIncreasing(
            listOf(
                releases[0],
                phaseIndex(scope, "first-release-observed"),
                phaseIndex(scope, "consumer1-revoked"),
                phaseIndex(scope, "reattached"),
                releases[1],
                phaseIndex(scope, "second-release-observed"),
                phaseIndex(scope, "listeners-ok"),
            ),
            "wire order first release < PHASE first-release-observed < PHASE consumer1-revoked" +
                " < PHASE reattached < second release < PHASE second-release-observed < PHASE listeners-ok",
            log,
            lines,
        )
        assertTrue(
            scope.any { line -> line.contains("probe: first-release counts first=1 second=1") },
            "both active consumers must run exactly once for the first release; log=$log",
        )
        assertTrue(
            scope.any { line -> line.contains("probe: second-release counts first=1 second=2") },
            "the revoked consumer must stay at one while the active consumer advances to two; log=$log",
        )
        assertNoReleaseDeadline(lines, log)
        assertNoWaylandError(lines, log)
    }

    /** Proof 5b: a throwing consumer routes the same throwable to onFailure; later consumers still run. */
    @Test
    fun consumerExceptionIsRoutedAndIsolated() {
        val log = runProbe("consumer-exception")
        val lines = Files.readString(log).lines()
        val scope = preCleanupScope(lines, log)
        val ids = wireBufferIdsBefore(scope, "buffer-a-created")
        val attaches = matchingIndices(scope, attachPatternFor(ids.bufferId))
        val releases = matchingIndices(scope, releasePatternFor(ids.bufferId))
        val bufferDestroys = matchingIndices(scope, bufferDestroyPatternFor(ids.bufferId))
        val poolDestroys = matchingIndices(scope, poolDestroyPatternFor(ids.poolId))
        assertEquals(1, attaches.size, "expected exactly one attach of wl_buffer@${ids.bufferId}; log=$log")
        assertEquals(1, releases.size, "expected one real release of wl_buffer@${ids.bufferId}; log=$log")
        assertEquals(0, bufferDestroys.size, "buffer A is only closed during cleanup; log=$log")
        assertEquals(0, poolDestroys.size, "buffer A's pool is only destroyed during cleanup; log=$log")
        assertStrictlyIncreasing(
            listOf(releases[0], phaseIndex(scope, "release-observed"), phaseIndex(scope, "exception-isolated")),
            "wire order release < PHASE release-observed < PHASE exception-isolated",
            log,
            lines,
        )
        assertTrue(
            scope.any { line -> line.contains("probe: exception-isolation same=true throwing=1 normal=1") },
            "onFailure must receive the same throwable and the later normal consumer must still run; log=$log",
        )
        assertNoReleaseDeadline(lines, log)
        assertNoWaylandError(lines, log)
    }

    /**
     * Task 5 proof 1: a pending retired buffer is owned by the client —
     * WaylandClient.close() must marshal its buffer/pool destructors strictly
     * between PHASE client-close and PHASE client-closed, with no release.
     */
    @Test
    fun clientCloseForcesPendingRetiredBuffer() {
        val log = runProbe("client-close-pending")
        val lines = Files.readString(log).lines()
        val ids = wireBufferIdsBefore(lines, "buffer-a-created")
        val window = indicesBetween(lines, "client-close", "client-closed", log)
        val releases = matchingIndices(lines, releasePatternFor(ids.bufferId))
        val bufferDestroys = matchingIndices(lines, bufferDestroyPatternFor(ids.bufferId))
        val poolDestroys = matchingIndices(lines, poolDestroyPatternFor(ids.poolId))
        assertEquals(
            1,
            bufferDestroys.count { index -> index in window },
            "expected exactly one wl_buffer@${ids.bufferId}.destroy strictly between PHASE client-close" +
                " and PHASE client-closed; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            1,
            poolDestroys.count { index -> index in window },
            "expected exactly one wl_shm_pool@${ids.poolId}.destroy strictly between PHASE client-close" +
                " and PHASE client-closed; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            1,
            bufferDestroys.size,
            "no other wl_buffer@${ids.bufferId} destroy may occur outside the client-close window; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            1,
            poolDestroys.size,
            "no other wl_shm_pool@${ids.poolId} destroy may occur outside the client-close window; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            0,
            releases.size,
            "no release may be involved: the client forces the pending buffer without waiting for one; log=$log\n${lines.joinToString("\n")}",
        )
        assertNoWaylandError(lines, log)
    }

    /**
     * Task 5 proof 2: an active, non-retired buffer is not owned by the client —
     * client close must not destroy it, and close() after the disconnect must
     * not marshal on the disconnected proxy.
     */
    @Test
    fun activeBufferCloseAfterClientCloseMarshalsNothing() {
        val log = runProbe("active-close-after-client-close")
        val lines = Files.readString(log).lines()
        val ids = wireBufferIdsBefore(lines, "buffer-a-created")
        val clientWindow = indicesBetween(lines, "client-close", "client-closed", log)
        val bufferWindow = indicesBetween(lines, "buffer-close", "buffer-closed", log)
        assertTrue(
            phaseIndex(lines, "client-closed") < phaseIndex(lines, "buffer-close"),
            "PHASE client-closed must precede PHASE buffer-close; log=$log\n${lines.joinToString("\n")}",
        )
        val bufferDestroys = matchingIndices(lines, bufferDestroyPatternFor(ids.bufferId))
        val poolDestroys = matchingIndices(lines, poolDestroyPatternFor(ids.poolId))
        assertEquals(
            0,
            bufferDestroys.count { index -> index in clientWindow },
            "client close must not destroy the active non-retired wl_buffer@${ids.bufferId}" +
                " (the client owns only pending retired buffers); log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            0,
            poolDestroys.count { index -> index in clientWindow },
            "client close must not destroy the active non-retired wl_shm_pool@${ids.poolId}; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            0,
            bufferDestroys.count { index -> index in bufferWindow },
            "close() after disconnect must not marshal wl_buffer@${ids.bufferId}.destroy" +
                " on the disconnected proxy; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            0,
            poolDestroys.count { index -> index in bufferWindow },
            "close() after disconnect must not marshal wl_shm_pool@${ids.poolId}.destroy" +
                " on the disconnected proxy; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(0, bufferDestroys.size, "no wl_buffer@${ids.bufferId} destroy anywhere in the log; log=$log\n${lines.joinToString("\n")}")
        assertEquals(0, poolDestroys.size, "no wl_shm_pool@${ids.poolId} destroy anywhere in the log; log=$log\n${lines.joinToString("\n")}")
        assertNoWaylandError(lines, log)
    }

    /**
     * Task 5 proof 3: retire() after client close must destroy locally and
     * immediately (no impossible release wait, no marshal on the disconnected
     * proxy); the following close() must be an idempotent no-op.
     */
    @Test
    fun retireAfterClientCloseDestroysLocallyOnly() {
        val log = runProbe("retire-after-client-close")
        val lines = Files.readString(log).lines()
        val ids = wireBufferIdsBefore(lines, "buffer-a-created")
        val clientClose = phaseIndex(lines, "client-close")
        val clientClosed = phaseIndex(lines, "client-closed")
        val before = phaseIndex(lines, "retire-after-close-before")
        val after = phaseIndex(lines, "retire-after-close-after")
        assertTrue(
            clientClose >= 0 && clientClosed > clientClose && before > clientClosed && after > before,
            "expected marker chain PHASE client-close < PHASE client-closed < PHASE retire-after-close-before" +
                " < PHASE retire-after-close-after but got positions ($clientClose, $clientClosed, $before, $after);" +
                " log=$log\n${lines.joinToString("\n")}",
        )
        val bufferDestroys = matchingIndices(lines, bufferDestroyPatternFor(ids.bufferId))
        val poolDestroys = matchingIndices(lines, poolDestroyPatternFor(ids.poolId))
        assertEquals(
            0,
            bufferDestroys.count { index -> index > clientClose },
            "no wl_buffer@${ids.bufferId}.destroy may be marshaled after client close: retire() must destroy" +
                " locally without touching the disconnected proxy and close() must be an idempotent no-op;" +
                " log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(
            0,
            poolDestroys.count { index -> index > clientClose },
            "no wl_shm_pool@${ids.poolId}.destroy may be marshaled after client close; log=$log\n${lines.joinToString("\n")}",
        )
        assertEquals(0, bufferDestroys.size, "no wl_buffer@${ids.bufferId} destroy anywhere in the log; log=$log\n${lines.joinToString("\n")}")
        assertEquals(0, poolDestroys.size, "no wl_shm_pool@${ids.poolId} destroy anywhere in the log; log=$log\n${lines.joinToString("\n")}")
        assertNoWaylandError(lines, log)
    }
}
