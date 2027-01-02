# kffi-objc

JVM-only Objective-C runtime bindings for macOS, built on the Java Foreign
Function & Memory API (Panama FFM).

The generated sources cover the Apple SDK frameworks selected by the generator:
Foundation, CoreFoundation, AppKit, CoreGraphics, QuartzCore, CoreImage, Metal,
AVFoundation, CoreHaptics, GameController, ScreenCaptureKit, ModelIO, SceneKit,
UniformTypeIdentifiers, PDFKit, and QuickLook. This includes the complete class
and protocol surface visible through the SDK umbrella header, together with the
required enums, options, types, categories, and runtime helpers. A targeted set
of IOKit HID manager functions supports the managed HID adapter without pulling
in unrelated legacy IOKit declarations.

Sources are produced from the macOS SDK by `kextract` and are checked in so the
module can compile on non-macOS hosts without running the generator.

## Metal bindings

The Metal umbrella is generated into the same `org.graphiks.kffi.objc` package:
device, command queues and buffers, encoders, shaders and pipeline states,
including the Metal 4 (`MTL4*`) surface exposed by the SDK. Typed pointer
receivers are emitted for the parentless core protocols (`MTLDevice`,
`MTLCommandQueue`, `MTLCommandBuffer`, `MTLLibrary`, `MTLDrawable`,
`MTLCommandEncoder`), for the chained resource protocols (`MTLTexture`,
`MTLBuffer`, `CAMetalDrawable`, `MTLRenderCommandEncoder`), and for the
renderer protocols (`MTLFunction`, `MTLRenderPipelineState`,
`MTLComputePipelineState`, `MTLDepthStencilState`, `MTLSamplerState`,
`MTLComputeCommandEncoder`, `MTLBlitCommandEncoder`,
`MTLParallelRenderCommandEncoder`). Chained receivers implement the full
inherited surface, so `MTLBuffer` exposes its `MTLResource`/`MTLAllocation`
members and the encoder receivers expose `MTLCommandEncoder` members too.
Protocol types that inherit another protocol and were not requested as
receivers stay `MemorySegment`-typed.

Every `as…` adapter is borrowed and non-retaining: it does not change the
native ownership of the pointer and must not outlive it. Methods returning an
object as `MemorySegment` use an explicit adapter at the call site:

```kotlin
val drawable = layer.nextDrawable().asCAMetalDrawable() // borrowed drawable
val queue = device.asMTLDevice().newCommandQueue().asMTLCommandQueue() // caller owns the +1
```

`addPresentedHandler` and `addCompletedHandler` still take a raw
`MemorySegment` block. The managed block bridge has no generic `void(object)`
lifecycle route yet, so these handlers are not covered by managed block
ownership. `Metal.framework` is part of the generated symbol lookup, and
`MTLCreateSystemDefaultDevice()` legitimately returns a null pointer on hosts
without a Metal device.

### Typed Metal protocol returns

Eight protocols are ratified for typed object returns — `MTLFunction`,
`MTLRenderPipelineState`, `MTLComputePipelineState`, `MTLDepthStencilState`,
`MTLSamplerState`, `MTLComputeCommandEncoder`, `MTLBlitCommandEncoder` and
`MTLParallelRenderCommandEncoder` — through the eight
`--objc-typed-return-protocol` flags in `scripts/gen-kffi-objc.sh`. Any
generated declaration returning `id<P>` for a ratified `P` now returns the
typed receiver instead of a raw `MemorySegment`: 40 distinct declarer/selector
returns (38 distinct selector names), with no raw fallback left for the eight
targets. The typing follows the return type, not the declarer, so typed
returns also appear on non-target declarers (`MTLDevice`, `MTLLibrary`,
`MTLCommandBuffer`, `MTLFunctionLog`, `MTL4Archive`, `MTL4Compiler`, the
pipeline-descriptor classes), while returns for non-target protocols
(`MTLTexture`, `MTLBuffer`, `MTLCommandQueue`, `MTLDrawable`,
`MTLRenderCommandEncoder`, …) stay raw
`MemorySegment`. Parameters and setters are unchanged and still take
`MemorySegment`, including `id<P>` parameters such as `setTileFunction:`.

Typed adapters keep the borrowed semantics of every `as…` adapter: no retain,
release or autorelease hides in the wrap or the unwrap, and the adapter must
not outlive the native pointer. Nullability follows the SDK annotation: a
non-null return maps to `P` and throws `IllegalStateException` on a native
NULL; a nullable or unspecified return maps to `P?` and maps native NULL to
`null`. 39 of the 40 retyped returns are nullable; the single non-null case is
`MTLTileRenderPipelineDescriptor.tileFunction(): MTLFunction`, which throws
`IllegalStateException("Objective-C return tileFunction violated nonnull
contract for MTLFunction")` on native NULL instead of returning a NULL segment
as before.

```kotlin
import org.graphiks.kffi.objc.managed.release

val encoder = commandBuffer.computeCommandEncoder() // MTLComputeCommandEncoder?, borrowed
val function = library.newFunctionWithName(name)    // MTLFunction?, caller owns the +1

// Raw boundary: unwrap the borrowed pointer explicitly.
val raw: MemorySegment? = encoder?.asMemorySegment()

// The +1 is released exactly once through the raw segment.
ObjCRuntime.release(function?.asMemorySegment() ?: MemorySegment.NULL)
```

Each ratified protocol `P` gains a public `P.asMemorySegment()` unwrap for raw
boundaries (ownership ledgers, block handlers, setters). It returns the
borrowed native pointer and throws `IllegalArgumentException` for foreign
implementations that do not wrap a native receiver. The unwrap is a pure
carrier check: 21 generated pointer receivers implement the internal
`ObjCTypedReturnReceiver` interface — the eight targets plus 13 non-target
protocols (`CAMetalDrawable`, `CHHapticPatternPlayer`, `NSDraggingInfo`,
`NSDraggingDestination`, `MTLBuffer`, `MTLCommandBuffer`, `MTLCommandEncoder`,
`MTLCommandQueue`, `MTLDevice`, `MTLDrawable`, `MTLLibrary`,
`MTLRenderCommandEncoder`, `MTLTexture`) — but only the eight ratified
protocols get the public unwrap, and the carrier adds no ownership semantics.

Ownership is unchanged by the typing: a +1 from the `new`/`alloc`/`copy`
families is still owned by the caller and released exactly once through the
raw segment — unwrap with `asMemorySegment()` and balance it with
`ObjCRuntime.release`; `takeOwnership()` (`org.graphiks.kffi.objc.managed`)
is bounded to `NSObject` subclasses and does not apply to protocol-typed
returns — unwrap with `asMemorySegment()` and call `ObjCRuntime.release`
(import `org.graphiks.kffi.objc.managed.release`). Borrowed returns must not
be released.

**Breaking change:** the 40 retyped signatures changed return type from
`MemorySegment` to `P?`/`P`. Call sites that passed the raw segment straight
through must now unwrap explicitly or handle `null`.

## Managed HID inventory

`HidManager` observes input-oriented HID devices as detached Kotlin values. Its
initial `devices` snapshot is established before it emits lifecycle events;
each `HidDeviceId` is opaque, local to that manager session, and is never a
native pointer or a persistent hardware identifier. Device metadata is bounded
to an optional product name and a coarse input kind. HID devices that
GameController already owns are deliberately suppressed, so a controller is
not published as both a GameController device and a generic HID input device.

The adapter does not open devices, read raw reports, remap input, inject events,
or provide output reports. Closing it revokes callback delivery and releases
the IOKit manager only after its native cancellation handler and admitted
callbacks are quiescent.

## Managed keyboard layouts

`KeyboardInputSources` (in `org.graphiks.kffi.objc.managed`) enumerates and opens
keyboard input sources as detached, pointer-free values, and
`UnicodeKeyboardLayout.translate` maps a virtual key code through
`UCKeyTranslate` under one layout. This lets a caller read the same physical key
under two layouts and represent dead-key state directly, without relying on
`NSEvent.characters`.

```kotlin
val layouts = KeyboardInputSources.keyboardLayouts(includeAllInstalled = true)
KeyboardInputSources.openKeyboardLayout(KeyboardInputSourceId("com.apple.keylayout.US"))?.use { us ->
    val result = us.translate(
        KeyboardTranslationRequest(
            virtualKeyCode = 0x00.toUShort(),
            action = KeyboardKeyAction.Down,
            modifierState = KeyboardModifierState(0u),
            keyboardType = keyboardType,
        ),
    )
    println(result.text)
}
```

Every operation — including `close()` — must run on the native main thread
(`NSThread.isMainThread`); Text Input Sources are not thread-safe. Opening a
layout never selects it. `selectKeyboardLayout` changes process-global user
keyboard state, so its real test is gated behind `KFFI_KEYBOARD_SELECTION_TEST=1`.

Ownership: each `UnicodeKeyboardLayout` retains its input source and layout data
and releases them (data, then source) on `close()`. `close()` requires the main
thread, is idempotent, and is retryable — an off-main call is refused and
releases nothing, and a failed release can be retried without double-releasing
the other reference; once cleanup starts, `translate` stays blocked. Opening
rejects empty layout data (`dataLength <= 0`) and a null layout pointer, and
cleanup is exception-safe (every release is attempted, a primary exception stays
primary, and cleanup failures are suppressed). The `UCKeyboardLayout` pointer is
borrowed from the retained data and never escapes. Dead-key state is caller-held
and opaque — feed
`KeyboardTranslationResult.deadKeyState` back into the next
`KeyboardTranslationRequest`. `KeyboardModifierState.carbonBits` uses the
`UCKeyTranslate` modifier format `((EventRecord.modifiers) >> 8) & 0xFF`
(option=0x08, shift=0x02, command=0x01, control=0x10). A failed translation
returns the raw status with empty units, null text and the input dead state, so
partial output never escapes. Layouts are located by filtering
`TISCreateInputSourceList` on `kTISPropertyInputSourceID` and
`kTISTypeKeyboardLayout` (the public SDK has no `TISCopyInputSourceWithIdentifier`).

### Keyboard-layout integration probe

The real macOS probe forks a JVM with `-XstartOnFirstThread` and opens two real
layouts — without selecting them — to assert differing output for one physical
key and a fixture-specific dead-key sequence. The verification gate
(`realLayoutsTranslateAndDeadKeyWithoutSelecting`) always executes verify mode
and requires the exact `KEYBOARD-LAYOUT-PROBE-PASS mode=verify` marker; an
inherited `KFFI_KEYBOARD_PROBE_MODE` cannot downgrade it:

```bash
KFFI_OBJC_INTEGRATION=1 ./gradlew :kffi-objc:objcIntegrationTest \
    --tests "org.graphiks.kffi.objc.KeyboardLayoutIntegrationTest.realLayoutsTranslateAndDeadKeyWithoutSelecting"
```

Fixture ids and the dead-key sequence are pinned from a read-only discovery run
and can be overridden per machine with `KFFI_KEYBOARD_LAYOUT_PRIMARY`,
`KFFI_KEYBOARD_LAYOUT_SECONDARY`, `KFFI_KEYBOARD_BASEKEY_CODE`,
`KFFI_KEYBOARD_DEADKEY_CODE`, `KFFI_KEYBOARD_DEADKEY_MODIFIER`,
`KFFI_KEYBOARD_DEADKEY_COMPOSED`, `KFFI_KEYBOARD_DEADKEY_STANDALONE` and
`KFFI_KEYBOARD_TYPE`. To dump available layout ids and probe translations
read-only when pinning fixtures, run the separate `discoverLayoutsDiagnostic`
test — a diagnostic, not the verification gate:

```bash
KFFI_OBJC_INTEGRATION=1 ./gradlew :kffi-objc:objcIntegrationTest \
    --tests "org.graphiks.kffi.objc.KeyboardLayoutIntegrationTest.discoverLayoutsDiagnostic"
```

Real selection runs only with `KFFI_KEYBOARD_SELECTION_TEST=1` and restores the
original source in `finally`, verifying the restoration before reporting success.

## Regenerate the bindings

Generation requires macOS, Xcode, Homebrew LLVM, and the initialized `kextract`
submodule:

```bash
git submodule update --init --recursive
LLVM_HOME="$(brew --prefix llvm)" scripts/gen-kffi-objc.sh
```

The generator inputs are the pinned `kextract` submodule, the selected Xcode
SDK, and the LLVM installation used to build `kextract`. Set `DEVELOPER_DIR`
and/or `SDKROOT` when regeneration must use a specific Xcode installation or
SDK. `LLVM_HOME` must be set explicitly when the local `kextract` executable
needs to be built; this avoids silently switching LLVM installations.

To verify that the checked-in sources match a fresh generation without
overwriting them, run:

```bash
LLVM_HOME="$(brew --prefix llvm)" scripts/gen-kffi-objc.sh --check
```

The input header is `kffi-objc/generation/ObjCSubset.h`. The generator's
framework list is maintained in `scripts/gen-kffi-objc.sh`; add a framework
there when extending the supported SDK surface.

## Tests

```bash
./gradlew :kffi-objc:jvmTest
```

The runtime test executes on macOS and is skipped on other JVM hosts.

### AppKit screenshot integration

The AppKit integration renders four colored quadrants through the generated
Objective-C bindings, encodes the result as PNG, validates the decoded pixels,
and writes the screenshot plus diagnostics to
`kffi-objc/build/objc-integration/`.

Run the self-contained local flow on macOS with:

```bash
scripts/run-objc-integration.sh
```

The same test is executed by the `objc-integration` CI job and the generated
`screenshot.png` is uploaded as a workflow artifact. To run the Gradle task
directly, opt in explicitly:

```bash
KFFI_OBJC_INTEGRATION=1 ./gradlew :kffi-objc:objcIntegrationTest
```

The direct Gradle task assumes a macOS AppKit runtime; the script performs the
platform check and sets the artifact directory.

## Managed display and memory-pressure services

The `org.graphiks.kffi.objc.appkit` package keeps CoreGraphics and Dispatch
pointers behind closeable JVM owners. Active displays can be enumerated as
detached immutable snapshots:

```kotlin
val displays: List<CGDisplaySnapshot> = AppKitDisplayServices.enumerate()
```

`AppKitDisplayServices.currentMode(displayId)` returns an
`OwnedCGDisplayMode`; close it after reading or applying the mode. Display
capture uses `withCapturedDisplay` or `withCapturedDisplays`, which guarantees
the matching CoreGraphics release on normal and exceptional exits.

`AppKitDisplayServices.allModes(displayId)` returns detached mode values with a
stable, non-negative I/O mode identity. The inventory fails rather than
publishing a partial list when an identity is negative or duplicated. The copied
CoreGraphics I/O flags keep otherwise similar modes distinguishable without
exposing a native mode reference. `CGDisplayReconfigurationObserver` delivers
detached display IDs and change flags; closing it revokes future Kotlin handler
admission before the native callback is unregistered.

On macOS 26+, `AppKitScreenServices.snapshots()` safely associates every
`NSScreen` with its `CGDirectDisplayID` and returns detached screen frame,
visible frame, scale factor, localized name, and primary status. It deliberately
does not guess this association on earlier releases from geometry or private
device-description keys.

`DispatchMemoryPressureSource` creates and resumes a private Dispatch source
for `WARN` and `CRITICAL` events. Closing it is idempotent, immediately revokes
new handler admission, requests cancellation, and defers native release until
the source and any already-admitted handler are quiescent:

```kotlin
DispatchMemoryPressureSource { event ->
    when (event) {
        DispatchMemoryPressureEvent.WARN -> trimCaches()
        DispatchMemoryPressureEvent.CRITICAL -> releaseOptionalResources()
    }
}.use {
    runApplicationLoop()
}
```

### Listen-only CoreGraphics event taps

`CGListenOnlyEventTap.preflight()` checks the current Input Monitoring permission without
requesting access or displaying a system prompt. Install a tap only when it returns
`EventTapPermissionState.Granted`:

```kotlin
val mask = 1L shl CGEventType.kCGEventMouseMoved.value.toInt()
if (CGListenOnlyEventTap.preflight() == EventTapPermissionState.Granted) {
    CGListenOnlyEventTap.install(mask) { event ->
        // The event is borrowed only for this handler invocation.
        observe(event)
    }.use {
        runApplicationLoop()
    }
}
```

The owner always creates a session-level `kCGEventTapOptionListenOnly` tap, so handlers cannot
modify or suppress events. Closing removes the run-loop source, disables the tap, revokes future
handler admission, and releases CoreFoundation resources after any already-admitted callback has
returned. The API never requests Input Monitoring permission; applications remain responsible for
explaining and initiating any permission flow separately.

## Managed process activation

An unbundled JVM process (one launched without an application bundle, such as a plain
`java` launcher) must perform both activation steps before AppKit initialization:
transform the process to a foreground application through the Process Manager, then
activate it through `NSRunningApplication`. Activating after
`NSApplication.sharedApplication()` is too late.

`AppKitProcessActivation.transformCurrentProcessToForeground()` performs the
transformation through the generated `TransformProcessType` / `ProcessSerialNumber`
bindings and returns a pointer-free `ProcessTransformResult`; the wrapper does not
activate the process itself:

```kotlin
val transformation = AppKitProcessActivation.transformCurrentProcessToForeground()
check(transformation.isSuccess) {
    "TransformProcessType failed with OSStatus ${transformation.status}"
}
val running = NSRunningApplication(NSRunningApplication.currentApplication())
check(
    running.activateWithOptions(
        NSApplicationActivationOptions.NSApplicationActivateAllWindows,
    ),
)
// Only now call NSApplication.sharedApplication() and finishLaunching().
```

The legacy `SetFrontProcess` and `GetCurrentProcess` calls are not needed for this
sequence.

## macOS AppKit baseline and passive ScreenCaptureKit control plane

The AppKit-oriented managed layer has a functional **macOS 13+** baseline for
ScreenCaptureKit. This is a capability boundary, not a global KFFI deployment-target increase:
bindings that are usable on earlier macOS releases remain independently usable. The
content-sharing picker is an optional **macOS 14+** capability and is always guarded at runtime.

`ScreenCaptureControlPlanes.capability()` is the macOS 13+ readiness check for a future capture
flow. It returns only detached Kotlin values: the current `MacOsVersion`, baseline availability,
the result of the non-prompting `CGPreflightScreenCaptureAccess()` query, and whether the macOS 14+
content-sharing picker API is available. It never calls `CGRequestScreenCaptureAccess`, enumerates
`SCShareableContent`, starts an `SCStream`, invokes `SCScreenshotManager`, or displays a picker:

```kotlin
val capability = ScreenCaptureControlPlanes.capability()
if (capability.supportsMacOs13Baseline && capability.preflightScreenCaptureAccess) {
    // A later capture layer can be enabled without this check having requested permission.
}
```

`ScreenCaptureSources.inspect()` exposes the same deliberately passive model. ScreenCaptureKit is
loaded lazily only after the macOS 13 runtime guard; picker availability is strictly a macOS 14+
capability flag and does not resolve or call picker classes on earlier releases.

The capability check and source model are non-prompting: they load the framework when supported
and call only `CGPreflightScreenCaptureAccess()`. Enumerating `SCShareableContent`, starting an
`SCStream`, taking a screenshot, presenting a picker, or requesting Screen Recording access are
intentionally outside this passive layer and can require Screen Recording permission. Similarly,
GameController and HID adapters observe actual connected hardware only when an application creates
them; no hardware discovery is performed by these capability checks.

`ScreenCaptureKitCaptures.reserve(target, callback)` is the explicit next step when a caller
needs a selected source but must not yet start frames. Its successful callback carries a
pointer-free `ScreenCaptureReservation`, including a detached source identity for direct display
and window choices. The reservation owns the native selection until `start(...)` transfers it to
the managed stream owner; closing it first releases that selection without creating an `SCStream`.
The system picker is resolved under the same macOS 14+ runtime guard.
`ScreenCaptureStreamConfiguration.minimumFrameInterval` is optional; when supplied, KFFI passes
its exact finite, positive Kotlin duration to `SCStreamConfiguration` as a valid nanosecond
CoreMedia time rather than silently retaining the framework default.
If the user dismisses that picker before selecting a source, reservation completion reports the
distinct `ScreenCaptureReservationResult.Cancelled` result rather than wrapping the decision in a
native failure.

## ScreenCaptureKit frame leases

The frame-delivery layer keeps `SCStream`, `CMSampleBuffer`, `CVPixelBuffer`, and `IOSurface`
private to KFFI. When a higher-level capture flow delivers a `ScreenCaptureFrameLease`, it is valid
only for the duration of that handler. Read `frame.width` for the exact full image width, then
call `copyPlanes(maxBytes)` inside the handler to obtain bounded, Kotlin-owned `ByteArray` plane
copies and their row/height metadata; `width` is not inferred from a padded row stride. No pointer
or native surface can escape:

```kotlin
fun consume(frame: ScreenCaptureFrameLease) {
    val width = frame.width
    val planes = frame.copyPlanes(maxBytes = 8 * 1024 * 1024)
    val pixels = planes.first().bytes
    process(pixels)
}
```

KFFI locks the underlying pixel buffer read-only, verifies the total padded plane size before it
reads a base address, copies the bytes, and unlocks in `finally`. The lease closes automatically
after the callback returns (and may also be closed explicitly); later calls to `copyPlanes` fail.
Callback exceptions are contained, and closing an output first removes it from `SCStream`, then
waits for deliveries already admitted before releasing its Objective-C receiver.

## GameController input observation

The generated GameController surface includes controllers, physical-input profiles, typed
elements, and connection/disconnection notification constants. Load the system framework before
using its generated classes or exported constants:

```kotlin
System.load("/System/Library/Frameworks/GameController.framework/GameController")
```

On macOS 13 or later, `GCPhysicalInputProfile.observeValueChanges` installs a managed Objective-C
block and returns an `AutoCloseable` owner:

```kotlin
profile.observeValueChanges { changedProfile, changedElement ->
    // Both wrappers are borrowed for this handler invocation only.
    consume(changedProfile, changedElement)
}.use {
    runApplicationLoop()
}
```

Closing the owner first clears the profile's native `valueDidChangeHandler`, then revokes callback
admission and releases the block after any already-admitted delivery returns. The generated
`GCControllerDidConnectNotification` and `GCControllerDidDisconnectNotification` constants can be
used with the existing managed `NSNotificationCenter.observe` adapter.

## GameController haptics

`GameControllerHaptics` owns a CoreHaptics engine created for the controller's guaranteed default
locality. Its public API exposes neither the engine pointer, native completion blocks, nor
`NSError`; creation and startup failures are returned as Kotlin `Result` values, with
`GameControllerHapticsException` carrying only a copied domain, code, and message:

```kotlin
val deviceHaptics = GCDeviceHaptics(controller.haptics())
GameControllerHaptics.create(deviceHaptics).getOrThrow().use { haptics ->
    haptics.start().getOrThrow()
    runApplicationLoop()
}
```

Closing the owner stops and releases the engine exactly once.

## HID gamepad lifecycle

`HidManager` observes gamepads through an IOKit dispatch queue and emits immutable registry-ID
snapshots through the existing `HidDeviceLifecycleHandler`. Devices already supported by
`GCController` are suppressed so one physical gamepad is not reported through both APIs:

```kotlin
val hid = HidManager.create { event ->
    consumeRegistryId(event.registryId, event.connected)
}
try {
    runApplicationLoop()
} finally {
    hid.close()
}
```

`close()` cancels IOKit delivery before revoking callback admission. `isQuiescent` becomes true
only after the native cancel handler has run, all admitted handlers have returned, and the HID
manager plus dispatch queue have been released.
