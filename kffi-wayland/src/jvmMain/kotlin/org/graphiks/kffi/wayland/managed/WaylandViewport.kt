package org.graphiks.kffi.wayland.managed

/**
 * The user-visible warning text used when the compositor does not advertise
 * `wp_viewporter`: surface viewports are unavailable on that connection.
 * Emitted at most once per client by the cached manager resolution.
 */
internal const val VIEWPORTER_UNAVAILABLE_MESSAGE: String =
    "kffi: wp_viewporter is not advertised; surface viewports are unavailable"
