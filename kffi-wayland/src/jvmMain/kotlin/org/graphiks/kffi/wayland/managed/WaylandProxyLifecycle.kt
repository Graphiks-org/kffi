package org.graphiks.kffi.wayland.managed

import java.lang.foreign.MemorySegment
import org.graphiks.kffi.wayland.WL_MARSHAL_FLAG_DESTROY
import org.graphiks.kffi.wayland.wlProxyDestroy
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
