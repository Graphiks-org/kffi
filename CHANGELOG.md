# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

---

## [Unreleased]

### Added

- `kffi-objc` types the generated Objective-C object returns of eight
  ratified Metal protocols — `MTLFunction`, `MTLRenderPipelineState`,
  `MTLComputePipelineState`, `MTLDepthStencilState`, `MTLSamplerState`,
  `MTLComputeCommandEncoder`, `MTLBlitCommandEncoder` and
  `MTLParallelRenderCommandEncoder` — enabled by the eight
  `--objc-typed-return-protocol` flags in `scripts/gen-kffi-objc.sh`
  (pinned kextract `98cab73`). A declaration returning `id<P>` for a target
  `P` now returns the typed receiver (`P?` or `P`) instead of a raw
  `MemorySegment`, and each ratified protocol gains a public
  `P.asMemorySegment()` unwrap for raw boundaries, rejecting foreign
  implementations with `IllegalArgumentException`. Adapters stay borrowed
  and non-retaining; parameters and setters are unchanged.
- `kffi-objc` adds typed pointer receivers for `MTLFunction`,
  `MTLRenderPipelineState`, `MTLComputePipelineState`, `MTLDepthStencilState`,
  `MTLSamplerState`, `MTLComputeCommandEncoder`, `MTLBlitCommandEncoder` and
  `MTLParallelRenderCommandEncoder`, including their generated inherited
  surfaces. Native tests exercise shader and pipeline creation, compute and
  blit encoding, and the parallel-render child/parent lifecycle. Object
  returns keep the borrowed `MemorySegment` + `as…` convention except for
  the eight ratified protocols typed above;
  `addPresentedHandler`/`addCompletedHandler` remain raw blocks outside the
  managed block lifecycle.
- `kffi-objc` adds typed pointer receivers for the chained resource protocols
  (`MTLTexture`, `MTLBuffer`, `CAMetalDrawable`, `MTLRenderCommandEncoder`):
  the receiver implements the full inherited surface (`MTLResource`,
  `MTLAllocation`, `MTLCommandEncoder`, `MTLDrawable`), so texture and buffer
  resources, drawable presentation state and render-pass encoding become
  callable from the typed Kotlin surface. Requires the kextract receiver-chain
  generator (submodule bump included).
- `kffi-objc` adds typed pointer receivers for the parentless `MTLDrawable`
  and `MTLCommandEncoder` protocols: drawable texture/presentation state and
  `endEncoding` become callable from the generated Kotlin surface instead of
  manual `msgSend`. Protocols inheriting other protocols
  (`MTLTexture`, `MTLBuffer`, `MTLRenderCommandEncoder`, `CAMetalDrawable`)
  still require a kextract receiver-chain change and stay `MemorySegment`-typed.
- `kffi-objc` generates the Metal framework umbrella surface (devices, command
  queues, encoders, shaders, pipeline states and the Metal 4 `MTL4*` protocols)
  with typed pointer receivers for the parentless core protocols
  (`MTLDevice`, `MTLCommandQueue`, `MTLCommandBuffer`, `MTLLibrary`) and
  `Metal.framework` in the generated symbol lookup.
- `kffi-win32` adds generated D3D12/DXGI device, command-queue and HWND
  swapchain bindings plus `Win32D3D12Swapchain`, with detached description
  readback, certified resize, checked presentation, real clear/pixel readback
  and close/open recreation. Creation is windowed; fullscreen transitions require
  an explicit call and real exclusive apply/restore is not certified by the
  read-only native suite.
- `Win32D3D12Readback` adds bounded fence synchronization, detached RGBA8 frames
  and reverse-order temporary resource cleanup. `Win32DxgiOutput` adds owned
  output descriptions, display-mode enumeration and closest-mode matching;
  `Win32DisplayConfig` adds detached `QueryDisplayConfig` paths and bounded
  topology-race retries. Native coverage uses hidden owned windows and never
  activates exclusive fullscreen.
- `Win32WindowCloaking`, `Win32PowerNotifications`,
  `Win32DeviceNotificationRegistration` and `Win32PowerSettingRegistration` add
  raw cloaking readback, suspend/resume classification, bounded power payloads
  and owned notification handles. Power suspension is not presented as occlusion;
  tests do not change system power, cloaking or monitor topology.
- `Win32HidDevices` adds raw HID inventory with usage, optional VID/PID/version
  and manufacturer/product/serial values, detached identities and explicit
  per-device failures. Interface paths and serial numbers are not mapped to
  XInput slots or presented as unconditional persistent identities; physical
  gamepad connection and recovery remain hardware validations.
- `Win32TextStore.cancelComposition()` adds reusable TSF composition
  cancellation through the context owner services. Focus loss cancels before
  native focus restoration, publishes the normal composition end without an
  invented commit, clears partial characters, and permits store reuse.
- `Win32XInputMonitor` adds an interruptible daemon poller with an initial
  snapshot, detached connection/change/disconnection events, fresh opaque
  identities, unchanged-sample suppression, explicit wake-up and bounded close.
  Physical controller connection and rumble are not certified without hardware.
- `Win32DisplayNotifications` classifies display and device messages that
  require a fresh `Win32Displays.snapshot()`; it does not assume every device
  notification changed a monitor or dereference `lParam`.
- `Win32DisplayConfig.snapshotWithSourceNames()` exposes the QDC source
  `viewGdiDeviceName` in additive `Win32DisplayConfigPathObservation` values,
  preserving the existing path constructor and `copy` ABI.
  `Win32Displays.snapshotWithIdentities()` joins it to GDI device names before
  returning independent read-only values with canonical `monitorDevicePath`
  identities. Coherent before/after readback, active-path and topology checks
  refuse clones, duplicates, unmatched inventories and observed changes; only
  wholly inactive database entries are excluded from a non-empty join. Empty
  inventory requires zero GDI monitors, zero QDC paths, topology zero and two
  coherent reads. These checks do not claim ABA or physical-hotplug certification.
- `Win32DisplayNotifications.readDeviceEvent` copies monitor arrival/removal
  reasons and canonical interface identities from bounded native payloads. It
  validates type, GUID, size, termination and trailing padding without retaining
  the native pointer; callers contain parsing failures inside the owning WNDPROC.
- `kffi-wayland` adds `WaylandClient.createViewport` and the managed
  `WaylandViewport` facade for the viewporter protocol. The client caches
  and destroys the `wp_viewporter` manager, `setDestination` scales the
  presented buffer to a logical size and `unsetDestination` restores
  buffer-size presentation, a second live viewport on the same surface fails
  locally before any wire request, and viewport destructors run before their
  surface.
- `kffi-wayland` adds `WaylandClient.createFractionalScale` and the managed
  `WaylandFractionalScale` facade for fractional-scale v1. The client caches
  and destroys the `wp_fractional_scale_manager_v1` manager, preferred-scale
  listeners deliver the exact 120ths numerator as `WaylandScaleFactor`, a
  second creation while an object is registered on the same surface fails
  locally before any wire request, and fractional-scale destructors run
  before their surface.
- `WaylandShmBuffer.retire()` defers destruction of an attached buffer until compositor release; `close()` remains immediate forced destruction.
- `kffi-win32` adds generated `GetWindowPlacement` / `SetWindowPlacement`,
  `ChangeDisplaySettingsExW`, and thread DPI-context bindings. Managed wrappers
  copy `WINDOWPLACEMENT` into scalar values, restore thread DPI contexts, and
  probe display modes with `CDS_TEST` without applying them.
- `Win32DisplaySnapshotValue` exposes the copied MONITORINFOEXW `deviceName`
  and `primary` flag without changing its existing constructor. Native snapshots
  populate both values; manually constructed snapshots default to `null` and
  `false`.
- `kffi-win32` adds generated `SetCapture` and managed
  `Win32Pointer.capture` / `releaseCapture`. Capture is idempotent for its
  owner, refuses to steal a foreign HWND, certifies readback, and releases only
  the caller's own capture.
- `Win32RawInputRouter` brokers the process-lifetime relative-mouse registration
  across owned HWND targets. Retargeting certifies native readback, preserves
  foreign registrations, and invalidates stale targets. Registration queries use
  the native return value as the written count because a zero result can leave
  the output counter at its input capacity.
- `Win32DisplaySettings.openLease` adds owner-thread display-mode leases with
  exact target re-resolution, `CDS_TEST` probing, temporary `CDS_FULLSCREEN`
  application without registry writes, and certified restoration of the initial
  DEVMODE. Restoration covers the union of initial and target fields, retains
  unconfirmed recoveries, and never overwrites a divergent current mode.
- `Win32ExclusiveWindowPresentationServices.open` adds owner-thread HWND
  presentation leases with duplicate-window guards, detached opening snapshots,
  certified target readback, retryable restoration and terminal close.
  Restoration covers initial placement, styles, visibility, client size and
  topmost, and never overwrites a certified external divergence. This API does
  not change display modes.
- `AppKitProcessActivation.transformCurrentProcessToForeground()` and the generated
  `TransformProcessType` / `ProcessSerialNumber` bindings expose the Process Manager
  transformation required by unbundled AppKit/JVM processes. The wrapper returns a
  pointer-free `ProcessTransformResult`; it does not activate the process itself. The
  transformation and `NSRunningApplication.activateWithOptions(...)` must both run before
  `NSApplication.sharedApplication()`.
- `kffi-wayland` adds `WaylandClient.createToplevelDecoration` and the managed
  `WaylandToplevelDecoration` facade for xdg-decoration v1. The client caches and
  destroys the manager, decoration listeners report typed client/server modes,
  and decoration destructors run before their toplevel. `unset_mode` (v2) is
  intentionally not exposed.
- `DarwinProcess.isMainThread()` in `kffi-posix` exposes Darwin's
  `pthread_main_np()`, the only way to tell whether the calling thread is the
  process's first thread — the thread AppKit requires for `NSApplication` and
  `NSWindow` creation. The JVM thread named `main` is not that thread: every
  launcher runs Java `main` on a thread of its own, so from JVM code the call
  reports `false` and AppKit refuses the window. The symbol is resolved on first
  use and the call throws `IllegalStateException` where it does not exist.
- `ObjCRuntime.allocate`, `ObjCRuntime.retain`, `ObjCRuntime.release` and
  `takeOwnership()`: the public half of Objective-C's creation rule. Generated
  bindings never expose `alloc`, so every caller spelled the selector by hand and
  had no way to give back the retain it returns. `retainStrong()` still manages an
  extra retain, while `takeOwnership()` spends an existing one.
- Core Animation layer surface in the generated bindings: `CAMetalLayer`,
  `CATransaction`, `CAEDRMetadata`, `CAMetalDrawable` and `MTLDrawable`, plus 19
  other classes and protocols the previous SDK did not declare.
- The generated evdev bindings now expose the keyboard `KEY_*` constants
  (`KEY_ESC` … `KEY_MAX`, `KEY_CNT`) next to the existing `BTN_*` and `EV_*`
  ones. The codegen filter in `docker/kffi-evdev-codegen/generate.sh` selected
  macros by name prefix and omitted `KEY`, so every keyboard code was filtered
  out while button codes were kept: consumers of `Evdev` event codes and of
  `Uinput` button lists had to hardcode kernel numbers.
- `kffi-objc` adds a pointer-free managed keyboard-layout API.
  `KeyboardInputSources` enumerates and opens keyboard input sources and
  `UnicodeKeyboardLayout.translate` maps a virtual key code through
  `UCKeyTranslate` under a chosen layout, so one physical key can be read under
  two layouts and dead-key state can be represented without `NSEvent.characters`.
  A private TIS/CoreFoundation FFM adapter reuses the generated CF helpers and
  dereferences the exported `CFStringRef` globals; copy/create results are
  released on every path, array elements and properties stay borrowed, and each
  layout owner retains its source and layout data with an idempotent, retryable
  close that releases data then source. Opening rejects empty layout data
  (`dataLength <= 0`) and a null layout pointer, and cleanup is exception-safe:
  every release is attempted (data before source), a primary exception stays
  primary, and cleanup failures are suppressed rather than replacing it.
  Dead-key state is caller-held and opaque,
  `allowDeadKeys=false` maps to `kUCKeyTranslateNoDeadKeysMask`, and a failed
  translation returns the raw status with empty units and the input dead state so
  partial output never escapes. Every operation, including `close()`, requires
  the main thread; an off-main close is refused and releases nothing.
  `TISCopyInputSourceWithIdentifier` and `ConstUCKeyboardLayoutPtr` do not exist
  in the public SDK, so layouts are found by filtering `TISCreateInputSourceList`
  on `kTISPropertyInputSourceID`/`kTISTypeKeyboardLayout` and the layout pointer
  is treated as opaque. Real selection (`TISSelectInputSource`) is gated behind
  `KFFI_KEYBOARD_SELECTION_TEST=1` because it changes shared user keyboard state.
- `kffi-wayland` adds `WaylandClient.checkError()`, the detail behind
  `hasError()`: a sealed `WaylandDisplayError` that is either `Protocol` —
  the compositor's error with its code, interface name and object id, with
  display-object errors classified by their recorded interface so a `Local`
  errno never masks them — or `Local`, the errno of the connection itself.
  It returns `null` while the display is healthy — also when `hasError()`
  was raised without libwayland recording an error — and never throws.
- `kffi-wayland` adds `proxyObjectId(proxy)` and `proxyClassName(proxy)`,
  the `wl_proxy_get_id` / `wl_proxy_get_class` introspection helpers over a
  raw proxy pointer: the wire object id and the interface name (for example
  `wl_seat`) for diagnostics. Both return `null` instead of throwing on a
  null pointer or an unavailable libwayland handle, and the borrowed name is
  copied into the returned string.
- `kffi-wayland` adds `WaylandDataDevice.offerFor(event)`, the public bridge
  from a `DataOffer`, `Enter` or `Selection` event to the managed
  `WaylandDataOffer` that `receive`, `accept` and `finish` are called on. It
  refuses an offer-less event (`Leave`, `Motion`, `Drop`, an empty selection)
  with `IllegalArgumentException` instead of returning a facade that would
  marshal on a NULL proxy.

### Changed

- `kffi-objc` retypes 40 generated method signatures (38 distinct selectors,
  29 generated files) from raw `MemorySegment` to the typed Metal protocol
  returns above — a breaking change for call sites that consumed those
  returns as raw segments: unwrap with `P.asMemorySegment()` or handle
  `null`. 39 of the 40 returns are nullable (native NULL maps to `null`);
  the single non-null return,
  `MTLTileRenderPipelineDescriptor.tileFunction(): MTLFunction`, now throws
  `IllegalStateException` on native NULL instead of returning a NULL segment
  as before. Because the flags key on the return type, typed
  returns also appear on non-target declarers (`MTLDevice`, `MTLLibrary`,
  `MTLCommandBuffer`, `MTL4Archive`, `MTL4Compiler`, `MTLFunctionLog` and
  the pipeline-descriptor classes) as a direct consequence of the flag
  semantics. This migration is independent of the four Metal 4 pointer-class
  removals documented in the kextract `98cab73` pin entry below; external
  users must migrate both. The module is JVM-only, so `.kar`/KMP publications
  are unaffected.
- `kffi-objc` pins `kextract` to `98cab730b55cf9c9686d88469232c0c67144dd0d`
  (klang-toolkit/kextract PR #69) and regenerates the Objective-C bindings with
  the typed-return flags off. The pin drift is isolated in this change: 87
  generated files, +1339/−975 raw diff lines including headers (content lines
  +1252/−888). The regeneration adds NSString convenience
  overloads (`AsString` getters and `String` setter overloads), respells CF
  typedef use sites (the aliases are unchanged, e.g. `CGColorSpaceRef`), and
  simplifies pointer-typed parameters to `MemorySegment`. The four Metal 4
  pointer classes `MTL4UpdateSparseTextureMappingOperationPointer`,
  `MTL4UpdateSparseBufferMappingOperationPointer`,
  `MTL4CopySparseTextureMappingOperationPointer` and
  `MTL4CopySparseBufferMappingOperationPointer` are removed and replaced by
  four full struct classes (`MTL4UpdateSparseTextureMappingOperation`,
  `MTL4CopySparseTextureMappingOperation`,
  `MTL4UpdateSparseBufferMappingOperation`,
  `MTL4CopySparseBufferMappingOperation`) with `layout`, `byteSize`,
  `allocate`, `allocateArray`, `asSlice`, `reinterpret` and VarHandle field
  accessors, while the sparse-mapping methods now take raw `MemorySegment`
  operation arrays (e.g.
  `MTL4CommandQueue.updateTextureMappings_heap_operations_count` now takes
  `operations: MemorySegment` instead of the pointer wrapper); the
  regeneration also adds `typealias uuid_t = MemorySegment`. No in-repository
  consumer is affected (census: 0); external users of those Metal 4
  sparse/mapping and encoder-array APIs (`setViewports_count`,
  `setScissorRects_count`, sparse region conversions, buffer/texture mapping
  methods) must migrate.
- Objective-C bindings regenerated with `kextract` from the Xcode 27.0 / macOS 27.0
  SDK, so `scripts/gen-kffi-objc.sh --check` is green again on that toolchain.
- `GCHapticsLocality` was removed by the regeneration: macOS 27 no longer declares
  it.
- Kotlin is upgraded to 2.5.0, and KSP from 2.3.11 to 2.3.15: KSP 2.3.11 fails on 2.5.0 with `NoSuchMethodError: KotlinNativeCompile.getKonanHome()`, a property the new Kotlin Gradle plugin no longer exposes.
- Multiplatform publications adopt the Kotlin 2.5.0 publication format (`KotlinPublicationFormat.KOTLIN_ARCHIVE`, experimental), enabled once in the `kmp-publish` convention. The klibs of every Native target now travel in a single `.kar.xz` archive attached to the module's root publication instead of one artifact per target: `:kffi` publishes `kffi-<version>.kar.xz`, which carries all eleven Native targets, next to the unchanged `kffi-jvm` and `kffi-android` modules. There are no `kffi-<target>` coordinates anymore, so the README and the quickstart now describe one root coordinate for KMP consumers.
- Maven Central publication uses `com.vanniktech.maven.publish` 0.37.0, which stops uploading the checksums of `.asc` signature files and the `sha256`/`sha512` checksums that neither Gradle nor Maven Central reads. Only `md5` and `sha1` are published, cutting the number of files uploaded per release.
- `kffi-benchmark-spi` is no longer published. It is internal benchmark tooling consumed as a Gradle project by `kffi-benchmark-jvm`, `kffi-benchmark-native`, and `kffi-benchmark-android`, none of which publish either.

### Fixed

- `Win32Displays` enumerates display modes beyond index 255 and rejects
  enumeration overflow instead of truncating the inventory. Mode keys remain
  distinct for `ENUM_CURRENT_SETTINGS` and large indices, and duplicate keys
  are refused before snapshots are published. Exact target resolution requires
  membership in the supplied display snapshot and fresh native readback.
- `Win32Displays.snapshot()` now returns `emptyList()` after a successful
  zero-monitor enumeration instead of throwing before consumers can publish an
  empty topology. Unterminated device names and unreadable current or first
  modes fail explicitly rather than publishing partial inventory values.
- `scripts/publish-win32-local.ps1` no longer shadows
  `MavenPublication.artifact(File)` and now emits the correct local dependency
  graph: `win32-jvm` depends on `kffi-jvm`, both JVM modules depend on the
  catalog's `kotlin-stdlib`, and root aliases point to their JVM artifacts.
- `kffi` callback token table growth now shares atomic slot state across array
  generations, so concurrent growth can no longer erase a registration or resurrect
  a closed one. Callback routing and the active registration count remain consistent
  when registrations are created and closed while the table grows.
- `AppKitWindowGeometryServices.setOuterPosition` now treats its input as a global CoreGraphics
  top-left point and converts display-local offsets in points. It no longer divides those offsets by
  `backingScaleFactor`, which produced incorrect AppKit coordinates on scaled displays. Its KDoc now
  also explains that Window Server publication is asynchronous: callers must pump the run loop and read
  again when they need certified final bounds. The public signature is unchanged.
- `kffi-wayland` clamps `WaylandClient.bindOutput` to the version advertised for the exact numeric
  global name. Previously `maxVersion` was sent verbatim, so binding an output that advertises a lower
  version raised `wl_registry.invalid_version` and disconnected the whole client. The registry now
  tracks globals by numeric name and forgets them on `global_remove`, keeping multi-output binds
  independent.
- `kffi-wayland` reads the `wl_array` payload through its `data` field instead of at offset 0, and
  reinterprets the pointer libwayland hands over. The `xdg_toplevel.configure` and
  `wl_keyboard.enter` listeners both read the array header out of a segment that has no bounds, so
  both threw on every call — and a first configure always carries an empty array, which left windows
  permanently unmapped. `wl_keyboard.enter` also returned the header words instead of the pressed
  keycodes.
- `kffi-harfbuzz` wires its iOS digest generators into the iOS source sets through the generating
  task rather than its output directory, so Gradle records the dependency for every consumer of
  those sources. The archive publication format bundles each platform source set into the root
  sources jar, which made `sourcesJar` read `build/generated/harfbuzzIosDigest*` without a declared
  dependency, and `publishToMavenCentral` failed on `Property has implicit dependency`: no snapshot
  has been published since the format changed.
- `kffi-wayland` managed closers now send protocol destructors and releases with each proxy's
  negotiated version, then destroy the local proxy. Surfaces, xdg roles, shm buffers and pools,
  seats and their input children, outputs, data devices and offers, and text inputs no longer leave
  server-side objects behind; requests unavailable on an older negotiated version fall back to
  local-only destruction. Seat subobjects and data devices also inherit the correct `new_id`
  version. The authored virtual-input metadata now carries its event table, preventing a native
  crash when text-input destruction prepares the proxy zombie. Factory-owned globals remain
  reclaimed when the client disconnects.
- `kffi-wayland` reads `WaylandDataOffer.receive(mime)` through a `pipe2` pair and the real
  `wl_data_offer.receive(mime, writeFd)` request instead of the phantom `wl_proxy_receive`
  downcall, which resolved to no symbol and made every receive return `-1`. The client closes
  its write end right after the marshal, so the returned read fd reaches EOF once the compositor
  has sent the payload, and releases both ends when the request cannot be sent.

### Removed

- The `macosX64` Native target is gone from `kffi`, `kffi-benchmark-spi`, `kffi-benchmark-native`, and CI: Kotlin 2.5.0 rejects its compilation with `Compilation for this target is no longer supported`, and the target is scheduled for removal upstream. Intel macOS hosts keep the JVM backend.
- `kffi-wayland` removes `wlProxyReceiveFd`, the public downcall for `wl_proxy_receive`: no such
  symbol exists in libwayland-client (`wl_data_offer_receive` is a static inline over
  `wl_proxy_marshal_flags`), so the handle always resolved to `null`.
  `WaylandDataOffer.receive(mime)` goes through the real request instead.

## [0.1.0] - 2026-11-14

First published release: the `kffi` runtime and its binding modules. Each item
links the pull requests that built it.

### Runtime

- Kotlin Multiplatform FFI runtime (`org.graphiks.kffi:kffi`) for JVM, Android,
  and Kotlin/Native, extracted from `wgpu4k-native`
  ([#2](https://github.com/Graphiks-org/kffi/pull/2)).
- JVM backend built on the Panama Foreign Function & Memory API: downcalls
  (scalars, structs by value, fixed arrays), upcalls, and cached canonical
  call shapes. JDK 25 bytecode
  ([#6](https://github.com/Graphiks-org/kffi/pull/6),
  [#7](https://github.com/Graphiks-org/kffi/pull/7)).
- Android backend with a Kotlin engine over JNI and an `arm64-v8a`/`x86_64`
  libffi closure path for callbacks. `minSdk` 28
  ([#8](https://github.com/Graphiks-org/kffi/pull/8)).
- Native backend on `kotlinx.cinterop` for iOS, tvOS, macOS, Linux, MinGW
  x64, and Android Native
  ([#2](https://github.com/Graphiks-org/kffi/pull/2),
  [#112](https://github.com/Graphiks-org/kffi/pull/112)).
- Memory primitives: `NativeAddress`, `MemoryBuffer`, `MemoryAllocator`
  (`memoryScope`, `globalMemory`), `CString`, and primitive-array marshaling
  ([#2](https://github.com/Graphiks-org/kffi/pull/2)).
- Unified memory safety contract: bounds-checked access, opt-in `unsafe`
  mode, and arena lifetime enforcement on the JVM
  ([#2](https://github.com/Graphiks-org/kffi/pull/2)).
- Callback runtime with token-based routing, lifecycle management, exception
  reporting, and quiescent revocation
  ([#2](https://github.com/Graphiks-org/kffi/pull/2),
  [#32](https://github.com/Graphiks-org/kffi/pull/32)).
- Published Native targets: `iosx64`, `iosarm64`, `iossimulatorarm64`,
  `tvosarm64`, `tvossimulatorarm64`, `macosx64`, `macosarm64`, `linuxx64`,
  `linuxarm64`, `mingwx64`, `androidnativearm64`, `androidnativex64`
  ([#2](https://github.com/Graphiks-org/kffi/pull/2),
  [#112](https://github.com/Graphiks-org/kffi/pull/112)).
- Benchmark modules for JVM (JMH), Kotlin/Native, and Android
  ([#2](https://github.com/Graphiks-org/kffi/pull/2)).

### Bindings

- `kffi-posix` (JVM, Linux): libc calls and constants for memory mappings,
  POSIX and System V shared memory, `memfd`, file descriptors, `poll`, errno,
  and the AF_UNIX socket surface including `SCM_RIGHTS` descriptor passing.
  `LinuxPosix` is the supported API, with typed `PosixException` carrying the
  captured `errno`
  ([#14](https://github.com/Graphiks-org/kffi/pull/14),
  [#16](https://github.com/Graphiks-org/kffi/pull/16),
  [#26](https://github.com/Graphiks-org/kffi/pull/26),
  [#121](https://github.com/Graphiks-org/kffi/pull/121),
  [#139](https://github.com/Graphiks-org/kffi/pull/139)).
- `kffi-evdev` (JVM, Linux): evdev and libudev bindings for gamepad capability
  probing, event decode/encode, hotplug monitoring, and a managed `uinput`
  virtual gamepad with force-feedback support
  ([#136](https://github.com/Graphiks-org/kffi/pull/136)).
- `kffi-pipewire` (JVM, Linux): consumer-side PipeWire stream bindings with a
  managed facade that owns teardown order and the event upcalls
  ([#142](https://github.com/Graphiks-org/kffi/pull/142)).
- `kffi-wayland` (JVM, Linux): generated core and extension protocol bindings,
  plus a managed layer covering `WaylandClient`, the registry, surfaces,
  xdg-shell toplevels, `wl_seat` (pointer, keyboard, text input), data devices,
  outputs, and shm-backed buffers
  ([#15](https://github.com/Graphiks-org/kffi/pull/15),
  [#17](https://github.com/Graphiks-org/kffi/pull/17),
  [#20](https://github.com/Graphiks-org/kffi/pull/20),
  [#115](https://github.com/Graphiks-org/kffi/pull/115),
  [#116](https://github.com/Graphiks-org/kffi/pull/116),
  [#117](https://github.com/Graphiks-org/kffi/pull/117),
  [#119](https://github.com/Graphiks-org/kffi/pull/119),
  [#124](https://github.com/Graphiks-org/kffi/pull/124),
  [#125](https://github.com/Graphiks-org/kffi/pull/125),
  [#129](https://github.com/Graphiks-org/kffi/pull/129),
  [#132](https://github.com/Graphiks-org/kffi/pull/132),
  [#133](https://github.com/Graphiks-org/kffi/pull/133),
  [#134](https://github.com/Graphiks-org/kffi/pull/134),
  [#146](https://github.com/Graphiks-org/kffi/pull/146)).
- `kffi-x11` (JVM, Linux): generated X11 bindings for graphics contexts,
  colors, drawing primitives, pixmaps, windows, XIM, and error handlers, with
  ABI-checked event storage
  ([#18](https://github.com/Graphiks-org/kffi/pull/18),
  [#21](https://github.com/Graphiks-org/kffi/pull/21),
  [#27](https://github.com/Graphiks-org/kffi/pull/27),
  [#113](https://github.com/Graphiks-org/kffi/pull/113)).
- `kffi-objc` (JVM, macOS): generated Objective-C runtime, Foundation, AppKit,
  and companion Apple framework bindings, plus a managed layer for windows,
  text input, event taps, display capture, ScreenCaptureKit, GameController,
  CoreHaptics, IOKit HID, and Objective-C callbacks and blocks
  ([#19](https://github.com/Graphiks-org/kffi/pull/19),
  [#22](https://github.com/Graphiks-org/kffi/pull/22),
  [#23](https://github.com/Graphiks-org/kffi/pull/23),
  [#24](https://github.com/Graphiks-org/kffi/pull/24),
  [#33](https://github.com/Graphiks-org/kffi/pull/33),
  [#34](https://github.com/Graphiks-org/kffi/pull/34),
  [#35](https://github.com/Graphiks-org/kffi/pull/35),
  [#36](https://github.com/Graphiks-org/kffi/pull/36),
  [#38](https://github.com/Graphiks-org/kffi/pull/38),
  [#39](https://github.com/Graphiks-org/kffi/pull/39),
  [#40](https://github.com/Graphiks-org/kffi/pull/40),
  [#41](https://github.com/Graphiks-org/kffi/pull/41),
  [#42](https://github.com/Graphiks-org/kffi/pull/42),
  [#43](https://github.com/Graphiks-org/kffi/pull/43),
  [#44](https://github.com/Graphiks-org/kffi/pull/44),
  [#45](https://github.com/Graphiks-org/kffi/pull/45),
  [#46](https://github.com/Graphiks-org/kffi/pull/46),
  [#47](https://github.com/Graphiks-org/kffi/pull/47),
  [#48](https://github.com/Graphiks-org/kffi/pull/48),
  [#49](https://github.com/Graphiks-org/kffi/pull/49),
  [#50](https://github.com/Graphiks-org/kffi/pull/50),
  [#51](https://github.com/Graphiks-org/kffi/pull/51),
  [#52](https://github.com/Graphiks-org/kffi/pull/52),
  [#54](https://github.com/Graphiks-org/kffi/pull/54),
  [#55](https://github.com/Graphiks-org/kffi/pull/55),
  [#56](https://github.com/Graphiks-org/kffi/pull/56),
  [#57](https://github.com/Graphiks-org/kffi/pull/57),
  [#58](https://github.com/Graphiks-org/kffi/pull/58),
  [#59](https://github.com/Graphiks-org/kffi/pull/59),
  [#60](https://github.com/Graphiks-org/kffi/pull/60),
  [#62](https://github.com/Graphiks-org/kffi/pull/62),
  [#63](https://github.com/Graphiks-org/kffi/pull/63),
  [#64](https://github.com/Graphiks-org/kffi/pull/64),
  [#65](https://github.com/Graphiks-org/kffi/pull/65),
  [#66](https://github.com/Graphiks-org/kffi/pull/66),
  [#67](https://github.com/Graphiks-org/kffi/pull/67),
  [#68](https://github.com/Graphiks-org/kffi/pull/68),
  [#69](https://github.com/Graphiks-org/kffi/pull/69),
  [#70](https://github.com/Graphiks-org/kffi/pull/70),
  [#72](https://github.com/Graphiks-org/kffi/pull/72),
  [#73](https://github.com/Graphiks-org/kffi/pull/73),
  [#74](https://github.com/Graphiks-org/kffi/pull/74),
  [#75](https://github.com/Graphiks-org/kffi/pull/75),
  [#76](https://github.com/Graphiks-org/kffi/pull/76),
  [#77](https://github.com/Graphiks-org/kffi/pull/77),
  [#78](https://github.com/Graphiks-org/kffi/pull/78),
  [#79](https://github.com/Graphiks-org/kffi/pull/79),
  [#80](https://github.com/Graphiks-org/kffi/pull/80),
  [#81](https://github.com/Graphiks-org/kffi/pull/81),
  [#82](https://github.com/Graphiks-org/kffi/pull/82),
  [#83](https://github.com/Graphiks-org/kffi/pull/83),
  [#84](https://github.com/Graphiks-org/kffi/pull/84),
  [#85](https://github.com/Graphiks-org/kffi/pull/85),
  [#86](https://github.com/Graphiks-org/kffi/pull/86),
  [#87](https://github.com/Graphiks-org/kffi/pull/87),
  [#88](https://github.com/Graphiks-org/kffi/pull/88),
  [#89](https://github.com/Graphiks-org/kffi/pull/89),
  [#90](https://github.com/Graphiks-org/kffi/pull/90),
  [#91](https://github.com/Graphiks-org/kffi/pull/91),
  [#92](https://github.com/Graphiks-org/kffi/pull/92),
  [#93](https://github.com/Graphiks-org/kffi/pull/93),
  [#94](https://github.com/Graphiks-org/kffi/pull/94),
  [#96](https://github.com/Graphiks-org/kffi/pull/96),
  [#97](https://github.com/Graphiks-org/kffi/pull/97),
  [#98](https://github.com/Graphiks-org/kffi/pull/98)).
- `kffi-coretext` (JVM, macOS): source-byte font creation, explicit native
  reference release, raw CoreText metrics, and a font catalog
  ([#99](https://github.com/Graphiks-org/kffi/pull/99),
  [#101](https://github.com/Graphiks-org/kffi/pull/101)).
- `kffi-harfbuzz`: typed HarfBuzz owners (blob, face, font, buffer), shaping,
  variable fonts, glyph extents, and ligature carets. Published for JVM
  (macOS/Linux, x64 and arm64), Android, iOS, and the web (`js`/`wasmJs`),
  with hash-verified binaries embedded in the artifacts
  ([#100](https://github.com/Graphiks-org/kffi/pull/100),
  [#104](https://github.com/Graphiks-org/kffi/pull/104),
  [#105](https://github.com/Graphiks-org/kffi/pull/105),
  [#106](https://github.com/Graphiks-org/kffi/pull/106),
  [#107](https://github.com/Graphiks-org/kffi/pull/107),
  [#108](https://github.com/Graphiks-org/kffi/pull/108),
  [#109](https://github.com/Graphiks-org/kffi/pull/109),
  [#111](https://github.com/Graphiks-org/kffi/pull/111)).
- `kffi-fontconfig` (JVM, Linux): enumeration of the fonts reported by the
  active Fontconfig configuration
  ([#102](https://github.com/Graphiks-org/kffi/pull/102)).
- `kffi-directwrite` (JVM, Windows): enumeration of the DirectWrite system
  font collection
  ([#103](https://github.com/Graphiks-org/kffi/pull/103)).
- `kffi-win32` (JVM, Windows): generated Win32 bindings for `user32`,
  `kernel32`, `gdi32`, `dwmapi`, `ole32`, and `ninput`, plus a managed layer
  for windows and message routing, keyboard and pointer input, raw input,
  XInput, OLE drag and drop, text services, touch and pen, display inventory,
  and window operations
  ([#25](https://github.com/Graphiks-org/kffi/pull/25),
  [#29](https://github.com/Graphiks-org/kffi/pull/29),
  [#114](https://github.com/Graphiks-org/kffi/pull/114),
  [#118](https://github.com/Graphiks-org/kffi/pull/118),
  [#120](https://github.com/Graphiks-org/kffi/pull/120),
  [#122](https://github.com/Graphiks-org/kffi/pull/122),
  [#123](https://github.com/Graphiks-org/kffi/pull/123),
  [#126](https://github.com/Graphiks-org/kffi/pull/126),
  [#127](https://github.com/Graphiks-org/kffi/pull/127),
  [#128](https://github.com/Graphiks-org/kffi/pull/128),
  [#131](https://github.com/Graphiks-org/kffi/pull/131),
  [#135](https://github.com/Graphiks-org/kffi/pull/135),
  [#137](https://github.com/Graphiks-org/kffi/pull/137),
  [#138](https://github.com/Graphiks-org/kffi/pull/138),
  [#140](https://github.com/Graphiks-org/kffi/pull/140),
  [#141](https://github.com/Graphiks-org/kffi/pull/141),
  [#143](https://github.com/Graphiks-org/kffi/pull/143),
  [#144](https://github.com/Graphiks-org/kffi/pull/144)).

### Build and CI

- Reproducible kextract generation pipelines in Docker for the generated
  binding modules, with the pinned generator revision tracked
  ([#17](https://github.com/Graphiks-org/kffi/pull/17),
  [#18](https://github.com/Graphiks-org/kffi/pull/18),
  [#25](https://github.com/Graphiks-org/kffi/pull/25),
  [#136](https://github.com/Graphiks-org/kffi/pull/136),
  [#142](https://github.com/Graphiks-org/kffi/pull/142)).
- Snapshot publication to Maven Central from `master`, and release publication
  from `v*` tags
  ([#3](https://github.com/Graphiks-org/kffi/pull/3),
  [#4](https://github.com/Graphiks-org/kffi/pull/4)).
- Published coordinates follow the Kalligraphie convention: the group is
  `org.graphiks.kffi` and artifact ids drop the `kffi-` prefix
  ([#147](https://github.com/Graphiks-org/kffi/pull/147)).
- Continuous integration on macOS, Ubuntu, and Windows, with Android host and
  device tests, Native target compilation, and the Wayland, X11, Objective-C,
  and Win32 screenshot integration jobs
  ([#5](https://github.com/Graphiks-org/kffi/pull/5),
  [#9](https://github.com/Graphiks-org/kffi/pull/9),
  [#12](https://github.com/Graphiks-org/kffi/pull/12),
  [#24](https://github.com/Graphiks-org/kffi/pull/24),
  [#29](https://github.com/Graphiks-org/kffi/pull/29),
  [#30](https://github.com/Graphiks-org/kffi/pull/30),
  [#31](https://github.com/Graphiks-org/kffi/pull/31),
  [#111](https://github.com/Graphiks-org/kffi/pull/111)).

[Unreleased]: https://github.com/Graphiks-org/kffi/compare/v0.1.0...HEAD
[0.1.0]: https://github.com/Graphiks-org/kffi/releases/tag/v0.1.0
