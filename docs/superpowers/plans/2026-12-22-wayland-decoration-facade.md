# Wayland Decoration Facade Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Add a managed xdg-decoration v1 facade to `kffi-wayland`, prove SSD negotiation before the first buffer on sway, and destroy decoration proxies in protocol order.

**Architecture:** `WaylandClient` owns one cached `zxdg_decoration_manager_v1` and creates `WaylandToplevelDecoration` objects for existing `WaylandToplevel`s. Each decoration owns its configure listener and destructor; the client destroys the cached manager immediately before disconnect. The implementation uses the existing generated interface metadata and marshal handles, without regenerating bindings.

**Tech Stack:** Kotlin 2.5.0, JVM 25, Panama FFM, `libwayland-client`, sway 1.9, JUnit 5, Gradle 9.7.

## Global Constraints

- Repository: `/Users/chaos/workspace/kadre-dig/worktrees/kffi-destruction`.
- Branch: `feat/wayland-decoration-facade`, based on `origin/master` (`a859d7c`).
- Spec: `/Users/chaos/workspace/kadre-dig/worktrees/wayland/docs/superpowers/specs/2026-12-22-wayland-ssd-decoration-design.md`.
- Target xdg-decoration **v1** only. Call `set_mode`; never call `unset_mode` and do not regenerate `WaylandProtocolInterfaces.kt` or other generated files.
- `createToplevelDecoration` returns `null` when the manager is absent and prints one warning per client. It must not turn an optional decoration into a window-creation failure.
- Install the decoration listener before any dispatch that can deliver its configure. The manager-binding roundtrip happens before proxy creation, never between proxy creation and listener installation.
- Close each decoration before its toplevel. `WaylandClient.close()` destroys the cached manager before `wl_display_disconnect`.
- Do not claim an ABI dump or ABI plugin for kffi; none is configured.
- Follow `CONTRIBUTING.md`: linear history, Conventional Commits with an allowed scope (`shared` here), no agent identity or agent co-author.
- The user handles pull-request merge and snapshot publication. Do not publish artifacts.

---

### Task 1: Define the decoration mode mapping

**Files:**
- Create: `kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandDecoration.kt`
- Create: `kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/managed/WaylandDecorationTest.kt`

**Interfaces:**
- Consumes: existing `XDG_TOPLEVEL_DECORATION_MODE_CLIENT_SIDE` and `XDG_TOPLEVEL_DECORATION_MODE_SERVER_SIDE` constants.
- Produces: `WaylandDecorationMode.ClientSide`, `WaylandDecorationMode.ServerSide`, and internal `fromWire(Int): WaylandDecorationMode?` for Task 2.

- [ ] **Step 1: Write the failing mapping test**

```kotlin
package org.graphiks.kffi.wayland.managed

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WaylandDecorationTest {
    @Test
    fun mapsOnlyTheTwoVersionOneModes() {
        assertEquals(WaylandDecorationMode.ClientSide, WaylandDecorationMode.fromWire(1))
        assertEquals(WaylandDecorationMode.ServerSide, WaylandDecorationMode.fromWire(2))
        assertNull(WaylandDecorationMode.fromWire(0))
        assertNull(WaylandDecorationMode.fromWire(3))
    }
}
```

- [ ] **Step 2: Run it and confirm the expected red**

Run: `./gradlew :kffi-wayland:jvmTest --tests 'org.graphiks.kffi.wayland.managed.WaylandDecorationTest' --rerun-tasks`

Expected: FAIL because `WaylandDecorationMode` does not exist.

- [ ] **Step 3: Implement the minimal enum**

Put this in `WaylandDecoration.kt`:

```kotlin
package org.graphiks.kffi.wayland.managed

import org.graphiks.kffi.wayland.XDG_TOPLEVEL_DECORATION_MODE_CLIENT_SIDE
import org.graphiks.kffi.wayland.XDG_TOPLEVEL_DECORATION_MODE_SERVER_SIDE

public enum class WaylandDecorationMode(internal val wireValue: Int) {
    ClientSide(XDG_TOPLEVEL_DECORATION_MODE_CLIENT_SIDE),
    ServerSide(XDG_TOPLEVEL_DECORATION_MODE_SERVER_SIDE),
    ;

    internal companion object {
        internal fun fromWire(value: Int): WaylandDecorationMode? =
            entries.firstOrNull { mode -> mode.wireValue == value }
    }
}
```

- [ ] **Step 4: Run the test and confirm green**

Run the same command as Step 2. Expected: PASS, one test, no failure.

- [ ] **Step 5: Commit**

```bash
git add kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandDecoration.kt \
  kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/managed/WaylandDecorationTest.kt
git commit -m "feat(shared): add Wayland decoration modes"
```

---

### Task 2: Add the managed decoration and client factory

**Files:**
- Modify: `kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandDecoration.kt`
- Modify: `kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandClient.kt`
- Modify: `kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandClientIntegrationTest.kt`
- Modify: `kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandDestructionWireProbe.kt`

**Interfaces:**
- Consumes: `WaylandDecorationMode` from Task 1, `ManagedProxy`, `WindowingFactory`, and `WaylandProxyLifecycle`.
- Produces a member of `WaylandClient` and the following decoration type:

```kotlin
public fun createToplevelDecoration(
    toplevel: WaylandToplevel,
): WaylandToplevelDecoration?

public class WaylandToplevelDecoration internal constructor(
    private val arena: Arena,
    internal val proxy: MemorySegment,
    private val lock: Any,
) : AutoCloseable {
    public val proxyAddress: Long
    public fun setMode(mode: WaylandDecorationMode)
    public fun addConfigureListener(
        onConfigure: (WaylandDecorationMode) -> Unit,
        onFailure: (Throwable) -> Unit = {},
    ): WaylandSurfaceListener
    override fun close()
}
```

- [ ] **Step 1: Write the integration proof before the facade**

Add `import org.graphiks.kffi.wayland.managed.WaylandDecorationMode` to `WaylandClientIntegrationTest.kt` and `WaylandDestructionWireProbe.kt`. Add this test to `WaylandClientIntegrationTest.kt`, using its existing `requireCompositorEnvironment()`:

```kotlin
@Test
fun managedToplevelDecorationNegotiatesServerSideBeforeAttach() {
    requireCompositorEnvironment()
    val client = assertNotNull(WaylandClient.connect())
    client.use {
        val surface = it.createSurface()
        val xdg = it.createXdgSurface(surface)
        val toplevel = it.createToplevel(xdg)
        val events = java.util.Collections.synchronizedList(mutableListOf<String>())
        val serials = java.util.Collections.synchronizedList(mutableListOf<Int>())
        val modes = java.util.Collections.synchronizedList(mutableListOf<WaylandDecorationMode>())
        val failures = java.util.Collections.synchronizedList(mutableListOf<Throwable>())
        toplevel.addEventsListener(
            onConfigure = { _, _, _ -> events += "toplevel" },
            onClose = {},
            onFailure = { failure -> failures += failure },
        )
        xdg.addConfigureListener(
            onConfigure = { serial ->
                serials += serial
                events += "xdg:$serial"
            },
            onFailure = { failure -> failures += failure },
        )
        val decoration = assertNotNull(it.createToplevelDecoration(toplevel))
        decoration.addConfigureListener(
            onConfigure = { mode ->
                modes += mode
                events += "decoration:$mode"
            },
            onFailure = { failure -> failures += failure },
        )
        decoration.setMode(WaylandDecorationMode.ServerSide)
        surface.commit()
        val deadline = System.nanoTime() + 10_000_000_000L
        while ((serials.isEmpty() || modes.none { mode -> mode == WaylandDecorationMode.ServerSide }) &&
            System.nanoTime() < deadline
        ) {
            assertTrue(it.roundtrip())
            Thread.sleep(25)
        }
        println("decoration wire order: $events")
        assertTrue(serials.isNotEmpty(), "no xdg configure: $events")
        assertTrue(modes.contains(WaylandDecorationMode.ServerSide), "no SSD configure: $events")
        val decorationIndex = events.indexOfFirst { event -> event.startsWith("decoration:") }
        val xdgIndex = events.indexOfFirst { event -> event.startsWith("xdg:") }
        assertTrue(
            decorationIndex >= 0 && xdgIndex >= 0 && decorationIndex < xdgIndex,
            "unexpected sway configure order: $events",
        )
        xdg.ackConfigure(serials.last())
        val buffer = it.createShmBuffer(64, 64)
        surface.attachAndCommit(buffer)
        assertTrue(it.roundtrip())
        assertFalse(it.hasError())
        assertTrue(failures.isEmpty(), "listener failures: $failures")
        buffer.close()
        decoration.close()
        decoration.close()
        toplevel.close()
        xdg.close()
        surface.close()
    }
}
```

The attach is deliberately after both configure assertions. On sway 1.9 the decoration configure must precede the xdg configure; any different order is a failure to investigate, not an assertion to weaken.

- [ ] **Step 2: Extend the destructor wire proof**

In `WaylandDestructionWireProbe.kt`, create the decoration immediately after `createToplevel`, call `setMode(ServerSide)`, and close it immediately before `toplevel.close()`:

```kotlin
val decoration = requireNotNull(it.createToplevelDecoration(toplevel))
decoration.setMode(WaylandDecorationMode.ServerSide)
// Existing buffer/seat setup stays unchanged.
// At destruction:
decoration.close()
toplevel.close()
xdg.close()
surface.close()
```

In `managedClosersEmitProtocolDestructorRequests`, insert this pair before the existing `xdg_toplevel@` pair:

```kotlin
"zxdg_toplevel_decoration_v1@" to ".destroy",
```

After the existing ordered assertions, add:

```kotlin
assertTrue(
    lines.any { line ->
        line.contains("zxdg_decoration_manager_v1@") && line.contains(".destroy")
    },
    "the client did not destroy its cached decoration manager; log=$log\n$output",
)
```

- [ ] **Step 3: Run the integration suite and confirm the expected red**

Run: `./scripts/docker-wayland-integration.sh`

Expected: FAIL at test compilation because `createToplevelDecoration` and `WaylandToplevelDecoration` do not exist. Do not implement the test by calling raw proxies; the missing managed facade is the red condition.

- [ ] **Step 4: Implement `WaylandToplevelDecoration`**

Add to `WaylandDecoration.kt`:

- An `AtomicBoolean` closed flag and a mutable listener list, following `WaylandToplevel`.
- `proxyAddress` as `proxy.address()`.
- `setMode` through `wlProxyMarshalFlagsUint`, opcode `XDG_TOPLEVEL_DECORATION_SET_MODE`, the proxy's real version from `wlProxyGetVersion`, and `mode.wireValue`.
- `addConfigureListener` with one upcall stub described by `FunctionDescriptor.ofVoid(ADDRESS, ADDRESS, JAVA_INT)`. Convert the integer with `WaylandDecorationMode.fromWire`; report an unknown value through `onFailure(WaylandWindowingException("unknown xdg-decoration mode: $mode"))` rather than invoking `onConfigure`.
- Install the stub with `WindowingFactory.installListener` and `WindowingFactory.upcallStub`; register the revocable `WaylandSurfaceListener` under the supplied lock.
- `close()` must be idempotent, revoke listeners, then call:

```kotlin
WaylandProxyLifecycle.destroy(proxy, XDG_TOPLEVEL_DECORATION_DESTROY)
```

Do not add `unsetMode`.

- [ ] **Step 5: Implement the client-owned manager and factory**

In `WaylandClient.kt` add:

```kotlin
private var decorationManager: ManagedProxy? = null
private var decorationUnavailableWarningPrinted: Boolean = false
```

Add the generated interface to `interfacePointer()`:

```kotlin
"zxdg_decoration_manager_v1" -> zxdg_decoration_manager_v1_interface
```

Add imports for `XDG_DECORATION_MANAGER_INTERFACE_NAME`, `XDG_DECORATION_MANAGER_GET_TOPLEVEL_DECORATION`, `XDG_DECORATION_MANAGER_DESTROY`, `zxdg_decoration_manager_v1_interface`, and `zxdg_toplevel_decoration_v1_interface`.

Implement the factory with these exact marshal semantics:

```kotlin
public fun createToplevelDecoration(toplevel: WaylandToplevel): WaylandToplevelDecoration? {
    val manager = synchronized(lock) {
        decorationManager ?: bindGlobal(XDG_DECORATION_MANAGER_INTERFACE_NAME, maxVersion = 1).also {
            decorationManager = it
        }
    }
    if (manager == null) {
        synchronized(lock) {
            if (!decorationUnavailableWarningPrinted) {
                decorationUnavailableWarningPrinted = true
                System.err.println("kffi: zxdg_decoration_manager_v1 is not advertised; SSD is unavailable")
            }
        }
        return null
    }
    val marshal = requireHandle(wlProxyMarshalArrayFlags)
    return Arena.ofConfined().use { temp ->
        val args = temp.allocate(ValueLayout.ADDRESS, 2)
        args.set(ValueLayout.ADDRESS, 0, MemorySegment.NULL) // new_id slot
        args.set(ValueLayout.ADDRESS, 8, toplevel.proxy)
        val proxy = marshal.invoke(
            manager.proxy,
            XDG_DECORATION_MANAGER_GET_TOPLEVEL_DECORATION,
            zxdg_toplevel_decoration_v1_interface,
            manager.version,
            0,
            args,
        ) as MemorySegment
        WaylandToplevelDecoration(managedArena, proxy, managedLock)
    }
}
```

The `bindGlobal` roundtrip is before `get_toplevel_decoration`. Do not add a roundtrip after proxy creation; the caller installs the listener immediately after this function returns.

At the start of `WaylandClient.close()`, inside the existing `synchronized(lock)` block and before disconnect/arena destruction, add:

```kotlin
decorationManager?.let { manager ->
    WaylandProxyLifecycle.destroy(manager.proxy, XDG_DECORATION_MANAGER_DESTROY)
}
decorationManager = null
```

Update the class KDoc to state that consumers close decorations/windows before closing the client and that the client owns only the cached manager.

- [ ] **Step 6: Run unit and compositor-backed tests**

Run:

```bash
./gradlew :kffi-wayland:jvmTest --rerun-tasks
./scripts/docker-wayland-integration.sh
```

Expected: both PASS. The integration log contains the decoration configure before attach, ordered decoration/toplevel/xdg/surface destructors, and the manager destructor. If the wire order differs from sway 1.9's observed order, stop and investigate rather than deleting the assertion.

- [ ] **Step 7: Commit**

```bash
git add kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandDecoration.kt \
  kffi-wayland/src/jvmMain/kotlin/org/graphiks/kffi/wayland/managed/WaylandClient.kt \
  kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandClientIntegrationTest.kt \
  kffi-wayland/src/jvmTest/kotlin/org/graphiks/kffi/wayland/WaylandDestructionWireProbe.kt
git commit -m "feat(shared): add managed Wayland toplevel decorations"
```

---

### Task 3: Document and verify the complete kffi deliverable

**Files:**
- Modify: `CHANGELOG.md`

**Interfaces:**
- Consumes: the facade verified in Task 2.
- Produces: a mergeable kffi branch whose snapshot the user can publish for the kadre plan.

- [ ] **Step 1: Add the Unreleased/Added entry**

```markdown
- `kffi-wayland` adds `WaylandClient.createToplevelDecoration` and the managed
  `WaylandToplevelDecoration` facade for xdg-decoration v1. The client caches and
  destroys the manager, decoration listeners report typed client/server modes,
  and decoration destructors run before their toplevel. `unset_mode` (v2) is
  intentionally not exposed.
```

- [ ] **Step 2: Run the final verification**

```bash
./gradlew :kffi:jvmTest :kffi-wayland:jvmTest --rerun-tasks
./scripts/docker-wayland-integration.sh
git diff --check
```

Expected: all selected tests PASS and no whitespace errors. Confirm with `git diff origin/master --name-only` that no generated binding file changed.

- [ ] **Step 3: Commit the documentation**

```bash
git add CHANGELOG.md
git commit -m "docs(shared): document Wayland decoration facade"
```

- [ ] **Step 4: Hand off to the user**

Open the kffi PR with title `feat(shared): add managed Wayland toplevel decorations`, exactly one Type of Change checkbox, the required template headings, and the changelog/documentation decisions. After merge, the **user** runs the normal snapshot publication. The kadre plan starts only after `org.graphiks.kffi:wayland:1.0.0-SNAPSHOT` is visible from Maven Central's snapshot repository.
