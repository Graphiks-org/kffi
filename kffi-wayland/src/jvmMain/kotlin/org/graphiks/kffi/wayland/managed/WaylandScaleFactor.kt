package org.graphiks.kffi.wayland.managed

/**
 * A preferred surface scale as the exact protocol numerator in 120ths
 * ([numerator] / 120). The [UInt] numerator is preserved exactly as received
 * on the wire; [value] is the derived [Double] conversion.
 */
@JvmInline
public value class WaylandScaleFactor(public val numerator: UInt) {
    public val value: Double get() = numerator.toDouble() / 120.0
}

/**
 * Decodes a `preferred_scale` wire numerator. Zero is invalid and returns
 * `null` so the caller routes it to the failure reporter instead of
 * delivering a scale.
 */
internal fun decodePreferredScale(numerator: UInt): WaylandScaleFactor? =
    if (numerator == 0u) null else WaylandScaleFactor(numerator)
