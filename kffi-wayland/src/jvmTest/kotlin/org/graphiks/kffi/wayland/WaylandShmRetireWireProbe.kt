package org.graphiks.kffi.wayland

import java.lang.foreign.ValueLayout
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.Collections
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicReference
import org.graphiks.kffi.wayland.managed.WaylandClient
import org.graphiks.kffi.wayland.managed.WaylandShmBuffer
import org.graphiks.kffi.wayland.managed.WaylandSurface
import org.graphiks.kffi.wayland.managed.WaylandToplevel
import org.graphiks.kffi.wayland.managed.WaylandXdgSurface

/**
 * Child-process driver whose libwayland wire log is asserted by
 * [WaylandShmRetireIntegrationTest]. The parent passes the scenario name and
 * the absolute log path, starts this main with `WAYLAND_DEBUG=1` and
 * `redirectErrorStream(true)`, so native wire lines and flushed `PHASE`
 * markers share one ordered file. Objects are closed in reverse ownership
 * order in `finally`, and no consumer exception crosses the native boundary.
 */
public object WaylandShmRetireWireProbe {

    private fun phase(name: String) {
        System.out.println("PHASE $name")
        System.out.flush()
    }

    @JvmStatic
    public fun main(args: Array<String>) {
        require(args.size == 2) { "usage: <scenario> <absolute log path>" }
        val logPath = Paths.get(args[1])
        require(logPath.isAbsolute) { "log path must be absolute: ${args[1]}" }
        when (args[0]) {
            "never-attached" -> neverAttached()
            "pending-retire" -> pendingRetire(logPath)
            "release-before-retire" -> releaseBeforeRetire(logPath)
            "reattach-cycle" -> reattachCycle(logPath)
            "force-close" -> forceClose(logPath)
            "close-then-retire" -> closeThenRetire()
            "guards" -> guards(logPath)
            "two-listeners" -> twoListeners(logPath)
            "consumer-exception" -> consumerException(logPath)
            "client-close-pending" -> clientClosePending(logPath)
            "active-close-after-client-close" -> activeCloseAfterClientClose(logPath)
            "retire-after-client-close" -> retireAfterClientClose(logPath)
            else -> throw IllegalArgumentException("unknown scenario: ${args[0]}")
        }
    }

    private fun neverAttached() {
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        try {
            val buffer = client.createShmBuffer(16, 16)
            phase("before-retire")
            buffer.retire()
            phase("after-retire")
        } finally {
            runCatching { client.close() }
        }
    }

    private fun pendingRetire(logPath: Path) {
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        var surface: WaylandSurface? = null
        var xdg: WaylandXdgSurface? = null
        var toplevel: WaylandToplevel? = null
        var replacement: WaylandShmBuffer? = null
        try {
            val createdSurface = client.createSurface()
            surface = createdSurface
            val createdXdg = client.createXdgSurface(createdSurface)
            xdg = createdXdg
            val createdToplevel = client.createToplevel(createdXdg)
            toplevel = createdToplevel
            client.roundtrip()
            createdToplevel.setTitle("kffi-shm-retire")
            client.roundtrip()
            createdToplevel.setAppId("org.graphiks.kffi.test.retire")
            client.roundtrip()
            val configureSerials = Collections.synchronizedList(ArrayList<Int>())
            createdToplevel.addEventsListener(onConfigure = { _, _, _ -> }, onClose = {}, onFailure = {})
            createdXdg.addConfigureListener(
                onConfigure = { serial -> configureSerials.add(serial) },
                onFailure = {},
            )
            createdSurface.commit()
            val configureDeadline = System.nanoTime() + 10_000_000_000L
            while (configureSerials.isEmpty() && System.nanoTime() < configureDeadline) {
                client.roundtrip()
                Thread.sleep(25)
            }
            check(configureSerials.isNotEmpty()) { "surface never configured" }
            val buffer = client.createShmBuffer(64, 64)
            // Pre-created before the retired attach so that no buffer creation,
            // bindGlobal roundtrip, or other pump occurs between retire and the
            // replacement attach below.
            val createdReplacement = client.createShmBuffer(64, 64)
            replacement = createdReplacement
            val releaseCount = AtomicInteger(0)
            buffer.addReleaseListener(onRelease = { releaseCount.incrementAndGet() })
            val pixels = buffer.content()
            for (index in 0 until 64 * 64) {
                pixels.set(ValueLayout.JAVA_INT, index.toLong() * 4, 0xFF3366AA.toInt())
            }
            createdXdg.ackConfigure(configureSerials.last())
            createdSurface.attachAndCommit(buffer)
            buffer.retire()
            phase("retire-pending")
            // Replacement-buffer release trigger: attaching the pre-created
            // different buffer to the same surface makes the compositor
            // release the retired one.
            createdSurface.attachAndCommit(createdReplacement)
            client.flush()
            phase("replacement-attached")
            // The consumer callback is deliberately NOT the wait oracle:
            // retire must revoke it, so the wire log itself is the oracle.
            val releasePattern = Regex("wl_buffer@\\d+\\.release")
            val releaseDeadline = System.nanoTime() + 10_000_000_000L
            var releaseSeen = logMatches(logPath, releasePattern)
            while (!releaseSeen && System.nanoTime() < releaseDeadline) {
                client.roundtrip()
                releaseSeen = logMatches(logPath, releasePattern)
                if (!releaseSeen) {
                    Thread.sleep(25)
                }
            }
            if (releaseSeen) {
                phase("release-observed")
            } else {
                phase("release-deadline")
            }
            System.err.println("probe: release consumer invocations=${releaseCount.get()}")
            check(!client.hasError()) { "client observed a Wayland error" }
        } finally {
            phase("cleanup")
            try {
                replacement?.close()
            } catch (_: Throwable) {
            }
            try {
                toplevel?.close()
            } catch (_: Throwable) {
            }
            try {
                xdg?.close()
            } catch (_: Throwable) {
            }
            try {
                surface?.close()
            } catch (_: Throwable) {
            }
            try {
                client.close()
            } catch (_: Throwable) {
            }
        }
    }

    private fun logMatches(logPath: Path, pattern: Regex): Boolean =
        Files.exists(logPath) && pattern.containsMatchIn(Files.readString(logPath))
}

// ---------------------------------------------------------------------------
// Task 4 scenarios and helpers. The Task 2/3 scenarios above are unchanged;
// everything below only serves the new Task 4 proofs. All release waits are
// ID-specific: the buffer under test is identified by its actual
// `wl_buffer@<id>` parsed from the wire log, because the replacement buffer
// can be released too.
// ---------------------------------------------------------------------------

private fun probePhase(name: String) {
    System.out.println("PHASE $name")
    System.out.flush()
}

private fun fillPixels(buffer: WaylandShmBuffer, argb: Int) {
    val pixels = buffer.content()
    for (index in 0 until buffer.width * buffer.height) {
        pixels.set(ValueLayout.JAVA_INT, index.toLong() * 4, argb)
    }
}

/** Runs [block] and requires the buffer guard's IllegalStateException; anything else fails the child. */
private fun expectGuardISE(label: String, block: () -> Unit) {
    val thrown = try {
        block()
        null
    } catch (throwable: Throwable) {
        throwable
    }
    check(thrown is IllegalStateException) { "$label: expected IllegalStateException, got $thrown" }
    check(thrown.message?.contains("retired") == true) { "$label: unexpected guard message: ${thrown.message}" }
}

/**
 * Handshake/pump/cleanup helper for the Task 4 scenarios. `PHASE cleanup` is
 * always the first finally marker so the parent evaluates destroy counts only
 * in the pre-cleanup scope.
 */
private class Session(val logPath: Path) {

    val client: WaylandClient = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
    private var surfaceRef: WaylandSurface? = null
    private var xdgRef: WaylandXdgSurface? = null
    private var toplevelRef: WaylandToplevel? = null
    private val buffers = ArrayList<WaylandShmBuffer>()

    val surface: WaylandSurface
        get() = requireNotNull(surfaceRef) { "openConfiguredSurface must run first" }

    fun openConfiguredSurface() {
        val createdSurface = client.createSurface()
        surfaceRef = createdSurface
        val createdXdg = client.createXdgSurface(createdSurface)
        xdgRef = createdXdg
        val createdToplevel = client.createToplevel(createdXdg)
        toplevelRef = createdToplevel
        client.roundtrip()
        createdToplevel.setTitle("kffi-shm-retire")
        client.roundtrip()
        createdToplevel.setAppId("org.graphiks.kffi.test.retire")
        client.roundtrip()
        val configureSerials = Collections.synchronizedList(ArrayList<Int>())
        createdToplevel.addEventsListener(onConfigure = { _, _, _ -> }, onClose = {}, onFailure = {})
        createdXdg.addConfigureListener(
            onConfigure = { serial -> configureSerials.add(serial) },
            onFailure = {},
        )
        createdSurface.commit()
        val configureDeadline = System.nanoTime() + 10_000_000_000L
        while (configureSerials.isEmpty() && System.nanoTime() < configureDeadline) {
            client.roundtrip()
            Thread.sleep(25)
        }
        check(configureSerials.isNotEmpty()) { "surface never configured" }
        createdXdg.ackConfigure(configureSerials.last())
    }

    fun createBuffer(width: Int, height: Int, marker: String): WaylandShmBuffer {
        val buffer = client.createShmBuffer(width, height)
        buffers.add(buffer)
        probePhase(marker)
        return buffer
    }

    /** Actual `wl_buffer@<id>` of the buffer created before [marker], parsed from the wire log. */
    fun wireBufferId(marker: String): Int {
        val createPattern = Regex("wl_shm_pool@\\d+\\.create_buffer\\(new id wl_buffer@(\\d+)")
        val lines = Files.readString(logPath).lines()
        val markerIndex = lines.indexOfFirst { line -> line.trim() == "PHASE $marker" }
        check(markerIndex >= 0) { "PHASE $marker missing from the wire log" }
        for (index in markerIndex - 1 downTo 0) {
            val match = createPattern.find(lines[index])
            if (match != null) {
                return match.groupValues[1].toInt()
            }
        }
        throw AssertionError("no create_buffer line before PHASE $marker")
    }

    /** Pumps bounded roundtrips until the wire log shows [target] releases of `wl_buffer@[bufferId]`. */
    fun pumpUntilReleases(bufferId: Int, target: Int): Boolean {
        val releasePattern = Regex("wl_buffer@$bufferId\\.release\\(\\)")
        val deadline = System.nanoTime() + 10_000_000_000L
        var count = countLogMatches(releasePattern)
        while (count < target && System.nanoTime() < deadline) {
            client.roundtrip()
            count = countLogMatches(releasePattern)
            if (count < target) {
                Thread.sleep(25)
            }
        }
        return count >= target
    }

    private fun countLogMatches(pattern: Regex): Int =
        if (Files.exists(logPath)) pattern.findAll(Files.readString(logPath)).count() else 0

    fun cleanup() {
        probePhase("cleanup")
        for (buffer in buffers.asReversed()) {
            try {
                buffer.close()
            } catch (_: Throwable) {
            }
        }
        try {
            toplevelRef?.close()
        } catch (_: Throwable) {
        }
        try {
            xdgRef?.close()
        } catch (_: Throwable) {
        }
        try {
            surfaceRef?.close()
        } catch (_: Throwable) {
        }
        try {
            client.close()
        } catch (_: Throwable) {
        }
    }
}

/**
 * Proof 1: attach A, attach the pre-created replacement B to trigger A's real
 * release while A is NOT retired, wait for that A-ID release on the wire, then
 * retire. A is already released, so retire() must destroy immediately.
 *
 * Marker note: libwayland logs outgoing requests at marshal time, so the
 * destroys that retire() marshals synchronously land inside the call. The
 * retire marker (`PHASE retiring`) is therefore printed immediately before the
 * call so the required wire order release < pre-retire marker < retire marker
 * < destroys holds; `PHASE retired` after the call brackets the destroys inside
 * retire(), which is the immediacy evidence.
 */
private fun releaseBeforeRetire(logPath: Path) {
    val session = Session(logPath)
    try {
        session.openConfiguredSurface()
        val bufferA = session.createBuffer(64, 64, "buffer-a-created")
        val bufferB = session.createBuffer(64, 64, "buffer-b-created")
        val releaseCount = AtomicInteger(0)
        bufferA.addReleaseListener(onRelease = { releaseCount.incrementAndGet() })
        fillPixels(bufferA, 0xFF3366AA.toInt())
        session.surface.attachAndCommit(bufferA)
        // Pre-created replacement attach is the real release trigger; A is not retired.
        session.surface.attachAndCommit(bufferB)
        session.client.flush()
        probePhase("replacement-attached")
        val bufferAId = session.wireBufferId("buffer-a-created")
        val observed = session.pumpUntilReleases(bufferAId, 1)
        probePhase(if (observed) "released" else "release-deadline")
        probePhase("retiring")
        bufferA.retire()
        probePhase("retired")
        session.client.flush()
        System.err.println("probe: release consumer invocations=${releaseCount.get()}")
        check(!session.client.hasError()) { "client observed a Wayland error" }
    } finally {
        session.cleanup()
    }
}

/**
 * Proof 2: after A's first normal release, content() stays usable (pixel
 * write), re-attaching A resets the release cycle, retire() before the second
 * release stays pending, and the second real release (triggered by re-attaching
 * B) destroys A exactly once.
 */
private fun reattachCycle(logPath: Path) {
    val session = Session(logPath)
    try {
        session.openConfiguredSurface()
        val bufferA = session.createBuffer(64, 64, "buffer-a-created")
        val bufferB = session.createBuffer(64, 64, "buffer-b-created")
        val releaseCount = AtomicInteger(0)
        bufferA.addReleaseListener(onRelease = { releaseCount.incrementAndGet() })
        fillPixels(bufferA, 0xFF3366AA.toInt())
        session.surface.attachAndCommit(bufferA)
        session.surface.attachAndCommit(bufferB)
        session.client.flush()
        probePhase("first-trigger-attached")
        val bufferAId = session.wireBufferId("buffer-a-created")
        val firstObserved = session.pumpUntilReleases(bufferAId, 1)
        probePhase(if (firstObserved) "first-release-observed" else "release-deadline")
        // content() must remain usable after the normal, non-retired release.
        bufferA.content().set(ValueLayout.JAVA_INT, 0L, 0xFF123456.toInt())
        probePhase("content-after-release")
        // Re-attaching resets released for a new cycle.
        session.surface.attachAndCommit(bufferA)
        probePhase("reattached")
        // Retire before the second release: the retirement stays pending.
        bufferA.retire()
        probePhase("retire-second")
        session.surface.attachAndCommit(bufferB)
        session.client.flush()
        probePhase("second-trigger-attached")
        val secondObserved = session.pumpUntilReleases(bufferAId, 2)
        probePhase(if (secondObserved) "second-release-observed" else "release-deadline")
        System.err.println("probe: consumer invocations=${releaseCount.get()}")
        check(!session.client.hasError()) { "client observed a Wayland error" }
    } finally {
        session.cleanup()
    }
}

/** Proof 3a: a pending retire is forced by close(); repeated close/retire calls are no-ops. */
private fun forceClose(logPath: Path) {
    val session = Session(logPath)
    try {
        session.openConfiguredSurface()
        val bufferA = session.createBuffer(64, 64, "buffer-a-created")
        fillPixels(bufferA, 0xFF3366AA.toInt())
        session.surface.attachAndCommit(bufferA)
        session.client.flush()
        bufferA.retire()
        bufferA.retire()
        probePhase("force-close")
        bufferA.close()
        bufferA.close()
        bufferA.retire()
        probePhase("forced")
        check(!session.client.hasError()) { "client observed a Wayland error" }
    } finally {
        session.cleanup()
    }
}

/** Proof 3b: a never-attached buffer closed, then retired and closed again, destroys exactly once. */
private fun closeThenRetire() {
    val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
    try {
        val bufferA = client.createShmBuffer(16, 16)
        probePhase("buffer-a-created")
        probePhase("before-close")
        bufferA.close()
        bufferA.retire()
        bufferA.close()
        probePhase("after-close")
        check(!client.hasError()) { "client observed a Wayland error" }
    } finally {
        probePhase("cleanup")
        try {
            client.close()
        } catch (_: Throwable) {
        }
    }
}

/**
 * Proof 4: after a pending retire and again after a forced close, content(),
 * addReleaseListener() and attachAndCommit() must each throw
 * IllegalStateException before marshaling anything.
 */
private fun guards(logPath: Path) {
    val session = Session(logPath)
    try {
        session.openConfiguredSurface()
        val bufferA = session.createBuffer(64, 64, "buffer-a-created")
        fillPixels(bufferA, 0xFF3366AA.toInt())
        session.surface.attachAndCommit(bufferA)
        session.client.flush()
        bufferA.retire()
        probePhase("retire-pending")
        expectGuardISE("content-pending") { bufferA.content() }
        expectGuardISE("addReleaseListener-pending") { bufferA.addReleaseListener(onRelease = {}) }
        expectGuardISE("attachAndCommit-pending") { session.surface.attachAndCommit(bufferA) }
        probePhase("guards-pending-ok")
        bufferA.close()
        expectGuardISE("content-closed") { bufferA.content() }
        expectGuardISE("addReleaseListener-closed") { bufferA.addReleaseListener(onRelease = {}) }
        expectGuardISE("attachAndCommit-closed") { session.surface.attachAndCommit(bufferA) }
        probePhase("guards-closed-ok")
        check(!session.client.hasError()) { "client observed a Wayland error" }
    } finally {
        session.cleanup()
    }
}

/**
 * Proof 5a: two active consumers both observe the first real release exactly
 * once; after revoking the first and re-attaching A, the second real release
 * advances only the surviving consumer.
 */
private fun twoListeners(logPath: Path) {
    val session = Session(logPath)
    try {
        session.openConfiguredSurface()
        val bufferA = session.createBuffer(64, 64, "buffer-a-created")
        val bufferB = session.createBuffer(64, 64, "buffer-b-created")
        val firstCount = AtomicInteger(0)
        val secondCount = AtomicInteger(0)
        val firstListener = bufferA.addReleaseListener(onRelease = { firstCount.incrementAndGet() })
        bufferA.addReleaseListener(onRelease = { secondCount.incrementAndGet() })
        fillPixels(bufferA, 0xFF3366AA.toInt())
        session.surface.attachAndCommit(bufferA)
        session.surface.attachAndCommit(bufferB)
        session.client.flush()
        probePhase("first-trigger-attached")
        val bufferAId = session.wireBufferId("buffer-a-created")
        val firstObserved = session.pumpUntilReleases(bufferAId, 1)
        probePhase(if (firstObserved) "first-release-observed" else "release-deadline")
        System.err.println("probe: first-release counts first=${firstCount.get()} second=${secondCount.get()}")
        check(firstCount.get() == 1 && secondCount.get() == 1) {
            "both active consumers must run exactly once for the first real release"
        }
        firstListener.revoke()
        probePhase("consumer1-revoked")
        session.surface.attachAndCommit(bufferA)
        probePhase("reattached")
        session.surface.attachAndCommit(bufferB)
        session.client.flush()
        probePhase("second-trigger-attached")
        val secondObserved = session.pumpUntilReleases(bufferAId, 2)
        probePhase(if (secondObserved) "second-release-observed" else "release-deadline")
        System.err.println("probe: second-release counts first=${firstCount.get()} second=${secondCount.get()}")
        check(firstCount.get() == 1 && secondCount.get() == 2) {
            "the revoked consumer must stay at one while the active consumer advances to two"
        }
        probePhase("listeners-ok")
        check(!session.client.hasError()) { "client observed a Wayland error" }
    } finally {
        session.cleanup()
    }
}

/**
 * Proof 5b: a throwing consumer registered before a normal consumer routes the
 * very same throwable to its onFailure; the later normal consumer still runs
 * and nothing crosses the native boundary.
 */
private fun consumerException(logPath: Path) {
    val session = Session(logPath)
    try {
        session.openConfiguredSurface()
        val bufferA = session.createBuffer(64, 64, "buffer-a-created")
        val bufferB = session.createBuffer(64, 64, "buffer-b-created")
        val known = IllegalArgumentException("known-consumer-failure")
        val throwingCount = AtomicInteger(0)
        val normalCount = AtomicInteger(0)
        val captured = AtomicReference<Throwable?>(null)
        // The throwing consumer is registered BEFORE the normal consumer.
        bufferA.addReleaseListener(
            onRelease = {
                throwingCount.incrementAndGet()
                throw known
            },
            onFailure = { throwable -> captured.set(throwable) },
        )
        bufferA.addReleaseListener(onRelease = { normalCount.incrementAndGet() })
        fillPixels(bufferA, 0xFF3366AA.toInt())
        session.surface.attachAndCommit(bufferA)
        session.surface.attachAndCommit(bufferB)
        session.client.flush()
        probePhase("trigger-attached")
        val bufferAId = session.wireBufferId("buffer-a-created")
        val observed = session.pumpUntilReleases(bufferAId, 1)
        probePhase(if (observed) "release-observed" else "release-deadline")
        val sameThrowable = captured.get() === known
        System.err.println(
            "probe: exception-isolation same=$sameThrowable throwing=${throwingCount.get()} normal=${normalCount.get()}",
        )
        check(sameThrowable) { "onFailure must receive the very throwable the consumer threw" }
        check(throwingCount.get() == 1) { "the throwing consumer must run exactly once" }
        check(normalCount.get() == 1) { "the later normal consumer must still receive the release" }
        probePhase("exception-isolated")
        check(!session.client.hasError()) { "client observed a Wayland error" }
    } finally {
        session.cleanup()
    }
}

// ---------------------------------------------------------------------------
// Task 5 scenarios: client-owned pending retirement and disconnect safety.
// Unlike the Task 2-4 scenarios, these three deliberately perform NO native
// cleanup after WaylandClient.close() — process exit is the final cleanup — so
// the wire evidence stays specific to buffer A and a baseline failure remains
// a clean parent assertion failure instead of turning into an unrelated
// disconnected-proxy harness crash. PHASE cleanup is therefore not used here.
// ---------------------------------------------------------------------------

/**
 * Proof 1: attach A, retire while its release is still pending, then close the
 * client. The client owns pending retired buffers, so A's buffer/pool
 * destructors must be marshaled inside WaylandClient.close(), strictly between
 * PHASE client-close and PHASE client-closed, with no release involved. No
 * native facade is closed after the client close in this scenario.
 */
private fun clientClosePending(logPath: Path) {
    val session = Session(logPath)
    session.openConfiguredSurface()
    val bufferA = session.createBuffer(64, 64, "buffer-a-created")
    fillPixels(bufferA, 0xFF3366AA.toInt())
    session.surface.attachAndCommit(bufferA)
    session.client.flush()
    bufferA.retire()
    probePhase("client-close")
    session.client.close()
    probePhase("client-closed")
    check(!session.client.hasError()) { "client observed a Wayland error" }
}

/**
 * Proof 2: an active, non-retired buffer is not owned by the client. Client
 * close must not destroy it, and A.close() after the disconnect must clean up
 * locally without marshaling on the disconnected proxy: no A buffer/pool
 * destroy may appear between PHASE buffer-close and PHASE buffer-closed, nor
 * anywhere else in the log. No unrelated native cleanup follows the disconnect.
 */
private fun activeCloseAfterClientClose(logPath: Path) {
    val session = Session(logPath)
    session.openConfiguredSurface()
    val bufferA = session.createBuffer(64, 64, "buffer-a-created")
    fillPixels(bufferA, 0xFF3366AA.toInt())
    session.surface.attachAndCommit(bufferA)
    session.client.flush()
    probePhase("client-close")
    session.client.close()
    probePhase("client-closed")
    probePhase("buffer-close")
    bufferA.close()
    probePhase("buffer-closed")
    check(!session.client.hasError()) { "client observed a Wayland error" }
}

/**
 * Proof 3: retire() after client close must destroy locally and immediately
 * instead of waiting for a release that can never arrive, and must not marshal
 * on the disconnected proxy; the following close() exercises idempotence and
 * must be a no-op. No A buffer/pool destroy may appear anywhere after
 * PHASE client-close.
 */
private fun retireAfterClientClose(logPath: Path) {
    val session = Session(logPath)
    session.openConfiguredSurface()
    val bufferA = session.createBuffer(64, 64, "buffer-a-created")
    fillPixels(bufferA, 0xFF3366AA.toInt())
    session.surface.attachAndCommit(bufferA)
    session.client.flush()
    probePhase("client-close")
    session.client.close()
    probePhase("client-closed")
    probePhase("retire-after-close-before")
    bufferA.retire()
    bufferA.close()
    probePhase("retire-after-close-after")
    check(!session.client.hasError()) { "client observed a Wayland error" }
}
