package org.graphiks.kffi.wayland.managed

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
