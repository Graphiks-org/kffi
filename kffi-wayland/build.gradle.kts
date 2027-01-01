import java.io.File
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
            api(project(":kffi-posix"))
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
    jvmArgs("--enable-native-access=ALL-UNNAMED")
    testLogging {
        events("failed")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
        showStandardStreams = true
    }
}

val jvmTestTask = tasks.named<Test>("jvmTest")
val waylandIntegrationEnabled = providers.environmentVariable("KFFI_WAYLAND_INTEGRATION")
    .map { it == "1" }
    .orElse(false)

tasks.register<Test>("waylandIntegrationTest") {
    group = "verification"
    description = "Runs the compositor-backed Wayland integration test."

    dependsOn(tasks.named("jvmTestClasses"))
    testClassesDirs = jvmTestTask.get().testClassesDirs
    classpath = jvmTestTask.get().classpath
    useJUnitPlatform()
    filter {
        includeTestsMatching("org.graphiks.kffi.wayland.WaylandIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.wayland.WaylandClientIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.wayland.WaylandShmRetireIntegrationTest")
        includeTestsMatching("org.graphiks.kffi.wayland.WaylandDataReceiveIntegrationTest")
    }

    systemProperty(
        "kffi.wayland.defaultArtifactDir",
        layout.buildDirectory.dir("wayland-integration").get().asFile.absolutePath,
    )
    onlyIf("KFFI_WAYLAND_INTEGRATION must equal 1") {
        waylandIntegrationEnabled.get()
    }
    doFirst {
        systemProperty(
            "kffi.wayland.testClasspath",
            (testClassesDirs + classpath).joinToString(File.pathSeparator),
        )
    }
}
