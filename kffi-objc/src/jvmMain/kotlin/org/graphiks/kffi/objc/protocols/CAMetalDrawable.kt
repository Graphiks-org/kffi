@file:OptIn(org.graphiks.kffi.objc.PlatformAvailability::class)

package org.graphiks.kffi.objc

import java.lang.invoke.*
import java.lang.foreign.*
import java.lang.foreign.MemoryLayout.PathElement.*

/**
 * Kotlin/JVM interface for Objective-C protocol: CAMetalDrawable
 * Inherits protocols: MTLDrawable
 */
interface CAMetalDrawable : MTLDrawable {
    /** @return id<MTLTexture> */
    fun texture(): MemorySegment

    fun layer(): MemorySegment

}
