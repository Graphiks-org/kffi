package org.graphiks.kffi.wayland.managed

import java.lang.foreign.MemorySegment
import org.graphiks.kffi.wayland.WL_MARSHAL_FLAG_DESTROY
import org.graphiks.kffi.wayland.wlProxyDestroy
import org.graphiks.kffi.wayland.wlProxyGetClass
import org.graphiks.kffi.wayland.wlProxyGetId
import org.graphiks.kffi.wayland.wlProxyGetVersion
import org.graphiks.kffi.wayland.wlProxyMarshalFlagsVoid

/** Internal destructor marshalling shared by the managed Wayland facades. */
internal object WaylandProxyLifecycle {
    /**
     * Sends a destructor with the proxy's real version and atomically destroys
     * the local proxy. Falls back to local-only destruction when the negotiated
     * version is older than [sinceVersion] or native marshalling is unavailable.
     */
    fun destroy(proxy: MemorySegment, opcode: Int, sinceVersion: Int = 1) {
        val version = try {
            requireNotNull(wlProxyGetVersion).invoke(proxy) as Int
        } catch (_: Throwable) {
            null
        }
        if (version != null && version >= sinceVersion) {
            try {
                requireNotNull(wlProxyMarshalFlagsVoid).invoke(
                    proxy,
                    opcode,
                    MemorySegment.NULL,
                    version,
                    WL_MARSHAL_FLAG_DESTROY,
                )
                return
            } catch (_: Throwable) {
            }
        }
        try {
            wlProxyDestroy?.invoke(proxy)
        } catch (_: Throwable) {
        }
    }
}

/**
 * Object id of [proxy] as `wl_proxy_get_id` reports it — the id the wire
 * names the object by (below 0xff000000 for client objects). Returns `null`
 * for a null pointer, when the libwayland handle is unavailable or when the
 * query fails; it never throws and does not touch the proxy's state.
 */
public fun proxyObjectId(proxy: MemorySegment): UInt? {
    val getId = wlProxyGetId ?: return null
    if (proxy.address() == 0L) {
        return null
    }
    return try {
        (getId.invoke(proxy) as Int).toUInt()
    } catch (_: Throwable) {
        null
    }
}

/**
 * Interface name of [proxy] as `wl_proxy_get_class` reports it (for example
 * `wl_seat`). Returns `null` for a null pointer, when the libwayland handle
 * is unavailable or when the query fails; it never throws. The name is
 * borrowed from libwayland: it is copied into the returned [String] and no
 * native segment outlives the call.
 */
public fun proxyClassName(proxy: MemorySegment): String? {
    val getClass = wlProxyGetClass ?: return null
    if (proxy.address() == 0L) {
        return null
    }
    return try {
        val name = getClass.invoke(proxy) as MemorySegment
        // the raw pointer has no extent: bound the read before scanning it
        if (name.address() == 0L) null else name.reinterpret(256).getString(0)
    } catch (_: Throwable) {
        null
    }
}
