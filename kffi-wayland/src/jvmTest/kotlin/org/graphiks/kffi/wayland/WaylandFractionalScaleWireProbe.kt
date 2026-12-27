package org.graphiks.kffi.wayland

import org.graphiks.kffi.wayland.managed.WaylandClient
import org.graphiks.kffi.wayland.managed.WaylandWindowingException

/** Child-process driver whose libwayland wire log is asserted by the integration suite. */
public object WaylandFractionalScaleWireProbe {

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
            else -> throw IllegalArgumentException("unknown wire sequence name: ${args[0]}")
        }
    }

    private fun lifecycle() {
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        try {
            val surface = client.createSurface()
            val scale = requireNotNull(client.createFractionalScale(surface)) {
                "the compositor advertises no wp_fractional_scale_manager_v1"
            }
            scale.addPreferredScaleListener(onScale = { })
            check(client.roundtrip())
            phase("created")
            scale.close()
            phase("scale-closed")
            surface.close()
            phase("surface-closed")
            phase("client-close")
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
            val first = requireNotNull(client.createFractionalScale(surface))
            val thrown = try {
                client.createFractionalScale(surface)
                null
            } catch (throwable: Throwable) {
                throwable
            }
            check(thrown is WaylandWindowingException) { "duplicate creation must fail locally, got $thrown" }
            phase("duplicate-rejected")
            check(client.roundtrip()) { "the local duplicate failure must not break the connection" }
            check(!client.hasError()) { "the local duplicate failure must not raise a display error" }
            first.close()
            val second = requireNotNull(client.createFractionalScale(surface)) {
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
            val scale = requireNotNull(client.createFractionalScale(surface))
            scale.close()
            scale.close()
            val thrown = try {
                scale.addPreferredScaleListener(onScale = { })
                null
            } catch (throwable: Throwable) {
                throwable
            }
            check(thrown is WaylandWindowingException) {
                "listener registration after close must fail locally, got $thrown"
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
        // specific to the fractional-scale objects.
        val client = requireNotNull(WaylandClient.connect()) { "cannot connect to the test compositor" }
        val surface = client.createSurface()
        val scale = requireNotNull(client.createFractionalScale(surface))
        scale.addPreferredScaleListener(onScale = { })
        check(client.roundtrip())
        phase("client-close")
        client.close()
        phase("client-closed")
        phase("scale-close")
        scale.close()
        phase("scale-closed")
    }
}
