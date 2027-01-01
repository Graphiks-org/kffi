package org.graphiks.kffi.win32.managed

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class Win32DisplayIdentitiesTest {
    @Test
    fun canonicalIdentityIsCaseInsensitiveAndBounded() {
        assertEquals("display#abc", Win32DisplayIdentity.canonical("DISPLAY#ABC"))
        assertFailsWith<IllegalArgumentException> { Win32DisplayIdentity.canonical(" ") }
        assertFailsWith<IllegalArgumentException> { Win32DisplayIdentity.canonical("BAD\u0000PATH") }
        assertFailsWith<IllegalArgumentException> { Win32DisplayIdentity.canonical("x".repeat(2_049)) }
    }

    @Test
    fun uniqueJoinAssignsCanonicalIdentityAcrossSourceNameCase() {
        val display = display(1L, "\\\\.\\DISPLAY1")
        val joined = assertNotNull(
            Win32Displays.joinIdentities(
                listOf(display),
                configRead(path("\\\\.\\display1", "\\\\?\\DISPLAY#ABC")),
            ),
        )

        assertEquals(display.monitor, joined.single().monitor)
        assertEquals(display.deviceName, joined.single().deviceName)
        assertEquals("\\\\?\\display#abc", joined.single().identity)
    }

    @Test
    fun identifiedResultsAreDefensiveImmutableCopies() {
        val mode = Win32DisplayModeValue(1L, 1920, 1080, 60, 32)
        val current = Win32DisplayModeValue(2L, 1920, 1080, 60, 32)
        val source = display(
            1L,
            modes = mutableListOf(mode),
            current = current,
        )
        val joined = assertNotNull(
            Win32Displays.joinIdentities(listOf(source), configRead(path())),
        )
        val identified = joined.single()

        assertFailsWith<UnsupportedOperationException> {
            (joined as MutableList<Win32IdentifiedDisplaySnapshot>).clear()
        }
        assertFailsWith<UnsupportedOperationException> {
            (identified.modes as MutableList<Win32DisplayModeValue>).clear()
        }
        assertEquals(1, joined.size)
        assertEquals(listOf(mode), identified.modes)
        assertEquals(1, source.modes.size)
    }

    @Test
    fun missingSourceOrTargetIdentityIsRejected() {
        assertNull(Win32Displays.joinIdentities(listOf(display(1L)), configRead()))
        assertNull(Win32Displays.joinIdentities(
            listOf(display(1L)),
            configRead(path(null, "\\\\?\\DISPLAY#ABC")),
        ))
        assertNull(Win32Displays.joinIdentities(
            listOf(display(1L)),
            configRead(path("\\\\.\\DISPLAY1", null)),
        ))
    }

    @Test
    fun duplicateModeKeysAreRejectedBeforeIdentityJoin() {
        val shared = Win32DisplayModeValue(991L, 1920, 1080, 60, 32)
        val displays = listOf(
            display(1L, "\\\\.\\DISPLAY1", modes = listOf(shared)),
            display(2L, "\\\\.\\DISPLAY2", modes = listOf(shared)),
        )

        val failure = assertFailsWith<Win32DisplayException> {
            Win32Displays.joinIdentities(
                displays,
                configRead(
                    path("\\\\.\\DISPLAY1", "\\\\?\\DISPLAY#ABC", sourceId = 1),
                    path("\\\\.\\DISPLAY2", "\\\\?\\DISPLAY#DEF", sourceId = 2),
                ),
            )
        }

        assertEquals(13, failure.code)
    }

    @Test
    fun duplicateSourceNamesAreRejected() {
        val displays = listOf(display(1L))
        val joined = Win32Displays.joinIdentities(
            displays,
            configRead(
                path("\\\\.\\DISPLAY1", "\\\\?\\DISPLAY#ABC", sourceId = 1),
                path("\\\\.\\display1", "\\\\?\\DISPLAY#DEF", sourceId = 2),
            ),
        )

        assertNull(joined)
    }

    @Test
    fun duplicateSourceAndTargetEndpointsAreRejected() {
        assertNull(Win32Displays.joinIdentities(
            listOf(display(1L), display(2L, "\\\\.\\DISPLAY2")),
            configRead(
                path("\\\\.\\DISPLAY1", "\\\\?\\DISPLAY#ABC", sourceId = 1, targetId = 1),
                path("\\\\.\\DISPLAY2", "\\\\?\\DISPLAY#DEF", sourceId = 1, targetId = 2),
            ),
        ))
        assertNull(Win32Displays.joinIdentities(
            listOf(display(1L), display(2L, "\\\\.\\DISPLAY2")),
            configRead(
                path("\\\\.\\DISPLAY1", "\\\\?\\DISPLAY#ABC", sourceId = 1, targetId = 1),
                path("\\\\.\\DISPLAY2", "\\\\?\\DISPLAY#DEF", sourceId = 2, targetId = 1),
            ),
        ))
    }

    @Test
    fun cloneTopologyAndDuplicateCloneGroupsAreRejected() {
        val displays = listOf(display(1L), display(2L, "\\\\.\\DISPLAY2"))
        val paths = listOf(
            path("\\\\.\\DISPLAY1", "\\\\?\\DISPLAY#ABC", sourceId = 1),
            path("\\\\.\\DISPLAY2", "\\\\?\\DISPLAY#DEF", sourceId = 2),
        )
        assertNull(Win32Displays.joinIdentities(
            displays,
            configRead(*paths.toTypedArray(), topologyId = DISPLAYCONFIG_TOPOLOGY_CLONE),
        ))
        assertNull(Win32Displays.joinIdentities(
            displays,
            configRead(
                paths[0].copy(
                    path = paths[0].path.copy(
                        pathFlags = DISPLAYCONFIG_PATH_ACTIVE or DISPLAYCONFIG_PATH_SUPPORT_VIRTUAL_MODE,
                        sourceModeInfo = 7L,
                    ),
                ),
                paths[1].copy(
                    path = paths[1].path.copy(
                        pathFlags = DISPLAYCONFIG_PATH_ACTIVE or DISPLAYCONFIG_PATH_SUPPORT_VIRTUAL_MODE,
                        sourceModeInfo = 7L,
                    ),
                ),
            ),
        ))
    }

    @Test
    fun duplicateIdentityAcrossTwoGdiMonitorsIsRejected() {
        val displays = listOf(
            display(1L, "\\\\.\\DISPLAY1"),
            display(2L, "\\\\.\\DISPLAY2"),
        )
        val paths = listOf(
            path("\\\\.\\DISPLAY1", "\\\\?\\DISPLAY#ABC", sourceId = 1),
            path("\\\\.\\DISPLAY2", "\\\\?\\display#abc", sourceId = 2),
        )

        assertNull(Win32Displays.joinIdentities(displays, configRead(*paths.toTypedArray())))
    }

    @Test
    fun whollyInactiveDatabasePathsDoNotBlockAnActiveJoin() {
        val inactive = path(
            sourceDeviceName = "\\\\.\\DISPLAY2",
            monitorDevicePath = "\\\\?\\DISPLAY#DEF",
            targetAvailable = false,
            sourceId = 2,
            pathFlags = 0,
            sourceStatusFlags = 0,
            targetStatusFlags = 0,
        )

        val joined = assertNotNull(
            Win32Displays.joinIdentities(
                listOf(display(1L)),
                configRead(path(sourceId = 1), inactive),
            ),
        )

        assertEquals(1, joined.size)
        assertEquals("\\\\?\\display#abc", joined.single().identity)
    }

    @Test
    fun unmatchedDuplicateGdiAndInconsistentActivePathsAreRejected() {
        assertNull(Win32Displays.joinIdentities(
            listOf(display(1L)),
            configRead(
                path("\\\\.\\DISPLAY1", "\\\\?\\DISPLAY#ABC", sourceId = 1),
                path("\\\\.\\DISPLAY2", "\\\\?\\DISPLAY#DEF", sourceId = 2),
            ),
        ))
        assertNull(Win32Displays.joinIdentities(
            listOf(display(1L)),
            configRead(
                path("\\\\.\\DISPLAY1", "\\\\?\\DISPLAY#ABC", sourceId = 1),
                path(
                    "\\\\.\\DISPLAY2",
                    "\\\\?\\DISPLAY#DEF",
                    targetAvailable = false,
                    sourceId = 2,
                ),
            ),
        ))
        assertNull(Win32Displays.joinIdentities(
            listOf(display(1L), display(2L)),
            configRead(path("\\\\.\\DISPLAY1", "\\\\?\\DISPLAY#ABC")),
        ))
        assertNull(Win32Displays.joinIdentities(
            listOf(display(1L)),
            configRead(path(targetAvailable = false)),
        ))
        assertNull(Win32Displays.joinIdentities(
            listOf(display(1L)),
            configRead(path(pathFlags = 0)),
        ))
        assertNull(Win32Displays.joinIdentities(
            listOf(display(1L)),
            configRead(path(sourceStatusFlags = 0)),
        ))
        assertNull(Win32Displays.joinIdentities(
            listOf(display(1L)),
            configRead(path(targetStatusFlags = 0)),
        ))
    }

    @Test
    fun emptyInventoryRequiresBothReadersToBeEmpty() {
        assertEquals(
            emptyList(),
            Win32Displays.joinIdentities(emptyList(), configRead(topologyId = 0)),
        )
        assertNull(Win32Displays.joinIdentities(emptyList(), configRead(path())))
        assertNull(Win32Displays.joinIdentities(
            emptyList(),
            configRead(topologyId = DISPLAYCONFIG_TOPOLOGY_EXTEND),
        ))
        assertNull(Win32Displays.joinIdentities(listOf(display(1L)), configRead(topologyId = 0)))
        assertNull(Win32Displays.joinIdentities(
            emptyList(),
            configRead(topologyId = DISPLAYCONFIG_TOPOLOGY_CLONE),
        ))
    }

    @Test
    fun identityReadRetriesAChangingQdcReadback() {
        var pathReads = 0
        var displayReads = 0
        val joined = Win32Displays.snapshotWithIdentitiesForTesting(
            readDisplays = {
                displayReads++
                listOf(display(1L))
            },
            readPaths = {
                pathReads++
                if (pathReads == 1) configRead(topologyId = 0) else configRead(path())
            },
        )

        assertEquals(6, pathReads)
        assertEquals(4, displayReads)
        assertEquals("\\\\?\\display#abc", joined.single().identity)
    }

    @Test
    fun identityReadRetriesAChangingGdiReadback() {
        var pathReads = 0
        var displayReads = 0
        val joined = Win32Displays.snapshotWithIdentitiesForTesting(
            readDisplays = {
                displayReads++
                listOf(display(if (displayReads == 2) 2L else 1L))
            },
            readPaths = {
                pathReads++
                configRead(path())
            },
        )

        assertEquals(6, pathReads)
        assertEquals(4, displayReads)
        assertEquals(1L, joined.single().monitor)
    }

    @Test
    fun identityReadRetriesAreBounded() {
        var pathReads = 0
        assertFailsWith<Win32DisplayIdentityException> {
            Win32Displays.snapshotWithIdentitiesForTesting(
                readDisplays = { listOf(display(1L)) },
                readPaths = {
                    pathReads++
                    configRead(topologyId = 0)
                },
            )
        }
        assertEquals(9, pathReads)
    }

    @Test
    fun emptyInventoryRequiresTwoConsecutiveCoherentReads() {
        var pathReads = 0
        var displayReads = 0
        val joined = Win32Displays.snapshotWithIdentitiesForTesting(
            readDisplays = {
                displayReads++
                emptyList()
            },
            readPaths = {
                pathReads++
                configRead(topologyId = 0)
            },
        )

        assertTrue(joined.isEmpty())
        assertEquals(6, pathReads)
        assertEquals(4, displayReads)
    }

    @Test
    fun identityReadRejectsDuplicateModeKeysAcrossMonitors() {
        val shared = Win32DisplayModeValue(991L, 1920, 1080, 60, 32)
        val displays = listOf(
            display(1L, modes = listOf(shared)),
            display(2L, modes = listOf(shared)),
        )
        var displayReads = 0

        val failure = assertFailsWith<Win32DisplayIdentityException> {
            Win32Displays.snapshotWithIdentitiesForTesting(
                readDisplays = {
                    displayReads++
                    displays
                },
                readPaths = { configRead() },
            )
        }

        assertEquals(3, displayReads)
        assertEquals(13, assertIs<Win32DisplayException>(failure.cause).code)
    }

    @Test
    fun oneCoherentEmptyReadIsNotPublishedAsAuthoritative() {
        var pathReads = 0
        assertFailsWith<Win32DisplayIdentityException> {
            Win32Displays.snapshotWithIdentitiesForTesting(
                readDisplays = { emptyList() },
                readPaths = {
                    pathReads++
                    when {
                        pathReads <= 3 -> configRead(topologyId = 0)
                        pathReads % 3 == 1 -> configRead(topologyId = 0)
                        else -> configRead(path())
                    }
                },
            )
        }
        assertEquals(9, pathReads)
    }
}

private fun display(
    monitor: Long,
    deviceName: String? = "\\\\.\\DISPLAY1",
    modes: List<Win32DisplayModeValue> = emptyList(),
    current: Win32DisplayModeValue? = null,
): Win32DisplaySnapshotValue = Win32DisplaySnapshotValue(
    monitor = monitor,
    left = 0,
    top = 0,
    right = 1920,
    bottom = 1080,
    workLeft = 0,
    workTop = 0,
    workRight = 1920,
    workBottom = 1080,
    scale = 1.0,
    modes = modes,
    current = current,
).also { it.deviceName = deviceName }

private fun configRead(
    vararg paths: Win32DisplayConfigPathObservation,
    topologyId: Int = DISPLAYCONFIG_TOPOLOGY_EXTEND,
): Win32DisplayConfigRead = Win32DisplayConfigRead(topologyId, paths.toList())

private fun path(
    sourceDeviceName: String? = "\\\\.\\DISPLAY1",
    monitorDevicePath: String? = "\\\\?\\DISPLAY#ABC",
    targetAvailable: Boolean = true,
    sourceId: Int = 0,
    targetId: Int = sourceId + 1,
    pathFlags: Int = DISPLAYCONFIG_PATH_ACTIVE,
    sourceStatusFlags: Int = DISPLAYCONFIG_SOURCE_IN_USE,
    targetStatusFlags: Int = DISPLAYCONFIG_TARGET_IN_USE,
): Win32DisplayConfigPathObservation = Win32DisplayConfigPathObservation(
    path = Win32DisplayConfigPath(
        sourceAdapterId = 1L,
        targetAdapterId = 1L,
        sourceId = sourceId,
        targetId = targetId,
        sourceModeInfo = 0L,
        targetModeInfo = 0L,
        sourceStatusFlags = sourceStatusFlags,
        targetStatusFlags = targetStatusFlags,
        outputTechnology = 0,
        rotation = 0,
        scaling = 0,
        refreshNumerator = 60L,
        refreshDenominator = 1L,
        scanlineOrdering = 0,
        targetAvailable = targetAvailable,
        pathFlags = pathFlags,
        friendlyName = null,
        monitorDevicePath = monitorDevicePath,
    ),
    sourceDeviceName = sourceDeviceName,
)
