package org.graphiks.kffi.wayland.managed

import java.lang.foreign.MemorySegment
import java.util.concurrent.CountDownLatch
import java.util.concurrent.TimeUnit
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class CachedGlobalManagerTest {

    @Test
    fun absentManagerReturnsNullAndWarnsExactlyOncePerClient() {
        var bindCalls = 0
        var warnCalls = 0
        val manager = CachedGlobalManager(
            lock = Any(),
            warnUnavailable = { warnCalls += 1 },
            bind = { bindCalls += 1; null },
        )
        assertNull(manager.resolve())
        assertNull(manager.resolve())
        assertNull(manager.resolve())
        assertEquals(1, bindCalls, "a confirmed absence is cached: the bind port runs at most once per client")
        assertEquals(1, warnCalls, "warnUnavailable is invoked at most once per client")
    }

    @Test
    fun presentManagerIsCachedAcrossResolutions() {
        val proxy = ManagedProxy(MemorySegment.NULL, 1)
        var bindCalls = 0
        var warnCalls = 0
        val manager = CachedGlobalManager(
            lock = Any(),
            warnUnavailable = { warnCalls += 1 },
            bind = { bindCalls += 1; proxy },
        )
        assertTrue(manager.resolve() === proxy)
        assertTrue(manager.resolve() === proxy)
        assertEquals(1, bindCalls, "a present manager is bound once and cached")
        assertEquals(0, warnCalls, "no warning is emitted for a present manager")
    }

    @Test
    fun throwingBindIsPropagatedWithoutCachingAbsenceAndRetried() {
        var bindCalls = 0
        var warnCalls = 0
        val manager = CachedGlobalManager(
            lock = Any(),
            warnUnavailable = { warnCalls += 1 },
            bind = {
                bindCalls += 1
                if (bindCalls == 1) {
                    throw WaylandWindowingException("roundtrip failed")
                }
                ManagedProxy(MemorySegment.NULL, 1)
            },
        )
        assertFailsWith<WaylandWindowingException> { manager.resolve() }
        assertNotNull(manager.resolve())
        assertEquals(2, bindCalls, "a thrown bind is not cached as an absence and the next call retries")
        assertEquals(0, warnCalls, "no absence warning is emitted for a thrown bind")
    }

    @Test
    fun destroyCachedReleasesTheCachedProxyExactlyOnce() {
        val proxy = ManagedProxy(MemorySegment.NULL, 1)
        val manager = CachedGlobalManager(lock = Any(), warnUnavailable = { }, bind = { proxy })
        assertTrue(manager.resolve() === proxy)
        val destroyed = mutableListOf<ManagedProxy>()
        manager.destroyCached { destroyed += it }
        manager.destroyCached { destroyed += it }
        assertTrue(destroyed.size == 1 && destroyed[0] === proxy, "destroyCached destroys at most once")
    }

    @Test
    fun resolveAfterDestroyFailsLocally() {
        val proxy = ManagedProxy(MemorySegment.NULL, 1)
        val manager = CachedGlobalManager(lock = Any(), warnUnavailable = { }, bind = { proxy })
        assertTrue(manager.resolve() === proxy)
        manager.destroyCached { }
        assertFailsWith<WaylandWindowingException> { manager.resolve() }
    }

    @Test
    fun destroyBeforeAnyResolutionBlocksLaterResolution() {
        var bindCalls = 0
        val manager = CachedGlobalManager(
            lock = Any(),
            warnUnavailable = { },
            bind = { bindCalls += 1; ManagedProxy(MemorySegment.NULL, 1) },
        )
        manager.destroyCached { }
        assertFailsWith<WaylandWindowingException> { manager.resolve() }
        assertEquals(0, bindCalls, "resolve after destroy must fail locally without reaching the bind port")
    }

    @Test
    fun resolveSynchronizesOnTheProvidedLock() {
        val lock = Any()
        val bindInvoked = CountDownLatch(1)
        val manager = CachedGlobalManager(
            lock = lock,
            warnUnavailable = { },
            bind = { bindInvoked.countDown(); ManagedProxy(MemorySegment.NULL, 1) },
        )
        val workerDone = CountDownLatch(1)
        val worker = Thread {
            manager.resolve()
            workerDone.countDown()
        }
        synchronized(lock) {
            worker.start()
            // while this thread holds the lock, the worker must not reach the bind port
            assertTrue(
                !bindInvoked.await(300, TimeUnit.MILLISECONDS),
                "resolve() must acquire the provided lock before invoking the bind port",
            )
        }
        assertTrue(bindInvoked.await(10, TimeUnit.SECONDS), "the bind port runs once the lock is released")
        assertTrue(workerDone.await(10, TimeUnit.SECONDS))
        worker.join(10_000)
    }
}
