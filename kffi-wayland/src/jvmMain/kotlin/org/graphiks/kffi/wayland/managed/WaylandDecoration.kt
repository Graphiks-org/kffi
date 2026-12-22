package org.graphiks.kffi.wayland.managed

import java.lang.foreign.Arena
import java.lang.foreign.FunctionDescriptor
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.util.concurrent.atomic.AtomicBoolean
import org.graphiks.kffi.wayland.XDG_TOPLEVEL_DECORATION_DESTROY
import org.graphiks.kffi.wayland.XDG_TOPLEVEL_DECORATION_MODE_CLIENT_SIDE
import org.graphiks.kffi.wayland.XDG_TOPLEVEL_DECORATION_MODE_SERVER_SIDE
import org.graphiks.kffi.wayland.XDG_TOPLEVEL_DECORATION_SET_MODE
import org.graphiks.kffi.wayland.wlProxyGetVersion
import org.graphiks.kffi.wayland.wlProxyMarshalFlagsUint

public enum class WaylandDecorationMode(internal val wireValue: Int) {
    ClientSide(XDG_TOPLEVEL_DECORATION_MODE_CLIENT_SIDE),
    ServerSide(XDG_TOPLEVEL_DECORATION_MODE_SERVER_SIDE),
    ;

    internal companion object {
        internal fun fromWire(value: Int): WaylandDecorationMode? =
            entries.firstOrNull { mode -> mode.wireValue == value }
    }
}

/**
 * Managed `zxdg_toplevel_decoration_v1` (xdg-decoration v1): the negotiated
 * decoration mode of one [WaylandToplevel]. The configure observer delivers
 * the compositor-selected mode; an unknown wire value is reported through
 * `onFailure`, never invoked as a mode. Listeners are revocable with
 * quiescence; consumer exceptions never cross the native upcall. Close the
 * decoration before its toplevel, and the toplevel before the client.
 */
public class WaylandToplevelDecoration internal constructor(
    private val arena: Arena,
    internal val proxy: MemorySegment,
    private val lock: Any,
) : AutoCloseable {

    private val closed = AtomicBoolean(false)
    private val listeners = ArrayList<WaylandSurfaceListener>()

    public val proxyAddress: Long
        get() = proxy.address()

    /** `zxdg_toplevel_decoration_v1.set_mode` with the proxy's real version. */
    public fun setMode(mode: WaylandDecorationMode) {
        val uint = WindowingFactory.requireHandle(wlProxyMarshalFlagsUint, "wl_proxy_marshal_flags")
        uint.invoke(proxy, XDG_TOPLEVEL_DECORATION_SET_MODE, MemorySegment.NULL, proxyVersion(), 0, mode.wireValue) as Int
    }

    /** Installs the configure observer delivering the compositor-selected mode. */
    public fun addConfigureListener(
        onConfigure: (WaylandDecorationMode) -> Unit,
        onFailure: (Throwable) -> Unit = {},
    ): WaylandSurfaceListener {
        val revoked = AtomicBoolean(false)
        val listener = WaylandSurfaceListener(revoked)
        val sink = object : Any() {
            fun configureUpcall(
                @Suppress("UNUSED_PARAMETER") data: MemorySegment,
                @Suppress("UNUSED_PARAMETER") decoration: MemorySegment,
                mode: Int,
            ) {
                if (revoked.get()) {
                    return
                }
                val decoded = WaylandDecorationMode.fromWire(mode)
                if (decoded == null) {
                    runCatching { onFailure(WaylandWindowingException("unknown xdg-decoration mode: $mode")) }
                    return
                }
                try {
                    onConfigure(decoded)
                } catch (throwable: Throwable) {
                    runCatching { onFailure(throwable) }
                }
            }
        }
        WindowingFactory.installListener(
            proxy,
            arrayOf(
                WindowingFactory.upcallStub(
                    sink,
                    "configureUpcall",
                    FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.JAVA_INT),
                    arena,
                ),
            ),
        )
        synchronized(lock) { listeners.add(listener) }
        return listener
    }

    override fun close() {
        if (!closed.compareAndSet(false, true)) {
            return
        }
        synchronized(lock) { listeners.forEach(WaylandSurfaceListener::revoke) }
        WaylandProxyLifecycle.destroy(proxy, XDG_TOPLEVEL_DECORATION_DESTROY)
    }

    private fun proxyVersion(): Int =
        WindowingFactory.requireHandle(wlProxyGetVersion, "wl_proxy_get_version").invoke(proxy) as Int
}
