package org.graphiks.kffi.wayland.managed

import java.lang.foreign.Arena
import java.lang.foreign.FunctionDescriptor
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.util.concurrent.atomic.AtomicBoolean
import org.graphiks.kffi.wayland.WP_FRACTIONAL_SCALE_DESTROY

/**
 * Managed `wp_fractional_scale_v1`: the compositor's preferred scale for one
 * [WaylandSurface], delivered as exact 120ths numerators. Exactly one native
 * listener is installed per proxy and fanned out to every revocable consumer;
 * consumer exceptions are routed to their `onFailure`, never across the
 * native upcall. A zero numerator is invalid and is reported through
 * `onFailure` for each active consumer. Close the fractional scale before its
 * surface, and the surface before the client; after the client is closed,
 * [close] cleans up locally without marshaling on the disconnected proxy.
 */
public class WaylandFractionalScale internal constructor(
    private val client: WaylandClient,
    private val surface: WaylandSurface,
    private val arena: Arena,
    internal val proxy: MemorySegment,
    private val lock: Any,
) : AutoCloseable {

    private val closed = AtomicBoolean(false)
    private val nativeInstalled = AtomicBoolean(false)
    private val consumers = ArrayList<ScaleConsumer>()

    /**
     * Registers a revocable preferred-scale consumer. The single native
     * dispatcher is installed at the first registration and fanned out to
     * every consumer. Throws [WaylandWindowingException] once this object or its
     * client is closed, before anything is installed.
     */
    public fun addPreferredScaleListener(
        onScale: (WaylandScaleFactor) -> Unit,
        onFailure: (Throwable) -> Unit = {},
    ): WaylandSurfaceListener {
        val revoked = AtomicBoolean(false)
        val listener = WaylandSurfaceListener(revoked)
        synchronized(lock) {
            if (closed.get() || client.managedClosed()) {
                throw WaylandWindowingException("fractional scale is closed, or its client is closed")
            }
            if (nativeInstalled.compareAndSet(false, true)) {
                installNativeDispatcher()
            }
            consumers.add(ScaleConsumer(onScale, onFailure, revoked))
        }
        return listener
    }

    private class ScaleConsumer(
        val onScale: (WaylandScaleFactor) -> Unit,
        val onFailure: (Throwable) -> Unit,
        val revoked: AtomicBoolean,
    )

    private fun snapshotConsumers(): List<ScaleConsumer> = synchronized(lock) {
        consumers.filter { !it.revoked.get() }
    }

    private fun installNativeDispatcher() {
        val dispatcher = object : Any() {
            fun preferredScaleUpcall(
                @Suppress("UNUSED_PARAMETER") data: MemorySegment,
                @Suppress("UNUSED_PARAMETER") fractionalScale: MemorySegment,
                numerator: Int,
            ) {
                // the wire uint is carried as a signed Int; toUInt recovers
                // the exact 32-bit numerator
                val decoded = decodePreferredScale(numerator.toUInt())
                if (decoded == null) {
                    snapshotConsumers().forEach { consumer ->
                        runCatching {
                            consumer.onFailure(
                                WaylandWindowingException("compositor sent a zero preferred scale numerator"),
                            )
                        }
                    }
                    return
                }
                snapshotConsumers().forEach { consumer ->
                    // re-checked outside the lock so a revocation that won the
                    // race still quiesces this consumer before its callback runs
                    if (consumer.revoked.get()) {
                        return@forEach
                    }
                    try {
                        consumer.onScale(decoded)
                    } catch (throwable: Throwable) {
                        runCatching { consumer.onFailure(throwable) }
                    }
                }
            }
        }
        val stub = WindowingFactory.upcallStub(
            dispatcher,
            "preferredScaleUpcall",
            FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT),
            arena,
        )
        WindowingFactory.installListener(proxy, arrayOf(stub), arena)
    }

    /**
     * Idempotent close: revokes every consumer, untracks this object, and
     * marshals `wp_fractional_scale_v1.destroy` while the client still allows
     * native destruction. After the client is closed the disconnect has
     * reclaimed the proxy, so cleanup stays local and nothing is marshaled
     * on it.
     */
    override fun close() {
        if (!closed.compareAndSet(false, true)) {
            return
        }
        synchronized(lock) {
            consumers.forEach { consumer -> consumer.revoked.set(true) }
            client.untrackFractionalScale(surface, this)
            if (client.nativeDestroyAllowed) {
                WaylandProxyLifecycle.destroy(proxy, WP_FRACTIONAL_SCALE_DESTROY)
            }
        }
    }
}
