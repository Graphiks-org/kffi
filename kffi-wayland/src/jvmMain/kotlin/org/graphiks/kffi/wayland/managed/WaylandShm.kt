package org.graphiks.kffi.wayland.managed

import java.lang.foreign.FunctionDescriptor
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.util.concurrent.atomic.AtomicBoolean
import org.graphiks.kffi.wayland.WL_BUFFER_DESTROY
import org.graphiks.kffi.wayland.WL_SHM_FORMAT_ARGB8888
import org.graphiks.kffi.wayland.WL_SHM_POOL_DESTROY
import org.graphiks.kffi.wayland.createMemFd
import org.graphiks.kffi.wayland.createShmBuffer
import org.graphiks.kffi.wayland.createShmPool
import org.graphiks.kffi.wayland.closeFd
import org.graphiks.kffi.wayland.mmapFd
import org.graphiks.kffi.wayland.munmap

/**
 * Managed shm-backed `wl_buffer` (ARGB8888, `width` × `height`). The backing
 * memory is exposed through [content] — the consumer owns the pixels, kffi
 * owns the file descriptor, the mapping, the pool and the buffer proxy.
 *
 * Lifecycle state machine, every transition serialized on the owning client's
 * lock: attaching through [WaylandSurface.attachAndCommit] marks the buffer
 * attached; the compositor's `wl_buffer.release` marks it released; [retire]
 * destroys immediately when the buffer was never attached or is already
 * released and otherwise defers destruction until the release event is
 * dispatched; [close] always forces immediate destruction. Exactly one native
 * release dispatcher is installed at construction and fans out to revocable
 * consumers whose callbacks run outside the lock and never cross the native
 * upcall.
 *
 * A buffer with a pending retirement is tracked by its owning [WaylandClient],
 * which forces its destruction when the client itself is closed; retiring or
 * closing a buffer after the client has been closed destroys it locally
 * without marshaling on the disconnected proxy. After a buffer is attached and
 * committed, its pixels must not be modified before `release`. The [content]
 * segment becomes invalid when the buffer is destroyed and must not be
 * retained.
 */
public class WaylandShmBuffer internal constructor(
    internal val proxy: MemorySegment,
    private val poolProxy: MemorySegment,
    public val width: Int,
    public val height: Int,
    private val mapping: MemorySegment,
    private val byteSize: Int,
    private val fd: Int,
    private val client: WaylandClient,
) : AutoCloseable {

    private val lock: Any get() = client.managedLock

    // Every state below is accessed only under [lock].
    private var attached = false
    private var released = false
    private var retireRequested = false
    private var destroyed = false

    private class ReleaseConsumer(
        val onRelease: () -> Unit,
        val onFailure: (Throwable) -> Unit,
        val revoked: AtomicBoolean,
    )

    private val consumers = ArrayList<ReleaseConsumer>()

    init {
        // One native dispatcher per buffer, installed immediately after proxy
        // creation with no intervening roundtrip; consumers registered later
        // only add entries and never reinstall a native listener.
        val sink = object : Any() {
            fun releaseUpcall(
                @Suppress("UNUSED_PARAMETER") data: MemorySegment,
                @Suppress("UNUSED_PARAMETER") buffer: MemorySegment,
            ) {
                dispatchRelease()
            }
        }
        val stub = WindowingFactory.upcallStub(
            sink,
            "releaseUpcall",
            FunctionDescriptor.ofVoid(ValueLayout.ADDRESS, ValueLayout.ADDRESS),
            client.managedArena,
        )
        WindowingFactory.installListener(proxy, arrayOf(stub), client.managedArena)
    }

    /**
     * Direct view over the pixel memory (ARGB8888, `stride = width * 4`).
     * Remains usable after a normal release when no retire was requested.
     * Throws [IllegalStateException] once the buffer is retired, destroyed,
     * or its client is closed.
     */
    public fun content(): MemorySegment = synchronized(lock) {
        check(!destroyed && !retireRequested && !client.managedClosed()) {
            "buffer is retired, closed, or its client is closed"
        }
        mapping
    }

    /**
     * Registers a revocable observer of the compositor's `release` event and
     * returns its token; revocation is terminal and idempotent. The native
     * dispatcher was installed at construction — this only adds a consumer
     * entry under the lock. Throws [IllegalStateException] once the buffer is
     * retired, destroyed, or its client is closed.
     */
    public fun addReleaseListener(
        onRelease: () -> Unit,
        onFailure: (Throwable) -> Unit = {},
    ): WaylandSurfaceListener {
        val revoked = AtomicBoolean(false)
        val listener = WaylandSurfaceListener(revoked)
        synchronized(lock) {
            check(!destroyed && !retireRequested && !client.managedClosed()) {
                "buffer is retired, closed, or its client is closed"
            }
            consumers.add(ReleaseConsumer(onRelease, onFailure, revoked))
        }
        return listener
    }

    /**
     * Runs [block] under the client lock after guarding the buffer and marking
     * it attached (and not released). The marking happens before any native
     * marshal and is deliberately conservative: if a marshal fails afterwards,
     * the caller must force [close], not assume no attach reached the
     * compositor. Throws [IllegalStateException] when the buffer is retired,
     * destroyed, or its client is closed.
     */
    internal fun <T> withAttachLock(block: () -> T): T = synchronized(client.managedLock) {
        check(!destroyed && !retireRequested && !client.managedClosed()) {
            "buffer is retired, closed, or its client is closed"
        }
        attached = true
        released = false
        block()
    }

    /**
     * Release-aware retirement. A buffer that was never attached or is already
     * released is destroyed immediately; an attached, unreleased buffer is
     * tracked by the owning client and destroyed when the compositor's
     * `release` event is dispatched, without invoking the revoked consumers.
     * When the owning client is already closed no release can ever arrive, so
     * retirement destroys the buffer locally and immediately instead.
     * Retirement revokes every release consumer, is idempotent, and is a no-op
     * after [close].
     */
    public fun retire() {
        synchronized(lock) {
            if (destroyed || retireRequested) {
                return
            }
            if (client.managedClosed()) {
                // The compositor can no longer release this buffer: destroy
                // now instead of waiting for an impossible release. After the
                // client close has returned this is a local-only destruction.
                destroyLocked()
                return
            }
            if (!attached || released) {
                destroyLocked()
                return
            }
            retireRequested = true
            consumers.forEach { consumer -> consumer.revoked.set(true) }
            client.trackRetiredBuffer(this)
        }
    }

    /**
     * Idempotent forced destruction: destroys the native buffer and pool
     * proxies and releases the mapping and fd immediately, even while a
     * retire is still waiting for release. After the owning client is closed,
     * the mapping and fd are still released but no native destructor is
     * marshaled on the disconnected proxy. Safe to call repeatedly and after
     * [retire]; [retire] after [close] is a no-op.
     */
    override fun close() {
        synchronized(lock) {
            if (destroyed) {
                return
            }
            destroyLocked()
        }
    }

    private fun dispatchRelease() {
        val snapshot = synchronized(lock) {
            if (destroyed || client.managedClosed()) {
                return
            }
            released = true
            if (retireRequested) {
                destroyLocked()
                return
            }
            consumers.filter { consumer -> !consumer.revoked.get() }
        }
        for (consumer in snapshot) {
            // Re-checked outside the lock so a revocation that won the race
            // still quiesces this consumer before its callback runs.
            if (consumer.revoked.get()) {
                continue
            }
            try {
                consumer.onRelease()
            } catch (throwable: Throwable) {
                try {
                    consumer.onFailure(throwable)
                } catch (_: Throwable) {
                    // A failing reporter must not cross the native upcall either.
                }
            }
        }
    }

    /**
     * Requires [lock] to be held; sets [destroyed] first so later entries no-op.
     * The native destructors are marshaled only while the client still allows
     * them (pending buffers forced during [WaylandClient.close] still
     * qualify); the local `munmap`/`closeFd` cleanup and the client-registry
     * removal run at every exit, whether or not native destruction was
     * allowed.
     */
    private fun destroyLocked() {
        destroyed = true
        consumers.forEach { consumer -> consumer.revoked.set(true) }
        try {
            if (client.nativeDestroyAllowed) {
                WaylandProxyLifecycle.destroy(proxy, WL_BUFFER_DESTROY)
                WaylandProxyLifecycle.destroy(poolProxy, WL_SHM_POOL_DESTROY)
            }
        } finally {
            try {
                munmap(mapping, byteSize)
            } catch (_: Throwable) {
            }
            try {
                closeFd(fd)
            } catch (_: Throwable) {
            }
            client.untrackRetiredBuffer(this)
        }
    }
}

internal object ShmFactory {

    fun createShmBuffer(client: WaylandClient, width: Int, height: Int): WaylandShmBuffer {
        require(width > 0 && height > 0) { "buffer size must be positive" }
        val shm = client.bindGlobal("wl_shm", maxVersion = 1)
            ?: throw WaylandWindowingException("wl_shm is not advertised by the compositor")
        val stride = width * 4
        val byteSize = stride * height
        val fd = createMemFd("kffi-wayland-shm", byteSize)
        if (fd < 0) {
            throw WaylandWindowingException("memfd_create failed for a $width x $height buffer")
        }
        val mapping = mmapFd(fd, byteSize)
        if (mapping == null) {
            closeFd(fd)
            throw WaylandWindowingException("mmap failed for a $width x $height buffer")
        }
        // FFM cannot know the mapping size: expose exactly the pool bytes
        val mapped = mapping.reinterpret(byteSize.toLong())
        val poolAddress = org.graphiks.kffi.wayland.createShmPool(shm.proxy.address(), fd, byteSize)
        if (poolAddress == 0L) {
            munmap(mapping, byteSize)
            closeFd(fd)
            throw WaylandWindowingException("wl_shm.create_pool failed")
        }
        val poolProxy = MemorySegment.ofAddress(poolAddress)
        val bufferAddress = org.graphiks.kffi.wayland.createShmBuffer(shm.proxy.address(), poolAddress, 0, width, height, stride, WL_SHM_FORMAT_ARGB8888)
        if (bufferAddress == 0L) {
            WaylandProxyLifecycle.destroy(poolProxy, WL_SHM_POOL_DESTROY)
            munmap(mapping, byteSize)
            closeFd(fd)
            throw WaylandWindowingException("wl_shm_pool.create_buffer failed")
        }
        val bufferProxy = MemorySegment.ofAddress(bufferAddress)
        try {
            return WaylandShmBuffer(
                proxy = bufferProxy,
                poolProxy = poolProxy,
                width = width,
                height = height,
                mapping = mapped,
                byteSize = byteSize,
                fd = fd,
                client = client,
            )
        } catch (throwable: Throwable) {
            // Partial construction: dispatcher installation failed after the
            // proxies existed — destroy what was created, then rethrow.
            try {
                WaylandProxyLifecycle.destroy(bufferProxy, WL_BUFFER_DESTROY)
            } catch (_: Throwable) {
            }
            try {
                WaylandProxyLifecycle.destroy(poolProxy, WL_SHM_POOL_DESTROY)
            } catch (_: Throwable) {
            }
            try {
                munmap(mapping, byteSize)
            } catch (_: Throwable) {
            }
            try {
                closeFd(fd)
            } catch (_: Throwable) {
            }
            throw throwable
        }
    }
}
