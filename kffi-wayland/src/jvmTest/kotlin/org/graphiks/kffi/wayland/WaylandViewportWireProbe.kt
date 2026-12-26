package org.graphiks.kffi.wayland

import org.graphiks.kffi.wayland.managed.WaylandClient
import org.graphiks.kffi.wayland.managed.WaylandWindowingException
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicReference

/** Child-process driver whose libwayland wire log is checked by the integration suite. */
public object WaylandViewportWireProbe {

    private fun phase(name: String) {
        System.out.println("PHASE $name")
        System.out.flush()
    }

    @JvmStatic
    public fun main(args: Array<String>) {
        require(args.size == 1) { "expected one argument: the wire sequence name" }
        when (args[0]) {
            "lifecycle" -> lifecycle()
            "duplicate" -> duplicate()
            "guards" -> guards()
            "client-close" -> clientClose()
            "close-race" -> closeRace()
            else -> throw IllegalArgumentException("unknown wire sequence name: ${args[0]}")
        }
    }

    private fun lifecycle() {
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        try {
            val surface = client.createSurface()
            val viewport = requireNotNull(client.createViewport(surface)) {
                "the compositor advertises no wp_viewporter"
            }
            phase("created")
            viewport.setDestination(320, 240)
            phase("destination-set")
            surface.commit()
            phase("committed")
            viewport.unsetDestination()
            phase("destination-unset")
            surface.commit()
            phase("recommitted")
            check(client.roundtrip())
            viewport.close()
            phase("viewport-closed")
            surface.close()
            phase("surface-closed")
            client.close()
            phase("client-closed")
        } finally {
            runCatching { client.close() }
        }
    }

    private fun duplicate() {
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        try {
            val surface = client.createSurface()
            val first = requireNotNull(client.createViewport(surface))
            val thrown = try {
                client.createViewport(surface)
                null
            } catch (throwable: Throwable) {
                throwable
            }
            check(thrown is WaylandWindowingException) { "duplicate creation must fail locally, got $thrown" }
            phase("duplicate-rejected")
            check(client.roundtrip()) { "the local duplicate failure must not break the connection" }
            check(!client.hasError()) { "the local duplicate failure must not raise a display error" }
            first.close()
            val second = requireNotNull(client.createViewport(surface)) {
                "creation after close must be permitted"
            }
            phase("recreated")
            second.close()
            surface.close()
            client.close()
            phase("client-closed")
        } finally {
            runCatching { client.close() }
        }
    }

    private fun guards() {
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        try {
            val surface = client.createSurface()
            val viewport = requireNotNull(client.createViewport(surface))
            viewport.close()
            viewport.close()
            val thrownSet = try {
                viewport.setDestination(320, 240)
                null
            } catch (throwable: Throwable) {
                throwable
            }
            check(thrownSet is WaylandWindowingException) {
                "setDestination after close must fail locally, got $thrownSet"
            }
            val thrownUnset = try {
                viewport.unsetDestination()
                null
            } catch (throwable: Throwable) {
                throwable
            }
            check(thrownUnset is WaylandWindowingException) {
                "unsetDestination after close must fail locally, got $thrownUnset"
            }
            phase("guards-ok")
            check(client.roundtrip())
            check(!client.hasError())
            surface.close()
            client.close()
            phase("client-closed")
        } finally {
            runCatching { client.close() }
        }
    }

    private fun clientClose() {
        // Deliberately performs no native cleanup after WaylandClient.close():
        // process exit is the final cleanup, so the wire evidence stays
        // specific to the viewport objects.
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        val surface = client.createSurface()
        val viewport = requireNotNull(client.createViewport(surface))
        viewport.setDestination(320, 240)
        surface.commit()
        check(client.roundtrip())
        phase("client-close")
        client.close()
        phase("client-closed")
        phase("viewport-close")
        viewport.close()
        phase("viewport-closed")
    }

    private fun closeRace() {
        // Exercises the concurrent-close window: a creator thread calls
        // createViewport repeatedly while the main thread closes the first
        // viewport. The assertions are invariants that hold under every
        // interleaving; hitting the mid-close window itself is probabilistic
        // and is not claimed as deterministic coverage.
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        try {
            val surface = client.createSurface()
            val first = requireNotNull(client.createViewport(surface))
            phase("created")
            val successes = AtomicInteger(0)
            val refusals = AtomicInteger(0)
            val unexpected = AtomicReference<Throwable?>(null)
            val creator = Thread {
                repeat(64) {
                    try {
                        client.createViewport(surface)
                        successes.incrementAndGet()
                    } catch (throwable: WaylandWindowingException) {
                        refusals.incrementAndGet()
                    } catch (throwable: Throwable) {
                        unexpected.compareAndSet(null, throwable)
                    }
                }
            }
            creator.start()
            first.close()
            creator.join()
            check(unexpected.get() == null) { "unexpected failure: ${unexpected.get()}" }
            phase("race-done")
            println("RACE successes=${successes.get()} refusals=${refusals.get()}")
            check(client.roundtrip()) { "the connection must stay healthy after the race" }
            check(!client.hasError()) { "no display error may be raised during the race" }
            surface.close()
            client.close()
            phase("client-closed")
        } finally {
            runCatching { client.close() }
        }
    }
}
