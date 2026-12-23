package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import org.graphiks.kffi.win32.generated.tagWINDOWPLACEMENT

class Win32WindowPlacementTest {
    @Test fun placementRoundTripPreservesEveryScalarField() {
        Arena.ofConfined().use { arena ->
            val segment = tagWINDOWPLACEMENT.allocate(arena)
            val expected = Win32PlacementValue(
                flags = Win32WindowPlacement.WPF_RESTORETOMAXIMIZED,
                showCmd = 3,
                minPosition = Win32PointValue(-1, -1),
                maxPosition = Win32PointValue(-8, -8),
                normalPosition = Win32WindowRect(-100, -50, 800, 600),
            )

            Win32WindowPlacement.encode(segment, expected)

            assertEquals(expected, Win32WindowPlacement.decode(segment))
            tagWINDOWPLACEMENT().length(segment, 0)
            assertFailsWith<IllegalStateException> { Win32WindowPlacement.decode(segment) }
        }
    }

    @Test fun encodeRejectsNormalRectangleEndpointOverflow() {
        Arena.ofConfined().use { arena ->
            val segment = tagWINDOWPLACEMENT.allocate(arena)
            val invalid = Win32PlacementValue(
                flags = 0,
                showCmd = 0,
                minPosition = Win32PointValue(0, 0),
                maxPosition = Win32PointValue(0, 0),
                normalPosition = Win32WindowRect(Int.MAX_VALUE, 0, 10, 10),
            )
            assertFailsWith<IllegalArgumentException> {
                Win32WindowPlacement.encode(segment, invalid)
            }
        }
    }
}
