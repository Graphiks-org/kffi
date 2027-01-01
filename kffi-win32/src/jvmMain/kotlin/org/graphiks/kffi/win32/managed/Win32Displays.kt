package org.graphiks.kffi.win32.managed

import java.lang.foreign.Arena
import java.lang.foreign.FunctionDescriptor
import java.lang.foreign.Linker
import java.lang.foreign.MemoryLayout
import java.lang.foreign.MemorySegment
import java.lang.foreign.ValueLayout
import java.lang.invoke.MethodHandles
import java.lang.invoke.MethodType
import java.util.Locale
import org.graphiks.kffi.win32.generated.EnumDisplayMonitors
import org.graphiks.kffi.win32.generated.EnumDisplaySettingsExW
import org.graphiks.kffi.win32.generated.GetDpiForMonitor
import org.graphiks.kffi.win32.generated.GetLastError
import org.graphiks.kffi.win32.generated.GetMonitorInfoW
import org.graphiks.kffi.win32.generated.MONITOR_DPI_TYPE
import org.graphiks.kffi.win32.generated.SetLastError
import org.graphiks.kffi.win32.generated._devicemodeW
import org.graphiks.kffi.win32.generated.init

/** Typed native failure for the display frontier; numeric HRESULT or Win32 error code only. */
public class Win32DisplayException(public val code: Int) :
    RuntimeException("Win32 display failure 0x" + code.toUInt().toString(16))

/** A QDC/GDI inventory that cannot provide one unambiguous identity per monitor. */
public class Win32DisplayIdentityException(message: String, cause: Throwable? = null) :
    RuntimeException(message, cause)

/** Canonical, case-insensitive identity keys for display device and interface paths. */
public object Win32DisplayIdentity {
    internal const val MAX_IDENTITY_LENGTH = 2_048

    @JvmStatic
    public fun canonical(value: String): String {
        require(value.isNotBlank()) { "a display identity must not be blank" }
        require(value.length <= MAX_IDENTITY_LENGTH) { "a display identity is unreasonably long" }
        require('\u0000' !in value) { "a display identity must not contain NUL" }
        return value.lowercase(Locale.ROOT)
    }
}

/** Stable display scalars for the win32 inventory. */
public object Win32DisplayFlags {
    public const val WM_DISPLAYCHANGE: Int = 0x007E
    public const val WM_SETTINGCHANGE: Int = 0x001A
    public const val WM_DEVICECHANGE: Int = 0x0219
    public const val DBT_DEVNODES_CHANGED: Int = 0x0007
    public const val DBT_DEVICEARRIVAL: Int = 0x8000
    public const val DBT_DEVICEREMOVECOMPLETE: Int = 0x8004
    public const val ENUM_CURRENT_SETTINGS: Int = -1
    public const val MDT_EFFECTIVE_DPI: Int = 0
    public const val MONITORINFOF_PRIMARY: Int = 0x00000001
}

/** One copied display mode; scalars only. */
public class Win32DisplayModeValue(
    public val key: Long,
    public val width: Int,
    public val height: Int,
    public val hz: Int,
    public val bits: Int,
)

/** One copied monitor observation: bounds, work area, scale and modes; no native memory behind it. */
public class Win32DisplaySnapshotValue(
    public val monitor: Long,
    public val left: Int,
    public val top: Int,
    public val right: Int,
    public val bottom: Int,
    public val workLeft: Int,
    public val workTop: Int,
    public val workRight: Int,
    public val workBottom: Int,
    public val scale: Double,
    public val modes: List<Win32DisplayModeValue>,
    public val current: Win32DisplayModeValue?,
) {
    /** Device name copied from MONITORINFOEXW, or null when the snapshot was built manually. */
    public var deviceName: String? = null
        internal set

    /** Whether Windows marked this monitor with MONITORINFOF_PRIMARY. */
    public var primary: Boolean = false
        internal set
}

/** One independent, immutable monitor observation joined to its canonical QDC identity. */
public class Win32IdentifiedDisplaySnapshot private constructor(
    source: Win32DisplaySnapshotValue,
    public val identity: String,
) {
    public val monitor: Long = source.monitor
    public val left: Int = source.left
    public val top: Int = source.top
    public val right: Int = source.right
    public val bottom: Int = source.bottom
    public val workLeft: Int = source.workLeft
    public val workTop: Int = source.workTop
    public val workRight: Int = source.workRight
    public val workBottom: Int = source.workBottom
    public val scale: Double = source.scale
    public val modes: List<Win32DisplayModeValue> = java.util.List.copyOf(source.modes)
    public val current: Win32DisplayModeValue? = source.current
    public val deviceName: String? = source.deviceName
    public val primary: Boolean = source.primary

    companion object {
        internal fun from(
            source: Win32DisplaySnapshotValue,
            identity: String,
        ): Win32IdentifiedDisplaySnapshot = Win32IdentifiedDisplaySnapshot(source, identity)
    }
}

/**
 * One explicit outcome captured at the native enumeration call site. End follows a false read
 * with last error cleared and code 0 or ERROR_NO_MORE_ITEMS; a driver failure that sets no error
 * is indistinguishable from that convention. Publication therefore also requires the current mode
 * in the enumerated list, identified reads require coherent repetitions, and lease resolution
 * revalidates target membership and fresh native bytes before any write.
 */
internal sealed interface Win32DisplayEnumerationResult {
    data object Mode : Win32DisplayEnumerationResult
    data object End : Win32DisplayEnumerationResult
    data class Error(val code: Int) : Win32DisplayEnumerationResult
}

/** Native display primitives behind an injectable port, provable without Windows. */
internal interface Win32DisplayNativePort {
    /** EnumDisplayMonitors; calls [onMonitor] per HMONITOR during the synchronous walk. */
    fun enumMonitors(onMonitor: (Long) -> Unit): Boolean

    /** GetMonitorInfoW into a MONITORINFOEXW-sized buffer of [cbSize] bytes. */
    fun monitorInfo(hmonitor: Long, buffer: MemorySegment, cbSize: Int): Boolean

    /** GetDpiForMonitor (MDT_EFFECTIVE_DPI); writes dpiX/dpiY, false when unsupported. */
    fun dpiForMonitor(hmonitor: Long, dpiOut: MemorySegment): Boolean

    /** EnumDisplaySettingsExW; [indexOrCurrent] is an index or ENUM_CURRENT_SETTINGS. */
    fun enumSettings(
        device: String,
        indexOrCurrent: Int,
        devmode: MemorySegment,
    ): Win32DisplayEnumerationResult

    fun lastError(): Int

    companion object {
        // The enumeration callback is a process-lifetime stub; the collector travels
        // through a thread local because the walk is synchronous and thread-confined.
        private val collector = ThreadLocal<((Long) -> Unit)?>()
        private val stub: MemorySegment by lazy {
            val descriptor = FunctionDescriptor.of(
                ValueLayout.JAVA_INT,
                ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS, ValueLayout.ADDRESS,
            )
            val dispatcher = MethodHandles.lookup().findStatic(
                Win32DisplayNativePort::class.java, "enumDispatch",
                MethodType.methodType(
                    Int::class.javaPrimitiveType,
                    MemorySegment::class.java, MemorySegment::class.java,
                    MemorySegment::class.java, MemorySegment::class.java,
                ),
            )
            Linker.nativeLinker().upcallStub(dispatcher, descriptor, Arena.global())
        }

        @JvmStatic
        public fun enumDispatch(
            monitor: MemorySegment,
            hdc: MemorySegment,
            rect: MemorySegment,
            data: MemorySegment,
        ): Int {
            collector.get()?.invoke(monitor.address())
            return 1 // TRUE: continue the walk
        }

        val native: Win32DisplayNativePort = object : Win32DisplayNativePort {
            override fun enumMonitors(onMonitor: (Long) -> Unit): Boolean {
                collector.set(onMonitor)
                try {
                    return EnumDisplayMonitors(MemorySegment.NULL, MemorySegment.NULL, stub, 0L) != 0
                } finally {
                    collector.set(null)
                }
            }

            override fun monitorInfo(hmonitor: Long, buffer: MemorySegment, cbSize: Int): Boolean =
                GetMonitorInfoW(MemorySegment.ofAddress(hmonitor), buffer) != 0

            override fun dpiForMonitor(hmonitor: Long, dpiOut: MemorySegment): Boolean =
                GetDpiForMonitor(
                    MemorySegment.ofAddress(hmonitor),
                    MONITOR_DPI_TYPE.fromValue(Win32DisplayFlags.MDT_EFFECTIVE_DPI.toLong())!!,
                    dpiOut,
                    dpiOut.asSlice(4),
                ) == 0

            override fun enumSettings(
                device: String,
                indexOrCurrent: Int,
                devmode: MemorySegment,
            ): Win32DisplayEnumerationResult {
                Arena.ofConfined().use { arena ->
                    val wide = arena.allocate((device.length + 1L) * 2L, 2)
                    device.forEachIndexed { index, character ->
                        wide.set(ValueLayout.JAVA_CHAR, index * 2L, character)
                    }
                    wide.set(ValueLayout.JAVA_CHAR, device.length * 2L, '\u0000')
                    SetLastError(0)
                    val mode = EnumDisplaySettingsExW(wide, indexOrCurrent, devmode, 0) != 0
                    val error = if (mode) 0 else GetLastError()
                    return when {
                        mode -> Win32DisplayEnumerationResult.Mode
                        error == 0 || error == Win32Displays.ERROR_NO_MORE_ITEMS ->
                            Win32DisplayEnumerationResult.End
                        else -> Win32DisplayEnumerationResult.Error(error)
                    }
                }
            }

            override fun lastError(): Int = GetLastError()
        }
    }
}
/**
 * Managed multi-monitor inventory. One snapshot call enumerates every monitor
 * synchronously and copies everything into scalars: bounds and work area from
 * GetMonitorInfoW, per-monitor scale from GetDpiForMonitor (MDT_EFFECTIVE_DPI),
 * modes from EnumDisplaySettingsExW walked from index 0 until the first miss,
 * with overflow rejected instead of truncated. A monitor whose scale or modes cannot be read fails the whole
 * snapshot with a typed code instead of being published with approximated
 * values. Thread-confined to the calling thread; the enumeration callback
 * carries no application state and is revoked after use.
 */
public class Win32Displays private constructor(private val port: Win32DisplayNativePort) {

    public companion object {
        internal const val HIGHCONTRAST_BYTE_SIZE: Long = 8 // sizeof(HIGHCONTRAST): UINT cbSize + DWORD dwFlags
        internal const val CCHDEVICENAME: Int = 32
        internal const val MONITORINFOEXW_BYTE_SIZE: Long = 104
        internal const val RC_MONITOR_OFFSET: Long = 4
        internal const val RC_WORK_OFFSET: Long = 20
        internal const val FLAGS_OFFSET: Long = 36
        internal const val SZ_DEVICE_OFFSET: Long = 40
        internal const val DEVMODE_SIZE_OFFSET: Long = 68
        internal val DEVMODE_PELSW_OFFSET: Long =
            _devicemodeW.layout.byteOffset(MemoryLayout.PathElement.groupElement("dmPelsWidth"))
        internal val DEVMODE_PELSH_OFFSET: Long =
            _devicemodeW.layout.byteOffset(MemoryLayout.PathElement.groupElement("dmPelsHeight"))
        internal val DEVMODE_HZ_OFFSET: Long =
            _devicemodeW.layout.byteOffset(MemoryLayout.PathElement.groupElement("dmDisplayFrequency"))
        internal val DEVMODE_BITS_OFFSET: Long =
            _devicemodeW.layout.byteOffset(MemoryLayout.PathElement.groupElement("dmBitsPerPel"))
        internal const val MAX_MODES: Int = 65536
        private const val MAX_IDENTITY_ATTEMPTS = 3
        private const val ERROR_INVALID_DATA = 13
        internal const val ERROR_GEN_FAILURE = 31
        internal const val ERROR_NO_MORE_ITEMS = 259
        internal const val E_NO_DISPLAYS: Int = -2147024895 // Retained for ABI compatibility; empty reads no longer throw it.
        internal const val E_SCALE_UNAVAILABLE: Int = -2147024894 // HRESULT_FROM_WIN32(ERROR_NOT_FOUND)

        /** Assembles the full monitor inventory; requires Windows. */
        public fun snapshot(): List<Win32DisplaySnapshotValue> {
            check(Win32ControlWindow.isSupported()) {
                "Win32 display enumeration requires Windows; this platform (" +
                    System.getProperty("os.name") + ") is unsupported - no native library was loaded."
            }
            init()
            return snapshot(Win32DisplayNativePort.native)
        }

        /**
         * Assembles an immutable inventory only when repeated QDC/GDI reads are coherent and
         * every active monitor has one unambiguous device-interface identity. Clone, incomplete,
         * duplicate and changing topologies are refused. Only wholly inactive database entries are
         * excluded from a non-empty active join. Empty inventory requires zero QDC paths, topology
         * zero and two consecutive coherent empty reads. These checks detect readback races; they
         * do not certify physical hotplug or prove that an ABA transition cannot occur between calls.
         */
        @JvmStatic
        public fun snapshotWithIdentities(): List<Win32IdentifiedDisplaySnapshot> {
            check(Win32ControlWindow.isSupported()) { "Win32 display identities require Windows" }
            init()
            return snapshotWithIdentitiesForTesting(
                readDisplays = { snapshot() },
                readPaths = { Win32DisplayConfig.snapshotCurrentDatabase() },
            )
        }

        internal fun snapshotWithIdentitiesForTesting(
            readDisplays: () -> List<Win32DisplaySnapshotValue>,
            readPaths: () -> Win32DisplayConfigRead,
        ): List<Win32IdentifiedDisplaySnapshot> {
            var stableEmpty = false
            var lastFailure: Throwable? = null
            repeat(MAX_IDENTITY_ATTEMPTS) {
                lastFailure = null
                try {
                    val before = readPaths()
                    val firstDisplays = readDisplays().also { displays ->
                        ensureUniqueModeKeys(displays)
                    }
                    val middle = readPaths()
                    val secondDisplays = readDisplays().also { displays ->
                        ensureUniqueModeKeys(displays)
                    }
                    val after = readPaths()
                    if (!samePaths(before, middle) || !samePaths(middle, after) ||
                        !sameDisplays(firstDisplays, secondDisplays)
                    ) {
                        stableEmpty = false
                        return@repeat
                    }
                    val joined = joinIdentities(secondDisplays, after)
                    if (joined == null) {
                        stableEmpty = false
                        return@repeat
                    }
                    if (joined.isNotEmpty()) return joined
                    if (stableEmpty) return joined
                    stableEmpty = true
                } catch (error: Win32DisplayException) {
                    stableEmpty = false
                    lastFailure = error
                } catch (error: Win32DisplayConfigException) {
                    stableEmpty = false
                    lastFailure = error
                }
            }
            throw Win32DisplayIdentityException(
                "QDC/GDI display identities were missing, ambiguous or changed during readback",
                lastFailure,
            )
        }

        /** Returns null without publishing partial identities when the active one-to-one join is not exact. */
        internal fun joinIdentities(
            displays: List<Win32DisplaySnapshotValue>,
            read: Win32DisplayConfigRead,
        ): List<Win32IdentifiedDisplaySnapshot>? {
            ensureUniqueModeKeys(displays)
            val activePaths = ArrayList<Win32DisplayConfigPathObservation>(read.paths.size)
            val sourceEndpoints = HashSet<Pair<Long, Int>>()
            val targetEndpoints = HashSet<Pair<Long, Int>>()
            for (observation in read.paths) {
                val path = observation.path
                if (!sourceEndpoints.add(path.sourceAdapterId to path.sourceId) ||
                    !targetEndpoints.add(path.targetAdapterId to path.targetId)
                ) {
                    return null
                }
                val whollyInactive = path.pathFlags and DISPLAYCONFIG_PATH_ACTIVE == 0 &&
                    path.sourceStatusFlags and DISPLAYCONFIG_SOURCE_IN_USE == 0 &&
                    path.targetStatusFlags and DISPLAYCONFIG_TARGET_IN_USE == 0
                if (whollyInactive) continue
                if (!path.targetAvailable ||
                    path.pathFlags and DISPLAYCONFIG_PATH_ACTIVE == 0 ||
                    path.sourceStatusFlags and DISPLAYCONFIG_SOURCE_IN_USE == 0 ||
                    path.targetStatusFlags and DISPLAYCONFIG_TARGET_IN_USE == 0
                ) {
                    return null
                }
                activePaths += observation
            }

            if (displays.isEmpty() || activePaths.isEmpty()) {
                return if (displays.isEmpty() && read.paths.isEmpty() && read.topologyId == 0) {
                    emptyList()
                } else {
                    null
                }
            }
            val identifiableTopologies = setOf(
                DISPLAYCONFIG_TOPOLOGY_INTERNAL,
                DISPLAYCONFIG_TOPOLOGY_EXTEND,
                DISPLAYCONFIG_TOPOLOGY_EXTERNAL,
            )
            if (read.topologyId !in identifiableTopologies) return null

            val pathsBySource = HashMap<String, String>()
            val identities = HashSet<String>()
            val cloneGroups = HashSet<Int>()
            for (observation in activePaths) {
                val path = observation.path
                val source = canonicalOrNull(observation.sourceDeviceName) ?: return null
                val identity = canonicalOrNull(path.monitorDevicePath) ?: return null
                if (!identities.add(identity) || pathsBySource.containsKey(source)) return null
                val cloneGroup = path.sourceCloneGroupId
                if (cloneGroup != null && cloneGroup != DISPLAYCONFIG_PATH_CLONE_GROUP_INVALID &&
                    !cloneGroups.add(cloneGroup)
                ) {
                    return null
                }
                pathsBySource[source] = identity
            }
            if (pathsBySource.size != displays.size) return null

            val joinedDisplays = ArrayList<Win32IdentifiedDisplaySnapshot>(displays.size)
            val displaySources = HashSet<String>()
            val displayMonitors = HashSet<Long>()
            val usedIdentities = HashSet<String>()
            for (display in displays) {
                if (!displayMonitors.add(display.monitor)) return null
                val source = canonicalOrNull(display.deviceName) ?: return null
                if (!displaySources.add(source)) return null
                val identity = pathsBySource[source] ?: return null
                if (!usedIdentities.add(identity)) return null
                joinedDisplays += Win32IdentifiedDisplaySnapshot.from(display, identity)
            }
            return java.util.List.copyOf(joinedDisplays)
        }

        private fun samePaths(first: Win32DisplayConfigRead, second: Win32DisplayConfigRead): Boolean =
            first.topologyId == second.topologyId &&
                first.paths.groupingBy { it }.eachCount() == second.paths.groupingBy { it }.eachCount()

        private fun sameDisplays(
            first: List<Win32DisplaySnapshotValue>,
            second: List<Win32DisplaySnapshotValue>,
        ): Boolean = first.groupingBy { displayFingerprint(it) }.eachCount() ==
            second.groupingBy { displayFingerprint(it) }.eachCount()

        private fun displayFingerprint(display: Win32DisplaySnapshotValue): DisplayFingerprint =
            DisplayFingerprint(
                monitor = display.monitor,
                deviceName = display.deviceName,
                primary = display.primary,
                left = display.left,
                top = display.top,
                right = display.right,
                bottom = display.bottom,
                workLeft = display.workLeft,
                workTop = display.workTop,
                workRight = display.workRight,
                workBottom = display.workBottom,
                scale = display.scale,
                modes = display.modes.map {
                    ModeFingerprint(it.key, it.width, it.height, it.hz, it.bits)
                },
                current = display.current?.let {
                    ModeFingerprint(it.key, it.width, it.height, it.hz, it.bits)
                },
            )

        private data class ModeFingerprint(
            val key: Long,
            val width: Int,
            val height: Int,
            val hz: Int,
            val bits: Int,
        )

        private data class DisplayFingerprint(
            val monitor: Long,
            val deviceName: String?,
            val primary: Boolean,
            val left: Int,
            val top: Int,
            val right: Int,
            val bottom: Int,
            val workLeft: Int,
            val workTop: Int,
            val workRight: Int,
            val workBottom: Int,
            val scale: Double,
            val modes: List<ModeFingerprint>,
            val current: ModeFingerprint?,
        )

        private fun canonicalOrNull(value: String?): String? = try {
            if (value.isNullOrBlank()) null else Win32DisplayIdentity.canonical(value)
        } catch (_: IllegalArgumentException) {
            null
        }

        internal fun snapshot(port: Win32DisplayNativePort): List<Win32DisplaySnapshotValue> {
            Arena.ofConfined().use { arena ->
                val collected = ArrayList<Long>()
                val failed = arrayOfNulls<Throwable>(1)
                if (!port.enumMonitors(onMonitor = { monitor ->
                        try { collected += monitor } catch (failure: Throwable) { failed[0] = failure }
                    }) || failed[0] != null) {
                    throw Win32DisplayException(port.lastError())
                }
                return collected.map { monitor -> copyMonitor(port, arena, monitor) }.also { displays ->
                ensureUniqueModeKeys(displays)
            }
            }
        }

        private fun copyMonitor(port: Win32DisplayNativePort, arena: Arena, monitor: Long): Win32DisplaySnapshotValue {
            val info = arena.allocate(MONITORINFOEXW_BYTE_SIZE, 4)
            info.set(ValueLayout.JAVA_INT, 0, MONITORINFOEXW_BYTE_SIZE.toInt())
            if (!port.monitorInfo(monitor, info, MONITORINFOEXW_BYTE_SIZE.toInt())) {
                throw Win32DisplayException(port.lastError())
            }
            val dpi = arena.allocate(8, 4)
            if (!port.dpiForMonitor(monitor, dpi)) throw Win32DisplayException(E_SCALE_UNAVAILABLE)
            val dpiX = dpi.get(ValueLayout.JAVA_INT, 0)
            if (dpiX <= 0) throw Win32DisplayException(E_SCALE_UNAVAILABLE)

            val device = readDeviceName(info)
            val primary = info.get(ValueLayout.JAVA_INT, FLAGS_OFFSET) and
                Win32DisplayFlags.MONITORINFOF_PRIMARY != 0
            val current = checkNotNull(
                readMode(port, device, Win32DisplayFlags.ENUM_CURRENT_SETTINGS, arena, modeKey(monitor, -1)),
            )
            val modes = readEnumeratedModes { index ->
                readMode(port, device, index, arena, modeKey(monitor, index))
            }
            if (modes.none { mode ->
                    mode.width == current.width && mode.height == current.height &&
                        mode.hz == current.hz && mode.bits == current.bits
                }
            ) {
                throw Win32DisplayException(ERROR_GEN_FAILURE)
            }
            return Win32DisplaySnapshotValue(
                monitor = monitor,
                left = info.get(ValueLayout.JAVA_INT, RC_MONITOR_OFFSET),
                top = info.get(ValueLayout.JAVA_INT, RC_MONITOR_OFFSET + 4),
                right = info.get(ValueLayout.JAVA_INT, RC_MONITOR_OFFSET + 8),
                bottom = info.get(ValueLayout.JAVA_INT, RC_MONITOR_OFFSET + 12),
                workLeft = info.get(ValueLayout.JAVA_INT, RC_WORK_OFFSET),
                workTop = info.get(ValueLayout.JAVA_INT, RC_WORK_OFFSET + 4),
                workRight = info.get(ValueLayout.JAVA_INT, RC_WORK_OFFSET + 8),
                workBottom = info.get(ValueLayout.JAVA_INT, RC_WORK_OFFSET + 12),
                scale = dpiX / 96.0,
                modes = java.util.List.copyOf(modes),
                current = current,
            ).also { snapshot ->
                snapshot.deviceName = device.ifEmpty { null }
                snapshot.primary = primary
            }
        }

        private fun readMode(
            port: Win32DisplayNativePort,
            device: String,
            indexOrCurrent: Int,
            arena: Arena,
            key: Long,
        ): Win32DisplayModeValue? {
            val devmode = _devicemodeW.allocate(arena)
            devmode.set(ValueLayout.JAVA_SHORT, DEVMODE_SIZE_OFFSET, _devicemodeW.byteSize.toShort())
            when (val result = port.enumSettings(device, indexOrCurrent, devmode)) {
                Win32DisplayEnumerationResult.Mode -> Unit
                Win32DisplayEnumerationResult.End -> {
                    if (indexOrCurrent == Win32DisplayFlags.ENUM_CURRENT_SETTINGS ||
                        indexOrCurrent == 0
                    ) {
                        throw Win32DisplayException(ERROR_GEN_FAILURE)
                    }
                    return null
                }
                is Win32DisplayEnumerationResult.Error -> {
                    throw Win32DisplayException(result.code.takeIf { it != 0 } ?: ERROR_GEN_FAILURE)
                }
            }
            return Win32DisplayModeValue(
                key = key,
                width = devmode.get(ValueLayout.JAVA_INT, DEVMODE_PELSW_OFFSET),
                height = devmode.get(ValueLayout.JAVA_INT, DEVMODE_PELSH_OFFSET),
                hz = devmode.get(ValueLayout.JAVA_INT, DEVMODE_HZ_OFFSET),
                bits = devmode.get(ValueLayout.JAVA_INT, DEVMODE_BITS_OFFSET),
            )
        }

        private fun readDeviceName(info: MemorySegment): String {
            val characters = ArrayList<Char>(CCHDEVICENAME)
            var terminated = false
            for (index in 0 until CCHDEVICENAME) {
                val character = info.get(ValueLayout.JAVA_CHAR, SZ_DEVICE_OFFSET + index * 2L)
                if (character == '\u0000') {
                    terminated = true
                    break
                }
                characters += character
            }
            if (!terminated) throw Win32DisplayException(ERROR_INVALID_DATA)
            return characters.joinToString("")
        }

        /** Reads until the first missing index and rejects overflow instead of truncating the inventory. */
        internal fun <T> readEnumeratedModes(read: (Int) -> T?): List<T> {
            val modes = ArrayList<T>()
            var index = 0
            while (true) {
                val mode = read(index) ?: return modes
                if (index == MAX_MODES) {
                    throw Win32DisplayException(ERROR_GEN_FAILURE)
                }
                modes += mode
                index++
            }
        }

        /**
         * Packs the significant Windows 32-bit monitor handle and the full index into 64 bits.
         * Zero- and sign-extended handles share one canonical key; other handle forms are refused.
         * This identifies an index on a native handle, not a presence incarnation; identified
         * snapshots remain responsible for detection of handle reuse across monitor presences.
         */
        internal fun modeKey(monitor: Long, index: Int): Long {
            val low = monitor.toInt()
            val unsigned = low.toLong() and 0xffffffffL
            val signed = low.toLong()
            if (monitor != unsigned && monitor != signed) {
                throw Win32DisplayException(ERROR_INVALID_DATA)
            }
            return (signed shl 32) or (index.toLong() and 0xffffffffL)
        }

        private fun ensureUniqueModeKeys(displays: List<Win32DisplaySnapshotValue>) {
            val monitorsByKey = HashMap<Long, Long>()
            fun register(mode: Win32DisplayModeValue, monitor: Long) {
                val previous = monitorsByKey.putIfAbsent(mode.key, monitor)
                if (previous != null) {
                    throw Win32DisplayException(ERROR_INVALID_DATA)
                }
            }
            for (display in displays) {
                display.modes.forEach { mode -> register(mode, display.monitor) }
                display.current?.let { mode -> register(mode, display.monitor) }
            }
        }
    }
}
