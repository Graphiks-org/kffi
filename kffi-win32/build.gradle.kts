import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `kotlin-multiplatform`
    id("ygdrasil.conventions.kmp-publish")
}

kotlin {
    jvmToolchain(25)

    jvm {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_25)
        }
    }

    sourceSets {
        jvmMain.dependencies {
            api(project(":kffi"))
        }
        jvmTest.dependencies {
            implementation(kotlin("test"))
        }
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

tasks.withType<Test>().configureEach {
    if (name == "jvmTest") {
        useJUnitPlatform()
    }
    testLogging {
        events("failed")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
        showStandardStreams = true
    }
    jvmArgs("--enable-native-access=ALL-UNNAMED")
}

val jvmTestTask = tasks.named<Test>("jvmTest")
// Native input generation stays in a separate, explicitly requested test artifact.
val nativeTestSupportJar = tasks.register<Jar>("nativeTestSupportJar") {
    dependsOn(tasks.named("jvmTestClasses"))
    archiveClassifier.set("native-test-support")
    from(jvmTestTask.map { it.testClassesDirs })
    include("org/graphiks/kffi/win32/testsupport/**")
}
publishing {
    publications.withType<org.gradle.api.publish.maven.MavenPublication>().configureEach {
        if (name == "jvm") artifact(nativeTestSupportJar)
    }
}
val win32IntegrationEnabled = providers.environmentVariable("KFFI_WIN32_INTEGRATION")
    .map { it == "1" }
    .orElse(false)

tasks.register<Test>("win32IntegrationTest") {
    group = "verification"
    description = "Runs owned Win32 native integration tests in fresh JVMs."

    dependsOn(tasks.named("jvmTestClasses"))
    testClassesDirs = jvmTestTask.get().testClassesDirs
    classpath = jvmTestTask.get().classpath
    useJUnitPlatform()
    // Raw-input registrations are process-lifetime; each integration class needs a fresh JVM.
    forkEvery = 1
    filter {
        includeTestsMatching("org.graphiks.kffi.win32.Win32WindowIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32ControlWindowIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32ManagedWindowIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32InputIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32WindowPropertiesIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32AdvancedWindowIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32TextServicesIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32DropServicesIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32RawInputIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32RawInputRouterIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32DisplaysIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32DisplayIdentityIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32DisplayModeLeaseIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32ExclusiveWindowPresentationIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32GraphicsCaptureIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32D3D12SwapchainIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32DesktopNotificationsIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32HidDevicesIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32XInputIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32PointerPacketsIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.win32.managed.Win32InteractionContextIntegrationTest")
    }

    systemProperty(
        "kffi.win32.defaultArtifactDir",
        layout.buildDirectory.dir("win32-integration").get().asFile.absolutePath,
    )
    onlyIf("KFFI_WIN32_INTEGRATION must equal 1") {
        win32IntegrationEnabled.get()
    }
}
