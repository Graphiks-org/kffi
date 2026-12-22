package org.graphiks.kffi.wayland.managed

import org.graphiks.kffi.wayland.XDG_TOPLEVEL_DECORATION_MODE_CLIENT_SIDE
import org.graphiks.kffi.wayland.XDG_TOPLEVEL_DECORATION_MODE_SERVER_SIDE

public enum class WaylandDecorationMode(internal val wireValue: Int) {
    ClientSide(XDG_TOPLEVEL_DECORATION_MODE_CLIENT_SIDE),
    ServerSide(XDG_TOPLEVEL_DECORATION_MODE_SERVER_SIDE),
    ;

    internal companion object {
        internal fun fromWire(value: Int): WaylandDecorationMode? =
            entries.firstOrNull { mode -> mode.wireValue == value }
    }
}
