package org.graphiks.kffi.wayland.managed

import java.io.File
import java.lang.foreign.Arena
import java.lang.foreign.ValueLayout
import java.nio.file.Files
import org.graphiks.kffi.wayland.nativeClose
import org.graphiks.kffi.wayland.nativePipe2
import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * [WaylandDataOffer.receive] never leaks its pipe: when the request cannot
 * be sent, both ends go back instead of staying open for the life of the
 * process. The leak is observed through `/proc/self/fd` and the pipe is a
 * `pipe2`, so the test only runs on Linux; elsewhere it is skipped.
 */
class WaylandDataOfferReceiveTest {

    @Test
    fun receiveReleasesThePipeWhenTheRequestCannotBeSent() {
        assumeTrue(nativePipe2 != null, "pipe2 is unavailable")
        assumeTrue(nativeClose != null, "close is unavailable")
        assumeTrue(DataAccess.receiveMarshalHandle() != null, "wl_proxy_marshal_flags is unavailable")
        assumeTrue(File("/proc/self/fd").isDirectory, "/proc/self/fd is unavailable")

        // A proxy from a closed arena: the marshal downcall refuses the dead
        // segment and throws before reaching libwayland.
        val proxy = Arena.ofConfined().use { arena -> arena.allocate(ValueLayout.ADDRESS) }
        Arena.ofShared().use { offerArena ->
            val offer = WaylandDataOffer(proxy, offerArena, Any())
            val before = pipeEnds()
            val fd = offer.receive("text/plain")
            assertEquals(-1, fd, "a request that cannot be sent must degrade to -1")
            assertEquals(before, pipeEnds(), "receive leaked the pipe ends it created")
        }
    }

    /**
     * The pipes this process holds open, as `pipe:[inode]` readlink targets
     * (both ends of one pipe share an inode, so a leaked end keeps its pipe listed).
     */
    private fun pipeEnds(): Set<String> =
        File("/proc/self/fd").listFiles().orEmpty()
            .mapNotNull { entry -> runCatching { Files.readSymbolicLink(entry.toPath()).toString() }.getOrNull() }
            .filter { target -> target.startsWith("pipe:") }
            .toSet()
}
