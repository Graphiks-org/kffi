package org.graphiks.kffi.objc

import java.io.File
import java.lang.foreign.MemorySegment
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
import org.graphiks.kffi.objc.managed.KeyboardInputSourceId
import org.graphiks.kffi.objc.managed.KeyboardInputSources
import org.graphiks.kffi.objc.managed.KeyboardKeyAction
import org.graphiks.kffi.objc.managed.KeyboardModifierState
import org.graphiks.kffi.objc.managed.KeyboardSelectionResult
import org.graphiks.kffi.objc.managed.KeyboardTranslationRequest
import org.junit.jupiter.api.Assumptions.assumeTrue

/**
 * Real macOS integration probe for the keyboard-layout managed API.
 *
 * The probe runs in a forked JVM started with `-XstartOnFirstThread` so TIS/UCKeyTranslate execute
 * on the native main thread. It only ever OPENS layouts; it never selects one, so shared user
 * keyboard state is untouched. Real selection is gated separately behind KFFI_KEYBOARD_SELECTION_TEST=1.
 *
 * The verification gate (realLayoutsTranslateAndDeadKeyWithoutSelecting) always runs verify mode and
 * requires the exact verify marker. discoverLayoutsDiagnostic is a separate read-only diagnostic used
 * to pin fixtures; it is not the verification gate and asserts only its own diagnostic marker.
 */
class KeyboardLayoutIntegrationTest {
    @Test
    fun realLayoutsTranslateAndDeadKeyWithoutSelecting() {
        assumeTrue(
            System.getProperty("os.name")?.startsWith("Mac OS") == true,
            "keyboard-layout integration requires macOS",
        )
        assumeTrue(
            System.getenv("KFFI_OBJC_INTEGRATION") == "1",
            "Set KFFI_OBJC_INTEGRATION=1 to run the keyboard-layout integration probe",
        )
        // Always execute verify mode explicitly; an inherited KFFI_KEYBOARD_PROBE_MODE must not
        // downgrade this gate. The exact verify marker is required.
        val output = forkProbe(KeyboardLayoutIntegrationProbe::class.java.name, mode = "verify")
        println("PROBE-OUTPUT-BEGIN\n$output\nPROBE-OUTPUT-END")
        assertTrue(output.contains("KEYBOARD-LAYOUT-PROBE-PASS mode=verify"), "probe did not complete verify mode:\n$output")
    }

    /**
     * Read-only discovery diagnostic. This is NOT the verification gate: it dumps available layout
     * ids and probes translations to help pin fixtures, and asserts only its own diagnostic marker.
     * It never selects an input source.
     */
    @Test
    fun discoverLayoutsDiagnostic() {
        assumeTrue(System.getProperty("os.name")?.startsWith("Mac OS") == true, "requires macOS")
        assumeTrue(System.getenv("KFFI_OBJC_INTEGRATION") == "1", "Set KFFI_OBJC_INTEGRATION=1")
        val output = forkProbe(KeyboardLayoutIntegrationProbe::class.java.name, mode = "discover")
        println("PROBE-OUTPUT-BEGIN\n$output\nPROBE-OUTPUT-END")
        assertTrue(output.contains("KEYBOARD-LAYOUT-DISCOVER-COMPLETE"), "discovery did not complete:\n$output")
    }

    @Test
    fun realSelectionRestoresOriginalSource() {
        assumeTrue(System.getProperty("os.name")?.startsWith("Mac OS") == true, "requires macOS")
        assumeTrue(System.getenv("KFFI_OBJC_INTEGRATION") == "1", "Set KFFI_OBJC_INTEGRATION=1")
        assumeTrue(
            System.getenv("KFFI_KEYBOARD_SELECTION_TEST") == "1",
            "Real TISSelectInputSource changes shared user keyboard state; " +
                "set KFFI_KEYBOARD_SELECTION_TEST=1 to opt in",
        )
        val output = forkProbe(KeyboardLayoutSelectionProbe::class.java.name)
        println("PROBE-OUTPUT-BEGIN\n$output\nPROBE-OUTPUT-END")
        assertTrue(output.contains("KEYBOARD-SELECTION-PROBE-PASS"), "selection probe did not pass:\n$output")
    }

    /**
     * Forks a probe main on the native main thread and returns its combined output.
     *
     * When [mode] is given it is passed as an explicit program argument AND pinned into the child
     * environment, so an inherited parent `KFFI_KEYBOARD_PROBE_MODE` can never change what the child
     * executes. The verification gate always passes mode="verify".
     */
    private fun forkProbe(mainClass: String, mode: String? = null): String {
        val command = mutableListOf(
            File(System.getProperty("java.home"), "bin/java").path,
            "-XstartOnFirstThread",
            "--enable-native-access=ALL-UNNAMED",
            "-cp",
            System.getProperty("java.class.path"),
            mainClass,
        )
        if (mode != null) command += mode
        val builder = ProcessBuilder(command).redirectErrorStream(true)
        if (mode != null) builder.environment()["KFFI_KEYBOARD_PROBE_MODE"] = mode
        val process = builder.start()
        val output = StringBuilder()
        val outputLock = Any()
        val reader = thread(start = true, isDaemon = true, name = "keyboard-layout-probe-output") {
            process.inputStream.bufferedReader().use { r ->
                val buffer = CharArray(4_096)
                while (true) {
                    val count = r.read(buffer)
                    if (count < 0) break
                    synchronized(outputLock) { output.append(buffer, 0, count) }
                }
            }
        }
        fun captured(): String = synchronized(outputLock) { output.toString() }
        val completed = process.waitFor(60, TimeUnit.SECONDS)
        if (!completed) {
            process.destroyForcibly()
            process.waitFor(5, TimeUnit.SECONDS)
            reader.join(5_000)
            error("keyboard-layout probe timed out; output:\n${captured()}")
        }
        reader.join(5_000)
        val exit = process.exitValue()
        val text = captured()
        assertEquals(0, exit, "probe exited $exit; output:\n$text")
        return text
    }
}

/** Read-only discovery + pinned-fixture verification probe. Never selects an input source. */
object KeyboardLayoutIntegrationProbe {
    @JvmStatic
    fun main(args: Array<String>) {
        ObjCRuntime.autoreleasePool {
            check(NSThread.isMainThread()) { "keyboard-layout probe must run on the native main thread" }
            // An explicit program argument wins over any inherited environment setting, so the
            // caller fully determines the mode and a persisted parent env cannot downgrade a gate.
            val mode = args.firstOrNull() ?: System.getenv("KFFI_KEYBOARD_PROBE_MODE") ?: "verify"
            if (mode == "discover") discover() else verify()
        }
    }

    private fun currentKeyboardType(): UInt {
        val source = CGEventSourceCreate(CGEventSourceStateID.kCGEventSourceStateCombinedSessionState)
        check(source != MemorySegment.NULL) { "CGEventSourceCreate returned null" }
        return try {
            CGEventSourceGetKeyboardType(source).toUInt()
        } finally {
            CFRelease(source)
        }
    }

    private fun discover() {
        val keyboardType = currentKeyboardType()
        println("DISCOVER keyboardType=$keyboardType")
        val layouts = KeyboardInputSources.keyboardLayouts(includeAllInstalled = true)
        println("DISCOVER layoutCount=${layouts.size}")
        layouts.forEach { println("DISCOVER layout id=${it.id.value} hasUnicodeData=${it.hasUnicodeLayoutData}") }

        // Probe one base keycode across every layout that has Unicode data, to find a differing pair.
        layouts.filter { it.hasUnicodeLayoutData }.forEach { info ->
            val layout = KeyboardInputSources.openKeyboardLayout(info.id, includeAllInstalled = true)
            if (layout == null) {
                println("DISCOVER open-FAILED id=${info.id.value}")
                return@forEach
            }
            try {
                val base = layout.translate(
                    KeyboardTranslationRequest(0x00.toUShort(), KeyboardKeyAction.Down, KeyboardModifierState(0u), keyboardType),
                )
                println("DISCOVER baseKey id=${info.id.value} text=${base.text} status=${base.status.rawValue}")
            } finally {
                layout.close()
            }
        }

        // Dead-key discovery on a target layout (env-overridable): sweep Option+keycode and report transitions.
        val targetId = System.getenv("KFFI_KEYBOARD_DEADKEY_LAYOUT") ?: "com.apple.keylayout.US"
        val first = layouts.firstOrNull { it.hasUnicodeLayoutData && it.id.value == targetId }
            ?: layouts.firstOrNull { it.hasUnicodeLayoutData }
        if (first != null) {
            val layout = KeyboardInputSources.openKeyboardLayout(first.id, includeAllInstalled = true)
            if (layout != null) {
                try {
                    println("DISCOVER deadkey-sweep id=${first.id.value}")
                    for (keycode in 0x00..0x30) {
                        // option = ((EventRecord.modifiers) >> 8) & 0xFF = 0x08
                        val modifier = 0x08u
                        val down = layout.translate(
                            KeyboardTranslationRequest(
                                keycode.toUShort(), KeyboardKeyAction.Down,
                                KeyboardModifierState(modifier), keyboardType,
                            ),
                        )
                        if (down.deadKeyState.isActive || down.status.rawValue != 0) {
                            val follow = layout.translate(
                                KeyboardTranslationRequest(
                                    keycode.toUShort(), KeyboardKeyAction.Down,
                                    KeyboardModifierState(0u), keyboardType,
                                    deadKeyState = down.deadKeyState,
                                ),
                            )
                            // Also probe allowDeadKeys=false on the same dead key.
                            val noDead = layout.translate(
                                KeyboardTranslationRequest(
                                    keycode.toUShort(), KeyboardKeyAction.Down,
                                    KeyboardModifierState(modifier), keyboardType,
                                    allowDeadKeys = false,
                                ),
                            )
                            println(
                                "DISCOVER deadkey id=${first.id.value} key=0x${keycode.toString(16)} " +
                                    "mod=0x${modifier.toString(16)} downText=${down.text} " +
                                    "downDead=${down.deadKeyState.rawValue} followText=${follow.text} " +
                                    "followDead=${follow.deadKeyState.rawValue} " +
                                    "noDeadText=${noDead.text} noDeadDead=${noDead.deadKeyState.rawValue}",
                            )
                        }
                    }
                } finally {
                    layout.close()
                }
            }
        }
        println("KEYBOARD-LAYOUT-DISCOVER-COMPLETE mode=discover")
    }

    private fun verify() {
        // Fixtures pinned from read-only discover runs on macOS 27 (keyboardType=40); every value is
        // env-overridable so the probe can be retargeted on other machines without code changes.
        val primaryId = System.getenv("KFFI_KEYBOARD_LAYOUT_PRIMARY") ?: "com.apple.keylayout.US"
        val secondaryId = System.getenv("KFFI_KEYBOARD_LAYOUT_SECONDARY") ?: "com.apple.keylayout.French"
        val baseKeyCode = (System.getenv("KFFI_KEYBOARD_BASEKEY_CODE") ?: "0x00").removePrefix("0x").toInt(16)
        val deadKeyCode = (System.getenv("KFFI_KEYBOARD_DEADKEY_CODE") ?: "0x0E").removePrefix("0x").toInt(16)
        // option = ((EventRecord.modifiers) >> 8) & 0xFF = 0x08 (CarbonCore/UnicodeUtilities.h).
        val deadKeyModifier = (System.getenv("KFFI_KEYBOARD_DEADKEY_MODIFIER") ?: "0x08").removePrefix("0x").toInt(16).toUInt()
        val deadKeyComposed = System.getenv("KFFI_KEYBOARD_DEADKEY_COMPOSED") ?: "é"
        val deadKeyStandalone = System.getenv("KFFI_KEYBOARD_DEADKEY_STANDALONE") ?: "´"
        val keyboardType = System.getenv("KFFI_KEYBOARD_TYPE")?.toUInt() ?: currentKeyboardType()
        println(
            "VERIFY keyboardType=$keyboardType primary=$primaryId secondary=$secondaryId " +
                "baseKey=0x${baseKeyCode.toString(16)} deadKey=0x${deadKeyCode.toString(16)} mod=0x${deadKeyModifier.toString(16)}",
        )

        val available = KeyboardInputSources.keyboardLayouts(includeAllInstalled = true).map { it.id.value }
        check(primaryId in available) { "primary fixture $primaryId missing; available=$available" }
        check(secondaryId in available) { "secondary fixture $secondaryId missing; available=$available" }

        // Open two real layouts WITHOUT selecting them; shared user keyboard state is untouched.
        val primary = KeyboardInputSources.openKeyboardLayout(KeyboardInputSourceId(primaryId), includeAllInstalled = true)
        val secondary = KeyboardInputSources.openKeyboardLayout(KeyboardInputSourceId(secondaryId), includeAllInstalled = true)
        check(primary != null) { "could not open primary $primaryId" }
        check(secondary != null) { "could not open secondary $secondaryId" }
        try {
            // Same physical key under two layouts must produce different logical output.
            val baseRequest = KeyboardTranslationRequest(
                baseKeyCode.toUShort(), KeyboardKeyAction.Down, KeyboardModifierState(0u), keyboardType,
            )
            val a = primary.translate(baseRequest)
            val b = secondary.translate(baseRequest)
            println("VERIFY sameKey primary=${a.text} secondary=${b.text}")
            check(a.status.isSuccess && b.status.isSuccess) { "base translation failed: $a / $b" }
            check(a.text != b.text) { "expected differing output for the same key, both were ${a.text}" }

            // Fixture-specific dead-key sequence on the primary layout.
            val deadPress = primary.translate(
                KeyboardTranslationRequest(
                    deadKeyCode.toUShort(), KeyboardKeyAction.Down,
                    KeyboardModifierState(deadKeyModifier), keyboardType,
                ),
            )
            println("VERIFY deadPress text=${deadPress.text} dead=${deadPress.deadKeyState.rawValue}")
            check(deadPress.status.isSuccess) { "dead-key press failed: $deadPress" }
            check(deadPress.deadKeyState.isActive) { "dead key did not arm: $deadPress" }
            check(deadPress.text.isNullOrEmpty()) { "dead key emitted text while arming: $deadPress" }

            val composed = primary.translate(
                KeyboardTranslationRequest(
                    deadKeyCode.toUShort(), KeyboardKeyAction.Down,
                    KeyboardModifierState(0u), keyboardType,
                    deadKeyState = deadPress.deadKeyState,
                ),
            )
            println("VERIFY composed text=${composed.text} dead=${composed.deadKeyState.rawValue}")
            check(composed.status.isSuccess) { "dead-key compose failed: $composed" }
            check(composed.text == deadKeyComposed) { "expected composed '$deadKeyComposed', got ${composed.text}" }

            // allowDeadKeys=false must not arm a dead-key state; it yields the standalone accent.
            val noDead = primary.translate(
                KeyboardTranslationRequest(
                    deadKeyCode.toUShort(), KeyboardKeyAction.Down,
                    KeyboardModifierState(deadKeyModifier), keyboardType,
                    allowDeadKeys = false,
                ),
            )
            println("VERIFY noDead text=${noDead.text} dead=${noDead.deadKeyState.rawValue}")
            check(noDead.status.isSuccess) { "allowDeadKeys=false translation failed: $noDead" }
            check(!noDead.deadKeyState.isActive) { "allowDeadKeys=false still armed a dead key: $noDead" }
            check(noDead.text == deadKeyStandalone) { "expected standalone '$deadKeyStandalone', got ${noDead.text}" }

            println("KEYBOARD-LAYOUT-PROBE-PASS mode=verify")
        } finally {
            primary.close()
            secondary.close()
        }
    }
}

/** Selection probe — ONLY run with explicit KFFI_KEYBOARD_SELECTION_TEST=1 opt-in. Restores state. */
object KeyboardLayoutSelectionProbe {
    @JvmStatic
    fun main(args: Array<String>) {
        ObjCRuntime.autoreleasePool {
            check(NSThread.isMainThread()) { "selection probe must run on the native main thread" }
            val original = KeyboardInputSources.currentInputSource()
            check(original != null) { "no current input source to restore" }
            println("SELECT original=${original.id.value}")
            val targetId = System.getenv("KFFI_KEYBOARD_LAYOUT_SECONDARY") ?: "com.apple.keylayout.French"
            try {
                val result = KeyboardInputSources.selectKeyboardLayout(KeyboardInputSourceId(targetId), includeAllInstalled = true)
                println("SELECT result=$result")
                check(result == KeyboardSelectionResult.Selected) { "selection failed: $result" }
                val now = KeyboardInputSources.currentInputSource()
                check(now?.id?.value == targetId) { "current source did not change: ${now?.id?.value}" }
            } finally {
                // Always restore the original source so shared user state is left unchanged, and
                // verify the restoration before the probe is allowed to report success: the restore
                // must report Selected AND a fresh read must again show the original id.
                val restored = KeyboardInputSources.selectKeyboardLayout(original.id, includeAllInstalled = true)
                val restoredNow = KeyboardInputSources.currentInputSource()
                check(restored == KeyboardSelectionResult.Selected) { "restore selection failed: $restored" }
                check(restoredNow?.id == original.id) {
                    "restore verification failed: current=${restoredNow?.id?.value}, expected=${original.id.value}"
                }
                println("SELECT restored=${original.id.value} verified")
            }
            println("KEYBOARD-SELECTION-PROBE-PASS")
        }
    }
}
