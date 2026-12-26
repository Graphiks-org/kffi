package org.graphiks.kffi.wayland.managed

import java.lang.foreign.MemorySegment
import java.util.concurrent.atomic.AtomicBoolean
import org.graphiks.kffi.wayland.WP_VIEWPORT_DESTROY
import org.graphiks.kffi.wayland.WP_VIEWPORT_SET_DESTINATION
import org.graphiks.kffi.wayland.wlProxyMarshalFlagsTwoInt

/**
 * The user-visible warning text used when the compositor does not advertise
 * `wp_viewporter`: surface viewports are unavailable on that connection.
 * Emitted at most once per client by the cached manager resolution.
 */
internal const val VIEWPORTER_UNAVAILABLE_MESSAGE: String =
    "kffi: wp_viewporter is not advertised; surface viewports are unavailable"

/**
 * The viewport destination contract: two strictly positive logical dimensions.
 * Any other pair — including the `(-1, -1)` unset form, which is reachable
 * only through `unsetDestination()` — fails locally with
 * [IllegalArgumentException] before any wire request, so the compositor's
 * `bad_value` protocol error never fires.
 */
internal fun requirePositiveDestination(width: Int, height: Int) {
    require(width > 0 && height > 0) {
        "viewport destination must be two positive logical dimensions, got ${width}x$height"
    }
}

/**
 * Managed `wp_viewport` (viewporter v1): the logical destination size of one
 * [WaylandSurface]. [setDestination] scales the presented buffer to the given
 * logical size; [unsetDestination] restores buffer-size presentation. The
 * state is double-buffered and applies on the next `wl_surface.commit`.
 * Close the viewport before its surface, and the surface before the client;
 * after the client is closed, [close] cleans up locally without marshaling on
 * the disconnected proxy.
 */
public class WaylandViewport internal constructor(
    private val client: WaylandClient,
    private val surface: WaylandSurface,
    internal val proxy: MemorySegment,
    private val version: Int,
    private val lock: Any,
) : AutoCloseable {

    private val closed = AtomicBoolean(false)

    public val proxyAddress: Long
        get() = proxy.address()

    /**
     * `wp_viewport.set_destination` with two strictly positive logical
     * dimensions, applied on the next `wl_surface.commit`. Throws
     * [IllegalArgumentException] before any wire request when either dimension
     * is zero or negative, and [WaylandWindowingException] once this object or
     * its client is closed; the `(-1, -1)` unset form is reachable only
     * through [unsetDestination].
     */
    public fun setDestination(width: Int, height: Int) {
        requirePositiveDestination(width, height)
        synchronized(lock) {
            guardOpen()
            marshalSetDestination(width, height)
        }
    }

    /**
     * `wp_viewport.set_destination(-1, -1)`: the only unset form, restoring
     * buffer-size presentation on the next `wl_surface.commit`. Throws
     * [WaylandWindowingException] once this object or its client is closed,
     * before any wire request.
     */
    public fun unsetDestination() {
        synchronized(lock) {
            guardOpen()
            marshalSetDestination(-1, -1)
        }
    }

    private fun guardOpen() {
        if (closed.get() || client.managedClosed()) {
            throw WaylandWindowingException("viewport is closed, or its client is closed")
        }
    }

    private fun marshalSetDestination(width: Int, height: Int) {
        val twoInt = WindowingFactory.requireHandle(wlProxyMarshalFlagsTwoInt, "wl_proxy_marshal_flags")
        twoInt.invoke(proxy, WP_VIEWPORT_SET_DESTINATION, MemorySegment.NULL, version, 0, width, height)
    }

    /**
     * Idempotent close: untracks this object and marshals
     * `wp_viewport.destroy` while the client still allows native destruction.
     * After the client is closed the disconnect has reclaimed the proxy, so
     * cleanup stays local and nothing is marshaled on it.
     */
    override fun close() {
        if (!closed.compareAndSet(false, true)) {
            return
        }
        synchronized(lock) {
            client.untrackViewport(surface, this)
            if (client.nativeDestroyAllowed) {
                WaylandProxyLifecycle.destroy(proxy, WP_VIEWPORT_DESTROY)
            }
        }
    }
}
