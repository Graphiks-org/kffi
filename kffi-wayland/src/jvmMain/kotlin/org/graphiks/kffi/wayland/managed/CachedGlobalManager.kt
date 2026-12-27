package org.graphiks.kffi.wayland.managed

/**
 * Resolves and caches one advertised registry global for the owning client's
 * lifetime. The bind port and the warning emitter are injectable so the
 * absent-manager path — a null result plus at most one warning per client —
 * is executable without a compositor.
 *
 * Semantics: [resolve] and [destroyCached] synchronize on [lock]; a present
 * proxy is cached; a confirmed absence is cached with [warnUnavailable]
 * invoked at most once per client (the advertised manager set is stable for
 * the client lifetime); a throwing bind is propagated without caching an
 * absence and a later call retries; [destroyCached] destroys at most once and
 * any resolution after destruction fails locally with
 * [WaylandWindowingException]. Callers check [WaylandClient.managedClosed]
 * before delegating.
 */
internal class CachedGlobalManager(
    private val lock: Any,
    private val warnUnavailable: () -> Unit,
    private val bind: () -> ManagedProxy?,
) {
    private var cached: ManagedProxy? = null
    private var attempted = false
    private var warningEmitted = false
    private var destroyed = false

    fun resolve(): ManagedProxy? = synchronized(lock) {
        if (destroyed) {
            throw WaylandWindowingException("manager resolution after the owning client is closed")
        }
        if (!attempted) {
            // a throwing bind leaves attempted false, so the next call retries
            cached = bind()
            attempted = true
        }
        val manager = cached
        if (manager == null && !warningEmitted) {
            warningEmitted = true
            warnUnavailable()
        }
        return manager
    }

    /** Destroys the cached proxy at most once and blocks any later resolution. */
    fun destroyCached(destroy: (ManagedProxy) -> Unit) {
        synchronized(lock) {
            if (destroyed) {
                return@synchronized
            }
            destroyed = true
            val manager = cached
            cached = null
            if (manager != null) {
                destroy(manager)
            }
        }
    }
}
