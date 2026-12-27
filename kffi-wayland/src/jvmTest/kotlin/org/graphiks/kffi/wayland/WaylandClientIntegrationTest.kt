package org.graphiks.kffi.wayland

import java.lang.foreign.MemorySegment
import java.util.concurrent.atomic.AtomicBoolean
import org.graphiks.kffi.wayland.managed.CachedGlobalManager
import org.graphiks.kffi.wayland.managed.ManagedProxy
import org.graphiks.kffi.wayland.managed.VIEWPORTER_UNAVAILABLE_MESSAGE
import org.graphiks.kffi.wayland.managed.requirePositiveDestination
import org.graphiks.kffi.wayland.managed.WaylandClient
import org.graphiks.kffi.wayland.managed.WaylandDecorationMode
import org.graphiks.kffi.wayland.managed.WaylandScaleFactor
import org.graphiks.kffi.wayland.managed.WaylandShmBuffer
import org.graphiks.kffi.wayland.managed.WaylandSurface
import org.graphiks.kffi.wayland.managed.WaylandToplevel
import org.graphiks.kffi.wayland.managed.WaylandViewport
import org.graphiks.kffi.wayland.managed.WaylandWindowingException
import org.graphiks.kffi.wayland.managed.WaylandXdgSurface
import org.junit.jupiter.api.Assumptions.assumeTrue
import kotlin.test.Test
import kotlin.test.assertFailsWith
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertSame
import kotlin.test.assertTrue

/**
 * Integration proofs for the managed [WaylandClient] facade against a real
 * compositor. Same contract as [WaylandIntegrationTest]: the runner starts the
 * compositor and exports `WAYLAND_DISPLAY`/`XDG_RUNTIME_DIR` before invoking
 * this class (the `waylandIntegrationTest` task).
 */
class WaylandClientIntegrationTest {

    private fun requireCompositorEnvironment() {
        assumeTrue(
            System.getenv("KFFI_WAYLAND_INTEGRATION") == "1",
            "KFFI_WAYLAND_INTEGRATION must equal 1",
        )
        assumeTrue(
            !System.getenv("WAYLAND_DISPLAY").isNullOrBlank(),
            "WAYLAND_DISPLAY is missing; start the compositor runner first",
        )
        assumeTrue(
            !System.getenv("XDG_RUNTIME_DIR").isNullOrBlank(),
            "XDG_RUNTIME_DIR is missing; the test cannot locate the compositor socket",
        )
    }

    @Test
    fun twoLivePoolsSurviveAWakeupBurst() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            val first = it.createShmBuffer(64, 64)
            assertNotNull(first)
            val wake = org.graphiks.kffi.posix.PosixWakeup.open()
            wake.signal()
            wake.drain()
            wake.close()
            val second = it.createShmBuffer(32, 32)
            assertNotNull(second, "the pool marshal is corrupted after the wakeup syscalls")
            assertTrue(it.roundtrip())
            first.close()
            second.close()
        }
    }

    @Test
    fun twoPoolsWithoutAnyWakeup() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            val one = it.createShmBuffer(64, 64)
            assertNotNull(one)
            val two = it.createShmBuffer(32, 32)
            assertNotNull(two, "the second pool fails without any wakeup")
            assertTrue(it.roundtrip())
            one.close()
            two.close()
        }
    }

    @org.junit.jupiter.api.Disabled(
        "injection oracle pending: the seat capability path is proven at the wire " +
            "(virtual pointer attaches, capabilities(POINTER) arrives, the gated get_pointer goes out, " +
            "sway reports the device and keyboard focus) but sway headless never notifies pointer " +
            "focus to the client through either injection path (zwlr virtual pointer events, " +
            "swaymsg cursor move/press) — re-enable once the oracle uses a compositor that " +
            "delivers, or uinput",
    )
    @Test
    fun managedSeatDeliversCapabilitiesPointerAndKeyboardEvents() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            var seatName: Int? = null
            it.registry.addGlobalsListener(
                onGlobal = { name, interfaceName, _ ->
                    if (interfaceName == "wl_seat" && seatName == null) seatName = name
                },
            )
            assertTrue(it.roundtrip())
            assertNotNull(seatName, "the compositor advertises no wl_seat")

            val seat = it.bindSeat(seatName!!)
            assertNotNull(seat)
            seat.use { boundSeat ->
                var capabilities = 0
                val pointerEvents = ArrayList<org.graphiks.kffi.wayland.managed.WaylandPointerEvent>()
                boundSeat.addSeatListener(onCapabilities = { capabilities = it })
                boundSeat.addPointerListener { event -> pointerEvents.add(event) }
                boundSeat.addKeyboardListener { event -> }
                // map a surface first: pointer enter needs a surface under
                // the cursor, the injection would have nothing to deliver to.
                // The mapping recipe mirrors the handshake proof exactly —
                // including the intermediate roundtrips after each step.
                val surface = it.createSurface()
                val xdg = it.createXdgSurface(surface)
                val toplevel = it.createToplevel(xdg)
                client.roundtrip()
                toplevel.setTitle("kffi-seat-injection")
                client.roundtrip()
                toplevel.setAppId("org.graphiks.kffi.wayland.seat")
                client.roundtrip()
                val serials = java.util.Collections.synchronizedList(ArrayList<Int>())
                val entered = java.util.concurrent.atomic.AtomicBoolean(false)
                toplevel.addEventsListener(
                    onConfigure = { _, _, _ -> },
                    onClose = {},
                    onFailure = {},
                )
                xdg.addConfigureListener(onConfigure = { serial -> serials.add(serial) }, onFailure = {})
                surface.addEnterLeaveListener(
                    onEnter = { entered.set(true) },
                    onLeave = {},
                    onFailure = {},
                )
                surface.commit()
                assertTrue(serials.awaitFirst(client, 10_000), "surface never configured")
                val buffer = it.createShmBuffer(64, 64)
                val released = java.util.concurrent.CountDownLatch(1)
                buffer.addReleaseListener(onRelease = { released.countDown() })
                val pixels = buffer.content()
                for (index in 0 until 64 * 64) {
                    pixels.set(java.lang.foreign.ValueLayout.JAVA_INT, index.toLong() * 4, 0xFF3366AA.toInt())
                }
                xdg.ackConfigure(serials.last())
                val framed = java.util.concurrent.CountDownLatch(1)
                surface.addFrameListener(onFrame = { framed.countDown() }, onFailure = {})
                surface.attachAndCommit(buffer)
                val mapped = System.nanoTime() + 10_000_000_000L
                while (System.nanoTime() < mapped && !entered.get() && framed.count > 0L) {
                    client.roundtrip()
                    Thread.sleep(25)
                }
                assertTrue(
                    framed.count == 0L,
                    "surface never presented a frame (serials=${serials.size} caps=$capabilities " +
                        "hasError=${client.hasError()} pointerEvents=${pointerEvents.size})",
                )

                // a headless seat starts with no capability: the harness
                // attaches virtual devices, the capabilities event arrives,
                // the gated get_pointer/get_keyboard requests go out, and the
                // injected motion/button events flow back to this client
                assertTrue(client.roundtrip())

                // virtual pointer injection via the authored harness
                val pointerManager = client.bindVirtualPointerManager()
                assertNotNull(pointerManager, "sway does not expose zwlr_virtual_pointer_manager_v1")
                val virtualPointer = client.createVirtualPointer(pointerManager, boundSeat)
                assertNotNull(virtualPointer)

                val deadline = System.nanoTime() + 10_000_000_000L
                while (System.nanoTime() < deadline &&
                    capabilities and org.graphiks.kffi.wayland.managed.WaylandSeatCapabilities.POINTER == 0
                ) {
                    client.roundtrip()
                }
                assertTrue(
                    capabilities and org.graphiks.kffi.wayland.managed.WaylandSeatCapabilities.POINTER != 0,
                    "the virtual pointer never granted the pointer capability",
                )

                // compositor-side injection: swaymsg drives the seat cursor
                // (the roadmap oracle — the production mapper is never its
                // own oracle); the virtual pointer only granted the capability
                swaymsg("seat", "seat0", "cursor", "move", "320", "240")
                swaymsg("seat", "seat0", "cursor", "press", "button1")
                client.roundtrip()
                swaymsg("seat", "seat0", "cursor", "release", "button1")
                client.roundtrip()
                client.roundtrip()

                assertTrue(
                    pointerEvents.any { event -> event.kind == org.graphiks.kffi.wayland.managed.WaylandPointerEvent.Kind.Enter },
                    "no pointer enter after injection (${pointerEvents.size} events)",
                )
                assertTrue(
                    pointerEvents.any { event -> event.kind == org.graphiks.kffi.wayland.managed.WaylandPointerEvent.Kind.Button },
                    "no pointer button after injection",
                )
                assertTrue(
                    pointerEvents.any { event -> event.kind == org.graphiks.kffi.wayland.managed.WaylandPointerEvent.Kind.Frame },
                    "no pointer frame after injection",
                )
                buffer.close()
                toplevel.close()
                xdg.close()
                surface.close()
            }
        }
    }

    @Test
    fun managedDataDeviceBindsAndReleasesCleanly() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            var seatName: Int? = null
            var managerSeen = false
            it.registry.addGlobalsListener(
                onGlobal = { name, interfaceName, _ ->
                    if (interfaceName == "wl_seat" && seatName == null) seatName = name
                    if (interfaceName == "wl_data_device_manager") managerSeen = true
                },
            )
            client.roundtrip()
            assertNotNull(seatName, "no wl_seat announced")
            assertTrue(managerSeen, "sway does not expose wl_data_device_manager")
            val seat = it.bindSeat(seatName!!)
            assertNotNull(seat)
            val device = it.createDataDevice(seat!!)
            assertNotNull(device)
            device.use { dev ->
                val events = java.util.concurrent.CopyOnWriteArrayList<org.graphiks.kffi.wayland.managed.WaylandDataDeviceEvent>()
                dev.addListener { event -> events.add(event) }
                client.roundtrip()
                // the binding installs the listener and releases cleanly: no
                // protocol error, connection healthy. Drag events themselves
                // need an external drag source (the O3 oracle of kadre
                // phase 7); a selection event may already arrive on sway.
                assertTrue(!client.hasError(), "the data-device lifecycle must round-trip cleanly")
            }
        }
    }

    @Test
    fun managedTextInputLifecycleRoundTripsOnSway() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            var resolvedSeat: Int? = null
            var managerSeen = false
            it.registry.addGlobalsListener(
                onGlobal = { name, interfaceName, _ ->
                    if (interfaceName == "wl_seat" && resolvedSeat == null) resolvedSeat = name
                    if (interfaceName == "zwp_text_input_manager_v3") managerSeen = true
                },
            )
            client.roundtrip()
            assertNotNull(resolvedSeat, "no wl_seat announced")
            val seat = it.bindSeat(resolvedSeat!!)
            assertNotNull(seat)
            assertTrue(managerSeen, "sway does not expose zwp_text_input_manager_v3")
            if (!managerSeen) {
                // sway exposes text-input-v3 through the input-method
                // ecosystem; when absent the factory returns null — the
                // honest unsupported, never a crash
                return
            }
            val textInput = it.createTextInput(seat!!)
            assertNotNull(textInput)
            textInput.use { input ->
                var events = 0
                input.addListener { events += 1 }
                input.enable()
                input.setContentType(0, 0)
                input.commit()
                client.roundtrip()
                // state requests round-trip: no protocol error, connection
                // healthy (the enter event needs a focused surface, tracked
                // as the O3 oracle with the injection residual)
                assertTrue(!client.hasError(), "the text-input state requests must round-trip cleanly")
            }
        }
    }

    @Test
    fun managedToplevelOperationsRoundTripOnSway() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            // the seat listener must be registered before the first dispatch:
            // the registry burst is announced once (phase-4 lesson)
            var seatName: Int? = null
            it.registry.addGlobalsListener(
                onGlobal = { name, interfaceName, _ ->
                    if (interfaceName == "wl_seat" && seatName == null) seatName = name
                },
            )
            client.roundtrip()
            val seat = it.bindSeat(seatName!!)
            assertNotNull(seat)
            val surface = it.createSurface()
            val xdg = it.createXdgSurface(surface)
            val toplevel = it.createToplevel(xdg)
            val serials = java.util.Collections.synchronizedList(ArrayList<Int>())
            toplevel.addEventsListener(onConfigure = { _, _, _ -> }, onClose = {}, onFailure = {})
            xdg.addConfigureListener(onConfigure = { serial -> serials.add(serial) }, onFailure = {})
            toplevel.setTitle("toplevel-ops")
            toplevel.setMinSize(120, 90)
            toplevel.setMaxSize(800, 600)
            toplevel.setFullscreen()
            surface.commit()
            val deadline = System.nanoTime() + 10_000_000_000L
            while (serials.isEmpty() && System.nanoTime() < deadline) {
                client.roundtrip()
                Thread.sleep(25)
            }
            assertTrue(serials.isNotEmpty(), "no configure after the toplevel ops")
            // Serial validation is compositor-dependent: sway accepts a move
            // with an arbitrary serial once the surface is configured. The
            // binding-level contract is therefore proven as "the marshal
            // round-trips without killing the connection"; the eligibility
            // discipline (only serials from real native callbacks) is
            // enforced by the consumer, not the protocol here.
            xdg.ackConfigure(serials.last())
            client.roundtrip()
            toplevel.beginMove(seat!!, 0xDEAD)
            client.roundtrip()
            assertTrue(!client.hasError(), "the move marshal must round-trip cleanly")
            toplevel.close()
            xdg.close()
            surface.close()
        }
    }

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

    @Test
    fun managedOutputBindsAndDeliversStateAtDone() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            // the consumer must be registered BEFORE the first dispatch: the
            // registry burst is announced once and libwayland discards events
            // for a proxy without a listener
            var outputName: Int? = null
            it.registry.addGlobalsListener(
                onGlobal = { name, interfaceName, _ ->
                    if (interfaceName == "wl_output" && outputName == null) outputName = name
                },
            )
            assertTrue(it.roundtrip())
            assertNotNull(outputName, "the compositor advertises no wl_output")
            val output = it.bindOutput(outputName!!)
            assertNotNull(output)
            output.use { out ->
                var states = 0
                var last: org.graphiks.kffi.wayland.managed.WaylandOutputState? = null
                out.addListener(
                    onState = { state ->
                        states += 1
                        last = state
                    },
                )
                // outputs deliver their full state at bind; one roundtrip
                // suffices for sway to dispatch geometry/mode/scale + done
                assertTrue(it.roundtrip())
                assertTrue(states >= 1, "no output state delivered at done")
                val state = last!!
                assertTrue(state.scale >= 1, "scale must be >= 1")
                assertTrue(state.modes.isNotEmpty(), "modes must not be empty")
                assertTrue(state.currentModeIndex >= 0, "no current mode")
                assertTrue(state.name != null, "wl_output.name requires v4")
            }
        }
    }

    @Test
    fun managedOutputClampsBindToTheExactAdvertisedGlobal() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            var outputName: Int? = null
            var advertisedVersion: Int? = null
            it.registry.addGlobalsListener(
                onGlobal = { name, interfaceName, version ->
                    if (interfaceName == "wl_output" && outputName == null) {
                        outputName = name
                        advertisedVersion = version
                    }
                },
            )
            assertTrue(it.roundtrip())
            val name = assertNotNull(outputName, "the compositor advertises no wl_output")
            val advertised = assertNotNull(advertisedVersion)
            val output = assertNotNull(it.bindOutput(name, maxVersion = advertised + 1))
            var states = 0
            output.addListener(onState = { states += 1 })
            val negotiated = assertNotNull(wlProxyGetVersion).invoke(output.rawProxy) as Int
            val roundtrip = it.roundtrip()
            val hasError = it.hasError()

            assertEquals(
                advertised,
                negotiated,
                "bindOutput must clamp the exact global; roundtrip=$roundtrip hasError=$hasError",
            )
            assertTrue(roundtrip, "an over-version bind must not kill the display")
            assertFalse(hasError)
            assertTrue(states >= 1, "the clamped output must still deliver its state")
            if (negotiated >= 3) {
                output.close()
            }
        }
    }

    @Test
    fun managedOutputStillRespectsALowerMaxVersion() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            var outputName: Int? = null
            var advertisedVersion: Int? = null
            it.registry.addGlobalsListener(
                onGlobal = { name, interfaceName, version ->
                    if (interfaceName == "wl_output" && outputName == null) {
                        outputName = name
                        advertisedVersion = version
                    }
                },
            )
            assertTrue(it.roundtrip())
            val name = assertNotNull(outputName, "the compositor advertises no wl_output")
            val advertised = assertNotNull(advertisedVersion)
            val requested = minOf(2, advertised)
            val output = assertNotNull(it.bindOutput(name, maxVersion = requested))
            val negotiated = assertNotNull(wlProxyGetVersion).invoke(output.rawProxy) as Int

            assertEquals(requested, negotiated)
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
            // wl_output.release is v3+: close() is corrected separately. A v2
            // proxy is reclaimed by the client disconnect in this test.
            if (negotiated >= 3) {
                output.close()
            }
        }
    }

    @Test
    fun managedXdgRoleCanBeRecreatedAfterProtocolClose() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            val surface = it.createSurface()
            val xdg = it.createXdgSurface(surface)
            val toplevel = it.createToplevel(xdg)
            assertTrue(it.roundtrip())

            toplevel.close()
            toplevel.close()
            xdg.close()
            xdg.close()
            assertTrue(it.roundtrip())

            val replacement = it.createXdgSurface(surface)
            val recreated = it.roundtrip()
            val hasError = it.hasError()
            assertTrue(recreated, "the previous xdg role still exists server-side")
            assertFalse(hasError)

            replacement.close()
            replacement.close()
            surface.close()
            surface.close()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
        }
    }

    @Test
    fun managedOutputCloseBelowReleaseVersionKeepsDisplayHealthy() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            var outputName: Int? = null
            var advertisedVersion: Int? = null
            it.registry.addGlobalsListener(
                onGlobal = { name, interfaceName, version ->
                    if (interfaceName == "wl_output" && outputName == null) {
                        outputName = name
                        advertisedVersion = version
                    }
                },
            )
            assertTrue(it.roundtrip())
            val requested = minOf(2, assertNotNull(advertisedVersion))
            val output = assertNotNull(it.bindOutput(assertNotNull(outputName), maxVersion = requested))
            val negotiated = assertNotNull(wlProxyGetVersion).invoke(output.rawProxy) as Int
            assertEquals(requested, negotiated)

            output.close()
            output.close()
            val roundtrip = it.roundtrip()
            assertTrue(roundtrip, "wl_output.release must not be sent below v3")
            assertFalse(it.hasError())
        }
    }

    @Test
    fun managedDataDeviceUsesManagerVersionAndReleasesCleanly() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            var seatName: Int? = null
            var managerVersion: Int? = null
            it.registry.addGlobalsListener(
                onGlobal = { name, interfaceName, version ->
                    if (interfaceName == "wl_seat" && seatName == null) seatName = name
                    if (interfaceName == "wl_data_device_manager") managerVersion = version
                },
            )
            assertTrue(it.roundtrip())
            val seat = assertNotNull(it.bindSeat(assertNotNull(seatName)))
            val device = assertNotNull(it.createDataDevice(seat))
            val expected = minOf(assertNotNull(managerVersion), 3)
            val negotiated = assertNotNull(wlProxyGetVersion).invoke(device.proxy) as Int

            device.close()
            device.close()
            val roundtrip = it.roundtrip()
            val hasError = it.hasError()
            assertEquals(
                expected,
                negotiated,
                "get_data_device must inherit the manager version; roundtrip=$roundtrip hasError=$hasError",
            )
            assertTrue(roundtrip, "wl_data_device.release must be valid on the negotiated proxy")
            assertFalse(hasError)

            seat.close()
            seat.close()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
        }
    }

    @Test
    fun managedClosersEmitProtocolDestructorRequests() {
        requireCompositorEnvironment()
        val classpath = System.getProperty("kffi.wayland.testClasspath")
        val artifactDir = System.getProperty("kffi.wayland.defaultArtifactDir")
        assumeTrue(!classpath.isNullOrBlank(), "kffi.wayland.testClasspath is missing")
        assumeTrue(!artifactDir.isNullOrBlank(), "kffi.wayland.defaultArtifactDir is missing")
        val directory = java.nio.file.Paths.get(artifactDir.orEmpty())
        java.nio.file.Files.createDirectories(directory)
        val log = java.nio.file.Files.createTempFile(directory, "managed-destruction-", ".log")
        val javaExecutable = java.nio.file.Paths.get(System.getProperty("java.home"), "bin", "java").toString()
        val builder = ProcessBuilder(
            javaExecutable,
            "--enable-native-access=ALL-UNNAMED",
            "-cp",
            classpath.orEmpty(),
            "org.graphiks.kffi.wayland.WaylandDestructionWireProbe",
        )
        builder.environment()["WAYLAND_DEBUG"] = "1"
        builder.redirectErrorStream(true)
        builder.redirectOutput(log.toFile())
        val process = builder.start()
        val finished = process.waitFor(30, java.util.concurrent.TimeUnit.SECONDS)
        if (!finished) {
            process.destroyForcibly()
            process.waitFor(5, java.util.concurrent.TimeUnit.SECONDS)
        }
        val output = java.nio.file.Files.readString(log)
        assertTrue(finished, "wire probe timed out; log=$log\n$output")
        assertEquals(0, process.exitValue(), "wire probe failed; classpath=$classpath log=$log\n$output")

        val requests = listOf(
            "wl_buffer@" to ".destroy",
            "wl_shm_pool@" to ".destroy",
            "zxdg_toplevel_decoration_v1@" to ".destroy",
            "xdg_toplevel@" to ".destroy",
            "xdg_surface@" to ".destroy",
            "wl_surface@" to ".destroy",
            "wl_pointer@" to ".release",
            "wl_seat@" to ".release",
        )
        val lines = output.lines()
        val positions = requests.map { (owner, request) ->
            lines.indexOfFirst { line -> line.contains(owner) && line.contains(request) }
        }
        val missing = requests.filterIndexed { index, _ -> positions[index] < 0 }
        assertTrue(missing.isEmpty(), "missing destructor requests $missing; log=$log\n$output")
        assertTrue(
            positions.zipWithNext().all { (first, second) -> first < second },
            "destructor requests are out of order: $positions; log=$log",
        )
        assertTrue(
            lines.any { line ->
                line.contains("zxdg_decoration_manager_v1@") && line.contains(".destroy")
            },
            "the client did not destroy its cached decoration manager; log=$log\n$output",
        )
    }

    @Test
    fun managedClientConnectsAndCollectsRegistryGlobals() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            val globals = HashMap<String, Int>()
            val failures = ArrayList<Throwable>()
            val listener = it.registry.addGlobalsListener(
                onGlobal = { _, interfaceName, version -> globals[interfaceName] = version },
                onFailure = { failures.add(it) },
            )
            assertTrue(listener.isActive())
            assertTrue(it.roundtrip())
            assertTrue(globals.containsKey("wl_compositor"), "globals were $globals")
            assertTrue(globals.containsKey("xdg_wm_base"), "globals were $globals")
            assertFalse(failures.isNotEmpty())
            // revocation: no more consumer invocations, idempotent close
            assertTrue(listener.revoke())
            assertFalse(listener.revoke())
            listener.close()
            it.close()
            it.close()
        }
    }

    @Test
    fun connectWithUnknownSocketNameReturnsNull() {
        requireCompositorEnvironment()
        // a name the runner never publishes: the connection fails cleanly
        assertNotEquals(System.getenv("WAYLAND_DISPLAY"), "kadre-definitely-absent-socket")
        assertEquals(null, WaylandClient.connect("kadre-definitely-absent-socket"))
    }

    @Test
    fun revokedListenerStopsReceivingGlobals() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            val deliveries = AtomicBoolean(false)
            val listener = it.registry.addGlobalsListener(
                onGlobal = { _, _, _ -> deliveries.set(true) },
            )
            assertTrue(it.roundtrip())
            val sawGlobalsBeforeRevoke = deliveries.get()
            assertTrue(listener.revoke())
            deliveries.set(false)
            // a further roundtrip delivers nothing to the revoked listener
            assertTrue(it.roundtrip())
            assertFalse(deliveries.get())
            assertTrue(sawGlobalsBeforeRevoke || it.hasError().not())
        }
    }

    @Test
    fun managedWindowHandshakeMapsAShmBufferedSurface() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            val surface = it.createSurface()
            val xdg = it.createXdgSurface(surface)
            val toplevel = it.createToplevel(xdg)
            it.roundtrip()
            toplevel.setTitle("kffi-managed-window")
            it.roundtrip()
            toplevel.setAppId("org.graphiks.kffi.test")
            it.roundtrip()
            val configureSerials: kotlin.collections.MutableList<Int> = java.util.Collections.synchronizedList(ArrayList<Int>())
            val entered = java.util.concurrent.atomic.AtomicBoolean(false)
            val closed = java.util.concurrent.atomic.AtomicBoolean(false)
            val configureStates = java.util.Collections.synchronizedList(ArrayList<List<Int>>())
            toplevel.addEventsListener(
                onConfigure = { _, _, states ->
                    // le configure initial porte un tableau d'états vide : légal
                    configureStates.add(states)
                },
                onClose = { closed.set(true) },
                onFailure = { },
            )
            xdg.addConfigureListener(
                onConfigure = { serial -> configureSerials.add(serial) },
                onFailure = { },
            )
            surface.addEnterLeaveListener(
                onEnter = { entered.set(true) },
                onLeave = { },
                onFailure = { },
            )
            // handshake: initial commit without a buffer, then wait for configure
            // (dispatching explicitly: without a pump, events only arrive through roundtrips)
            surface.commit()
            assertTrue(configureSerials.awaitFirst(it, 10_000))
            val buffer = it.createShmBuffer(64, 64)
            val released = java.util.concurrent.CountDownLatch(1)
            buffer.addReleaseListener(onRelease = { released.countDown() })
            val pixels = buffer.content()
            for (index in 0 until 64 * 64) {
                pixels.set(java.lang.foreign.ValueLayout.JAVA_INT, index.toLong() * 4, 0xFF3366AA.toInt())
            }
            xdg.ackConfigure(configureSerials.last())
            val framed = java.util.concurrent.CountDownLatch(1)
            surface.addFrameListener(
                onFrame = { framed.countDown() },
                onFailure = { },
            )
            surface.attachAndCommit(buffer)
            // without a pump, events only arrive through explicit roundtrips
            val deadline = System.nanoTime() + 10_000_000_000L
            while (System.nanoTime() < deadline && !entered.get() && framed.count > 0L) {
                it.roundtrip()
                Thread.sleep(25)
            }
            // proof of mapping = the presentation frame fired; the missing
            // enter is tracked as a kffi diagnostic (see #116 discussion)
            assertTrue(
                framed.count == 0L,
                "surface did not map: serials=$configureSerials hasError=${it.hasError()} " +
                    "entered=${entered.get()} framed=${framed.count == 0L}",
            )
            buffer.close()
            toplevel.close()
            xdg.close()
            surface.close()
            it.close()
            it.close()
        }
    }

    /** Runs a swaymsg command against the compositor IPC socket. */
    private fun swaymsg(vararg command: String) {
        val runtime = System.getenv("XDG_RUNTIME_DIR") ?: return
        val socket = java.io.File(runtime).listFiles()
            ?.filter { it.name.startsWith("sway-ipc") }
            ?.maxByOrNull { it.lastModified() }
            ?: return
        val process = ProcessBuilder("swaymsg", "-s", socket.absolutePath, *command)
            .redirectErrorStream(true)
            .start()
        process.waitFor(5, java.util.concurrent.TimeUnit.SECONDS)
    }

    private fun kotlin.collections.MutableList<Int>.awaitFirst(
        client: org.graphiks.kffi.wayland.managed.WaylandClient,
        timeoutMillis: Long,
    ): Boolean {
        val deadline = System.nanoTime() + timeoutMillis * 1_000_000L
        while (isEmpty()) {
            if (System.nanoTime() > deadline) return false
            client.roundtrip()
            Thread.sleep(25)
        }
        return true
    }

    @Test
    fun zeroSizedShmBufferIsRejected() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            assertFailsWith<IllegalArgumentException> { it.createShmBuffer(0, 0) }
        }
    }

    @Test
    fun prepareReadCancelReadAndFlushStayCoherent() {
        requireCompositorEnvironment()
        val client = WaylandClient.connect()
        assertNotNull(client)
        client.use {
            assertEquals(0, it.prepareRead())
            it.cancelRead()
            assertTrue(it.flush() >= 0)
            assertFalse(it.hasError())
        }
    }

    /** Maps a 64x64 shm-backed toplevel for [surface] on HEADLESS-1 and returns its parts. */
    private data class MappedSurface(
        val surface: WaylandSurface,
        val xdg: WaylandXdgSurface,
        val toplevel: WaylandToplevel,
        val buffer: WaylandShmBuffer,
    )

    private fun WaylandClient.mapSurface(surface: WaylandSurface): MappedSurface {
        val xdg = createXdgSurface(surface)
        val toplevel = createToplevel(xdg)
        val serials = java.util.Collections.synchronizedList(ArrayList<Int>())
        toplevel.addEventsListener(onConfigure = { _, _, _ -> }, onClose = {}, onFailure = {})
        xdg.addConfigureListener(onConfigure = { serial -> serials.add(serial) }, onFailure = {})
        surface.commit()
        assertTrue(serials.awaitFirst(this, 10_000), "surface never configured")
        val buffer = createShmBuffer(64, 64)
        xdg.ackConfigure(serials.last())
        surface.attachAndCommit(buffer)
        assertTrue(roundtrip())
        return MappedSurface(surface, xdg, toplevel, buffer)
    }

    @Test
    fun managedFractionalScaleDuplicateFailsLocallyAndRecreateAfterClose() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            val surface = it.createSurface()
            val first = assertNotNull(it.createFractionalScale(surface))
            assertFailsWith<WaylandWindowingException> {
                it.createFractionalScale(surface)
            }
            // the local failure marshaled nothing: the connection stays healthy
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
            first.close()
            first.close() // idempotent
            val second = assertNotNull(
                it.createFractionalScale(surface),
                "creation after close must be permitted",
            )
            second.close()
            surface.close()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
        }
    }

    @Test
    fun managedFractionalScaleNewSurfaceGenerationAfterDestroyedSurface() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            val firstSurface = it.createSurface()
            val firstScale = assertNotNull(it.createFractionalScale(firstSurface))
            firstScale.close()
            firstSurface.close()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
            // a new surface generation — even if the native allocator recycles the
            // destroyed proxy's address — must not alias the previous registration
            val secondSurface = it.createSurface()
            val secondScale = assertNotNull(
                it.createFractionalScale(secondSurface),
                "a new surface generation must get its own fractional scale object",
            )
            assertFailsWith<WaylandWindowingException> {
                it.createFractionalScale(secondSurface)
            }
            secondScale.close()
            secondSurface.close()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
        }
    }

    @Test
    fun managedFractionalScaleDeliversNumerator180AtOutputScaleOnePointFive() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            val surface = it.createSurface()
            val scale = assertNotNull(it.createFractionalScale(surface))
            val numerators = java.util.Collections.synchronizedList(mutableListOf<UInt>())
            val failures = java.util.Collections.synchronizedList(mutableListOf<Throwable>())
            scale.addPreferredScaleListener(
                onScale = { factor -> numerators.add(factor.numerator) },
                onFailure = { failure -> failures.add(failure) },
            )
            val mapped = it.mapSurface(surface)
            try {
                swaymsg("output", "HEADLESS-1", "scale", "1.5")
                val deadline = System.nanoTime() + 10_000_000_000L
                while (numerators.none { numerator -> numerator == 180u } && System.nanoTime() < deadline) {
                    it.roundtrip()
                    Thread.sleep(25)
                }
                assertTrue(
                    numerators.contains(180u),
                    "no preferred_scale=180 after output scale 1.5; got $numerators",
                )
                assertEquals(1.5, WaylandScaleFactor(180u).value)
                assertTrue(failures.isEmpty(), "listener failures: $failures")
                assertFalse(it.hasError())
            } finally {
                swaymsg("output", "HEADLESS-1", "scale", "1")
                mapped.buffer.close()
                scale.close()
                mapped.toplevel.close()
                mapped.xdg.close()
                mapped.surface.close()
            }
        }
    }

    @Test
    fun managedFractionalScaleListenersFanOutRevokeAndIsolateExceptions() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            val surface = it.createSurface()
            val scale = assertNotNull(it.createFractionalScale(surface))
            val firstNumerators = java.util.Collections.synchronizedList(mutableListOf<UInt>())
            val secondNumerators = java.util.Collections.synchronizedList(mutableListOf<UInt>())
            val firstCount = java.util.concurrent.atomic.AtomicInteger(0)
            val secondCount = java.util.concurrent.atomic.AtomicInteger(0)
            val known = IllegalArgumentException("known-consumer-failure")
            val captured = java.util.concurrent.atomic.AtomicReference<Throwable?>(null)
            val first = scale.addPreferredScaleListener(
                onScale = { factor ->
                    firstNumerators.add(factor.numerator)
                    firstCount.incrementAndGet()
                    throw known
                },
                onFailure = { throwable -> captured.set(throwable) },
            )
            scale.addPreferredScaleListener(
                onScale = { factor ->
                    secondNumerators.add(factor.numerator)
                    secondCount.incrementAndGet()
                },
            )
            // Map a 64x64 shm-backed toplevel; the frame callback is requested
            // before the presenting commit so its delivery proves the compositor
            // has presented the surface.
            val xdg = it.createXdgSurface(surface)
            val toplevel = it.createToplevel(xdg)
            val serials = java.util.Collections.synchronizedList(ArrayList<Int>())
            toplevel.addEventsListener(onConfigure = { _, _, _ -> }, onClose = {}, onFailure = {})
            xdg.addConfigureListener(onConfigure = { serial -> serials.add(serial) }, onFailure = {})
            surface.commit()
            assertTrue(serials.awaitFirst(it, 10_000), "surface never configured")
            val buffer = it.createShmBuffer(64, 64)
            val framed = java.util.concurrent.CountDownLatch(1)
            surface.addFrameListener(onFrame = { framed.countDown() }, onFailure = {})
            xdg.ackConfigure(serials.last())
            surface.attachAndCommit(buffer)
            try {
                // Wait for the map to settle (frame presented) and for the initial
                // preferred_scale=120 to reach both consumers before capturing any
                // baseline or issuing any scale command: event conditions with an
                // explicit deadline, no arbitrary sleep.
                val settleDeadline = System.nanoTime() + 10_000_000_000L
                while ((framed.count > 0L ||
                        firstNumerators.none { numerator -> numerator == 120u } ||
                        secondNumerators.none { numerator -> numerator == 120u }) &&
                    System.nanoTime() < settleDeadline
                ) {
                    it.roundtrip()
                    Thread.sleep(25)
                }
                assertTrue(framed.count == 0L, "surface never presented a frame; map not settled")
                assertTrue(
                    firstNumerators.contains(120u) && secondNumerators.contains(120u),
                    "initial preferred_scale=120 not delivered to both consumers; " +
                        "first=$firstNumerators second=$secondNumerators",
                )
                // Baselines taken after the initial delivery; the failure baseline
                // is reset so onFailure === known below is attributable to the 180
                // delivery, not to the initial 120.
                captured.set(null)
                val firstBaseline = firstCount.get()
                val secondBaseline = secondCount.get()
                swaymsg("output", "HEADLESS-1", "scale", "1.5")
                val scaleDeadline = System.nanoTime() + 10_000_000_000L
                while ((firstNumerators.none { numerator -> numerator == 180u } ||
                        secondNumerators.none { numerator -> numerator == 180u }) &&
                    System.nanoTime() < scaleDeadline
                ) {
                    it.roundtrip()
                    Thread.sleep(25)
                }
                assertTrue(
                    firstNumerators.contains(180u) && secondNumerators.contains(180u),
                    "no preferred_scale=180 delivered to both consumers after output scale 1.5; " +
                        "first=$firstNumerators second=$secondNumerators",
                )
                assertTrue(firstCount.get() > firstBaseline, "the throwing consumer must run on the 180 delivery")
                assertTrue(secondCount.get() > secondBaseline, "the active consumer must run on the 180 delivery")
                assertTrue(
                    captured.get() === known,
                    "onFailure must receive the very throwable the consumer threw on the 180 delivery",
                )
                // Revoke the throwing consumer, then require a NEW 120 delivery for
                // the active consumer only: count increasing and last numerator 120.
                first.revoke()
                val firstAfterRevoke = firstCount.get()
                val firstNumeratorsAfterRevoke = firstNumerators.size
                val secondAfterRevoke = secondCount.get()
                swaymsg("output", "HEADLESS-1", "scale", "1")
                val backDeadline = System.nanoTime() + 10_000_000_000L
                while ((secondCount.get() == secondAfterRevoke ||
                        secondNumerators.lastOrNull() != 120u) &&
                    System.nanoTime() < backDeadline
                ) {
                    it.roundtrip()
                    Thread.sleep(25)
                }
                assertTrue(
                    secondCount.get() > secondAfterRevoke && secondNumerators.lastOrNull() == 120u,
                    "the active consumer must observe a new preferred_scale=120 after the scale change back to 1; " +
                        "second=$secondNumerators",
                )
                assertEquals(firstAfterRevoke, firstCount.get(), "the revoked consumer must not run again")
                assertEquals(
                    firstNumeratorsAfterRevoke,
                    firstNumerators.size,
                    "the revoked consumer must record no new numerator",
                )
                println("preferred_scale numerators per consumer: first=$firstNumerators second=$secondNumerators")
                assertTrue(it.roundtrip())
                assertFalse(it.hasError())
            } finally {
                swaymsg("output", "HEADLESS-1", "scale", "1")
                buffer.close()
                scale.close()
                toplevel.close()
                xdg.close()
                surface.close()
            }
        }
    }

    @Test
    fun managedFractionalScaleListenerRegistrationAfterCloseFailsLocally() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            val surface = it.createSurface()
            val scale = assertNotNull(it.createFractionalScale(surface))
            scale.close()
            scale.close() // idempotent
            assertFailsWith<WaylandWindowingException> {
                scale.addPreferredScaleListener(onScale = { })
            }
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
            surface.close()
        }
    }

    private val fractionalManagerBindPattern =
        Regex("wl_registry@\\d+\\.bind\\(\\d+, \"wp_fractional_scale_manager_v1\"")
    private val fractionalGetPattern = Regex("wp_fractional_scale_manager_v1@\\d+\\.get_fractional_scale")
    private val fractionalDestroyPattern = Regex("wp_fractional_scale_v1@\\d+\\.destroy")
    private val fractionalManagerDestroyPattern = Regex("wp_fractional_scale_manager_v1@\\d+\\.destroy")
    private val surfaceDestroyPattern = Regex("wl_surface@\\d+\\.destroy")
    private val displayErrorPattern = Regex("wl_display@\\d+\\.error")

    /** Spawns [WaylandFractionalScaleWireProbe] for [name] under WAYLAND_DEBUG=1 and returns its ordered log lines. */
    private fun runFractionalScaleProbe(name: String): List<String> {
        requireCompositorEnvironment()
        val classpath = System.getProperty("kffi.wayland.testClasspath")
        val artifactDir = System.getProperty("kffi.wayland.defaultArtifactDir")
        assumeTrue(!classpath.isNullOrBlank(), "kffi.wayland.testClasspath is missing")
        assumeTrue(!artifactDir.isNullOrBlank(), "kffi.wayland.defaultArtifactDir is missing")
        val directory = java.nio.file.Paths.get(artifactDir.orEmpty())
        java.nio.file.Files.createDirectories(directory)
        val log = directory.resolve("fractional-scale-$name.log")
        java.nio.file.Files.deleteIfExists(log)
        val javaExecutable = java.nio.file.Paths.get(System.getProperty("java.home"), "bin", "java").toString()
        val builder = ProcessBuilder(
            javaExecutable,
            "--enable-native-access=ALL-UNNAMED",
            "-cp",
            classpath.orEmpty(),
            "org.graphiks.kffi.wayland.WaylandFractionalScaleWireProbe",
            name,
        )
        builder.environment()["WAYLAND_DEBUG"] = "1"
        builder.redirectErrorStream(true)
        builder.redirectOutput(log.toFile())
        val process = builder.start()
        val finished = process.waitFor(30, java.util.concurrent.TimeUnit.SECONDS)
        if (!finished) {
            process.destroyForcibly()
            process.waitFor(5, java.util.concurrent.TimeUnit.SECONDS)
        }
        val output = java.nio.file.Files.readString(log)
        assertTrue(finished, "wire probe timed out; log=$log\n$output")
        assertEquals(0, process.exitValue(), "wire probe failed; log=$log\n$output")
        return output.lines()
    }

    @Test
    fun managedFractionalScaleWireLifecycleOrder() {
        val lines = runFractionalScaleProbe("lifecycle")
        fun indexOf(pattern: Regex): Int = lines.indexOfFirst { line -> pattern.containsMatchIn(line) }
        fun phase(name: String): Int = lines.indexOfFirst { line -> line.trim() == "PHASE $name" }
        val positions = listOf(
            indexOf(fractionalManagerBindPattern),
            indexOf(fractionalGetPattern),
            phase("created"),
            indexOf(fractionalDestroyPattern),
            phase("scale-closed"),
            indexOf(surfaceDestroyPattern),
            phase("surface-closed"),
            phase("client-close"),
            indexOf(fractionalManagerDestroyPattern),
            phase("client-closed"),
        )
        assertTrue(
            positions.all { it >= 0 } && positions.zipWithNext().all { (a, b) -> a < b },
            "unexpected wire order $positions; log:\n${lines.joinToString("\n")}",
        )
        assertTrue(
            lines.none { line -> displayErrorPattern.containsMatchIn(line) },
            "wl_display.error present; log:\n${lines.joinToString("\n")}",
        )
    }

    @Test
    fun managedFractionalScaleWireDuplicateMarshalsNothing() {
        val lines = runFractionalScaleProbe("duplicate")
        assertEquals(
            2,
            lines.count { line -> fractionalGetPattern.containsMatchIn(line) },
            "expected exactly two get_fractional_scale requests (first creation + post-close recreation, none for the rejected duplicate); log:\n${lines.joinToString("\n")}",
        )
        assertTrue(lines.any { line -> line.trim() == "PHASE duplicate-rejected" })
        assertTrue(lines.any { line -> line.trim() == "PHASE recreated" })
        assertTrue(
            lines.none { line -> displayErrorPattern.containsMatchIn(line) },
            "wl_display.error present; log:\n${lines.joinToString("\n")}",
        )
    }

    @Test
    fun managedFractionalScaleWireGuardsMarshalNothing() {
        val lines = runFractionalScaleProbe("guards")
        assertEquals(
            1,
            lines.count { line -> fractionalDestroyPattern.containsMatchIn(line) },
            "expected exactly one wp_fractional_scale_v1.destroy; log:\n${lines.joinToString("\n")}",
        )
        assertTrue(lines.any { line -> line.trim() == "PHASE guards-ok" })
        assertTrue(
            lines.none { line -> displayErrorPattern.containsMatchIn(line) },
            "wl_display.error present; log:\n${lines.joinToString("\n")}",
        )
    }

    @Test
    fun managedFractionalScaleWireCloseAfterClientCloseMarshalsNothing() {
        val lines = runFractionalScaleProbe("client-close")
        fun phase(name: String): Int = lines.indexOfFirst { line -> line.trim() == "PHASE $name" }
        val clientClose = phase("client-close")
        val clientClosed = phase("client-closed")
        assertTrue(clientClose >= 0 && clientClosed > clientClose, "client-close markers missing or unordered")
        val managerDestroys = lines.mapIndexedNotNull { index, line ->
            if (fractionalManagerDestroyPattern.containsMatchIn(line)) index else null
        }
        assertEquals(1, managerDestroys.size, "expected exactly one manager destroy; log:\n${lines.joinToString("\n")}")
        assertTrue(
            managerDestroys[0] > clientClose && managerDestroys[0] < clientClosed,
            "the cached manager must be destroyed inside the client-close window",
        )
        assertEquals(
            0,
            lines.mapIndexedNotNull { index, line ->
                if (index > clientClose && fractionalDestroyPattern.containsMatchIn(line)) index else null
            }.size,
            "no wp_fractional_scale_v1.destroy may be marshaled after client close; log:\n${lines.joinToString("\n")}",
        )
        assertTrue(
            lines.none { line -> displayErrorPattern.containsMatchIn(line) },
            "wl_display.error present; log:\n${lines.joinToString("\n")}",
        )
    }

    @Test
    fun viewportManagerAbsentReturnsNullAndWarnsExactlyOncePerClient() {
        // Pure JVM: no compositor needed. Drives the client-cached manager
        // resolution through its bind lambda with a counting warning emitter.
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
        assertEquals(
            1,
            bindCalls,
            "a confirmed absence is cached: the bind lambda runs at most once per client",
        )
        assertEquals(1, warnCalls, "the unadvertised warning is emitted at most once per client")
    }

    @Test
    fun viewportManagerWarningMessageMatchesTheDomainText() {
        // Pure JVM: no compositor needed. Pins the exact user-visible warning
        // text on the shared constant, without touching JVM-global state.
        assertEquals(
            "kffi: wp_viewporter is not advertised; surface viewports are unavailable",
            VIEWPORTER_UNAVAILABLE_MESSAGE,
        )
    }

    @Test
    fun viewportManagerPresentProxyIsCached() {
        // Pure JVM: no compositor needed.
        var bindCalls = 0
        val proxy = ManagedProxy(MemorySegment.NULL, 1)
        val manager = CachedGlobalManager(
            lock = Any(),
            warnUnavailable = { error("no warning expected when the manager is advertised") },
            bind = { bindCalls += 1; proxy },
        )
        assertSame(proxy, manager.resolve())
        assertSame(proxy, manager.resolve())
        assertEquals(
            1,
            bindCalls,
            "a present proxy is cached: the bind lambda runs at most once per client",
        )
    }

    @Test
    fun viewportManagerThrowingBindIsRetried() {
        // Pure JVM: no compositor needed.
        var bindCalls = 0
        val proxy = ManagedProxy(MemorySegment.NULL, 1)
        val manager = CachedGlobalManager(
            lock = Any(),
            warnUnavailable = { error("no warning expected while the bind keeps failing") },
            bind = {
                bindCalls += 1
                if (bindCalls == 1) {
                    throw WaylandWindowingException("roundtrip failed")
                }
                proxy
            },
        )
        assertFailsWith<WaylandWindowingException> { manager.resolve() }
        assertSame(proxy, manager.resolve())
        assertEquals(
            2,
            bindCalls,
            "a throwing bind is not cached as an absence: the next call retries",
        )
    }

    @Test
    fun viewportManagerDestroyCachedDestroysAtMostOnceAndBlocksResolution() {
        // Pure JVM: no compositor needed.
        val proxy = ManagedProxy(MemorySegment.NULL, 1)
        var destroyCalls = 0
        val manager = CachedGlobalManager(
            lock = Any(),
            warnUnavailable = { error("no warning expected when the manager is advertised") },
            bind = { proxy },
        )
        assertSame(proxy, manager.resolve())
        manager.destroyCached { destroyCalls += 1 }
        manager.destroyCached { destroyCalls += 1 }
        assertEquals(1, destroyCalls, "destroyCached destroys the cached proxy at most once")
        assertFailsWith<WaylandWindowingException> { manager.resolve() }
    }

    @Test
    fun viewportDestinationValidationRejectsNonPositiveSizes() {
        // Pure JVM: no compositor needed.
        requirePositiveDestination(1, 1)
        requirePositiveDestination(320, 240)
        assertFailsWith<IllegalArgumentException> { requirePositiveDestination(0, 240) }
        assertFailsWith<IllegalArgumentException> { requirePositiveDestination(320, 0) }
        assertFailsWith<IllegalArgumentException> { requirePositiveDestination(0, 0) }
        assertFailsWith<IllegalArgumentException> { requirePositiveDestination(-1, -1) }
        assertFailsWith<IllegalArgumentException> { requirePositiveDestination(-1, 240) }
        assertFailsWith<IllegalArgumentException> { requirePositiveDestination(320, -1) }
    }

    @Test
    fun managedViewportDuplicateFailsLocallyAndRecreateAfterClose() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            val surface = it.createSurface()
            val first = assertNotNull(it.createViewport(surface))
            assertFailsWith<WaylandWindowingException> {
                it.createViewport(surface)
            }
            // the local failure marshaled nothing: the connection stays healthy
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
            first.close()
            first.close() // idempotent
            val second = assertNotNull(
                it.createViewport(surface),
                "creation after close must be permitted",
            )
            second.close()
            surface.close()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
        }
    }

    @Test
    fun managedViewportNewSurfaceGenerationAfterDestroyedSurface() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            val firstSurface = it.createSurface()
            val firstViewport = assertNotNull(it.createViewport(firstSurface))
            firstViewport.close()
            firstSurface.close()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
            // a new surface generation — even if the native allocator recycles
            // the destroyed proxy's address — must not alias the previous entry
            val secondSurface = it.createSurface()
            val secondViewport = assertNotNull(
                it.createViewport(secondSurface),
                "a new surface generation must get its own viewport object",
            )
            assertFailsWith<WaylandWindowingException> {
                it.createViewport(secondSurface)
            }
            secondViewport.close()
            secondSurface.close()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
        }
    }

    @Test
    fun managedViewportDestinationRoundTripOnMappedSurface() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            val surface = it.createSurface()
            val mapped = it.mapSurface(surface)
            val viewport = assertNotNull(it.createViewport(surface))
            viewport.setDestination(32, 32)
            surface.commit()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
            viewport.unsetDestination()
            surface.commit()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
            viewport.setDestination(320, 240)
            surface.commit()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
            viewport.close()
            mapped.buffer.close()
            mapped.toplevel.close()
            mapped.xdg.close()
            surface.close()
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
        }
    }

    @Test
    fun managedViewportRejectsInvalidDestinationLocally() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            val surface = it.createSurface()
            val viewport = assertNotNull(it.createViewport(surface))
            assertFailsWith<IllegalArgumentException> { viewport.setDestination(0, 240) }
            assertFailsWith<IllegalArgumentException> { viewport.setDestination(320, 0) }
            assertFailsWith<IllegalArgumentException> { viewport.setDestination(-1, -1) }
            assertFailsWith<IllegalArgumentException> { viewport.setDestination(-1, 240) }
            // the local rejections marshaled nothing: the connection stays healthy
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
            viewport.close()
            surface.close()
        }
    }

    @Test
    fun managedViewportRequestsAfterCloseFailLocally() {
        requireCompositorEnvironment()
        val client = assertNotNull(WaylandClient.connect())
        client.use {
            val surface = it.createSurface()
            val viewport = assertNotNull(it.createViewport(surface))
            viewport.close()
            viewport.close() // idempotent
            assertFailsWith<WaylandWindowingException> { viewport.setDestination(320, 240) }
            assertFailsWith<WaylandWindowingException> { viewport.unsetDestination() }
            assertTrue(it.roundtrip())
            assertFalse(it.hasError())
            surface.close()
        }
    }

    private val viewporterBindPattern =
        Regex("wl_registry@\\d+\\.bind\\(\\d+, \"wp_viewporter\"")
    private val getViewportPattern = Regex("wp_viewporter@\\d+\\.get_viewport")
    private val setDestinationPattern = Regex("wp_viewport@\\d+\\.set_destination\\(320, 240\\)")
    private val unsetDestinationPattern = Regex("wp_viewport@\\d+\\.set_destination\\(-1, -1\\)")
    private val surfaceCommitPattern = Regex("wl_surface@\\d+\\.commit")
    private val viewportDestroyPattern = Regex("wp_viewport@\\d+\\.destroy")
    private val viewporterDestroyPattern = Regex("wp_viewporter@\\d+\\.destroy")

    /** Spawns [WaylandViewportWireProbe] for [name] under WAYLAND_DEBUG=1 and returns its ordered log lines. */
    private fun runViewportProbe(name: String): List<String> {
        requireCompositorEnvironment()
        val classpath = System.getProperty("kffi.wayland.testClasspath")
        val artifactDir = System.getProperty("kffi.wayland.defaultArtifactDir")
        assumeTrue(!classpath.isNullOrBlank(), "kffi.wayland.testClasspath is missing")
        assumeTrue(!artifactDir.isNullOrBlank(), "kffi.wayland.defaultArtifactDir is missing")
        val directory = java.nio.file.Paths.get(artifactDir.orEmpty())
        java.nio.file.Files.createDirectories(directory)
        val log = directory.resolve("viewport-$name.log")
        java.nio.file.Files.deleteIfExists(log)
        val javaExecutable = java.nio.file.Paths.get(System.getProperty("java.home"), "bin", "java").toString()
        val builder = ProcessBuilder(
            javaExecutable,
            "--enable-native-access=ALL-UNNAMED",
            "-cp",
            classpath.orEmpty(),
            "org.graphiks.kffi.wayland.WaylandViewportWireProbe",
            name,
        )
        builder.environment()["WAYLAND_DEBUG"] = "1"
        builder.redirectErrorStream(true)
        builder.redirectOutput(log.toFile())
        val process = builder.start()
        val finished = process.waitFor(30, java.util.concurrent.TimeUnit.SECONDS)
        if (!finished) {
            process.destroyForcibly()
            process.waitFor(5, java.util.concurrent.TimeUnit.SECONDS)
        }
        val output = java.nio.file.Files.readString(log)
        assertTrue(finished, "wire probe timed out; log=$log\n$output")
        assertEquals(0, process.exitValue(), "wire probe failed; log=$log\n$output")
        return output.lines()
    }

    @Test
    fun managedViewportWireLifecycleOrder() {
        val lines = runViewportProbe("lifecycle")
        fun indexOf(pattern: Regex): Int = lines.indexOfFirst { line -> pattern.containsMatchIn(line) }
        fun indexAfter(pattern: Regex, from: Int): Int =
            from + 1 + lines.drop(from + 1).indexOfFirst { line -> pattern.containsMatchIn(line) }
        val bind = indexOf(viewporterBindPattern)
        val getViewport = indexOf(getViewportPattern)
        val setDestination = indexOf(setDestinationPattern)
        val firstCommit = indexOf(surfaceCommitPattern)
        val unsetDestination = indexOf(unsetDestinationPattern)
        val secondCommit = indexAfter(surfaceCommitPattern, unsetDestination)
        val viewportDestroy = indexOf(viewportDestroyPattern)
        val surfaceDestroy = indexOf(surfaceDestroyPattern)
        val viewporterDestroy = indexOf(viewporterDestroyPattern)
        assertTrue(bind >= 0, "no wp_viewporter bind in the wire log")
        assertTrue(getViewport > bind, "get_viewport must follow the manager bind")
        assertTrue(setDestination > getViewport, "set_destination must follow get_viewport")
        assertTrue(firstCommit > setDestination, "the first commit must follow set_destination")
        assertTrue(unsetDestination > firstCommit, "the unset must follow the first commit")
        assertTrue(secondCommit > unsetDestination, "the second commit must follow the unset")
        assertTrue(viewportDestroy > secondCommit, "wp_viewport.destroy must follow the second commit")
        assertTrue(surfaceDestroy > viewportDestroy, "wl_surface.destroy must follow wp_viewport.destroy")
        assertTrue(
            viewporterDestroy > surfaceDestroy,
            "the cached wp_viewporter manager must be destroyed at client close, after the surface",
        )
        assertTrue(
            lines.none { line -> displayErrorPattern.containsMatchIn(line) },
            "no wl_display.error may appear in the wire log",
        )
    }

    @Test
    fun managedViewportWireDuplicateMarshalsNothing() {
        val lines = runViewportProbe("duplicate")
        fun indexOf(pattern: Regex): Int = lines.indexOfFirst { line -> pattern.containsMatchIn(line) }
        fun phase(name: String): Int = lines.indexOfFirst { line -> line.trim() == "PHASE $name" }
        assertEquals(
            2,
            lines.count { line -> getViewportPattern.containsMatchIn(line) },
            "exactly two get_viewport requests in total: the first creation and the recreate after close",
        )
        val firstGet = indexOf(getViewportPattern)
        val rejected = phase("duplicate-rejected")
        val recreated = phase("recreated")
        assertTrue(firstGet >= 0 && rejected > firstGet, "the duplicate rejection must follow the first get_viewport")
        assertTrue(recreated > rejected, "the recreate must follow the duplicate rejection")
        assertEquals(
            1,
            lines.subList(0, rejected).count { line -> getViewportPattern.containsMatchIn(line) },
            "only the first creation marshaled get_viewport before the duplicate was rejected; the rejected attempt marshaled nothing",
        )
        assertTrue(
            lines.none { line -> displayErrorPattern.containsMatchIn(line) },
            "no wl_display.error may appear in the wire log",
        )
    }

    @Test
    fun managedViewportWireGuardsMarshalNothing() {
        val lines = runViewportProbe("guards")
        assertEquals(
            0,
            lines.count { line -> setDestinationPattern.containsMatchIn(line) || unsetDestinationPattern.containsMatchIn(line) },
            "post-close requests must marshal no set_destination",
        )
        assertEquals(
            1,
            lines.count { line -> viewportDestroyPattern.containsMatchIn(line) },
            "exactly one wp_viewport.destroy: the first close",
        )
        assertTrue(
            lines.none { line -> displayErrorPattern.containsMatchIn(line) },
            "no wl_display.error may appear in the wire log",
        )
    }

    @Test
    fun managedViewportWireCloseAfterClientCloseMarshalsNothing() {
        val lines = runViewportProbe("client-close")
        fun phase(name: String): Int = lines.indexOfFirst { line -> line.trim() == "PHASE $name" }
        val clientClose = phase("client-close")
        val clientClosed = phase("client-closed")
        assertTrue(clientClose >= 0 && clientClosed > clientClose, "phase markers must be present and ordered")
        val managerDestroys = lines.mapIndexedNotNull { index, line ->
            if (viewporterDestroyPattern.containsMatchIn(line)) index else null
        }
        assertEquals(1, managerDestroys.size, "the cached wp_viewporter manager is destroyed once, at client close")
        assertTrue(
            managerDestroys[0] > clientClose && managerDestroys[0] < clientClosed,
            "the manager destroy must be marshaled during WaylandClient.close()",
        )
        assertEquals(
            0,
            lines.count { line -> viewportDestroyPattern.containsMatchIn(line) },
            "viewport.close() after the client closed must marshal no wp_viewport.destroy",
        )
        assertTrue(
            lines.none { line -> displayErrorPattern.containsMatchIn(line) },
            "no wl_display.error may appear in the wire log",
        )
    }

    @Test
    fun managedViewportWireCloseRaceRefusesConcurrentCreation() {
        val lines = runViewportProbe("close-race")
        fun indexOf(pattern: Regex): Int = lines.indexOfFirst { line -> pattern.containsMatchIn(line) }
        fun phase(name: String): Int = lines.indexOfFirst { line -> line.trim() == "PHASE $name" }
        val getViewports = lines.mapIndexedNotNull { index, line ->
            if (getViewportPattern.containsMatchIn(line)) index else null
        }
        assertTrue(
            getViewports.size == 1 || getViewports.size == 2,
            "at most two get_viewport requests: the first creation and at most one recreate after the close untracked",
        )
        assertEquals(
            1,
            lines.count { line -> viewportDestroyPattern.containsMatchIn(line) },
            "exactly one wp_viewport.destroy: the raced close",
        )
        if (getViewports.size == 2) {
            assertTrue(
                getViewports[1] > indexOf(viewportDestroyPattern),
                "the recreate must be marshaled after the raced destroy (destroy-before-new-request)",
            )
        }
        assertTrue(phase("race-done") >= 0, "the race phase marker must be present (plain marker, exact-match helper)")
        assertTrue(
            lines.any { line -> line.startsWith("RACE ") },
            "the race counters line must be present (delimited prefix 'RACE ', distinct from PHASE markers and wire lines)",
        )
        assertTrue(
            lines.none { line -> displayErrorPattern.containsMatchIn(line) },
            "no wl_display.error may appear in the wire log — the any-entry guard refuses every creation while an entry is present, including during the close",
        )
    }
}
