plugins {
    `kotlin-multiplatform`
}

val benchFixtureHeaderDir = layout.projectDirectory.dir("../kffi-benchmark-jvm/src/jmh/resources")
val benchFixtureSource = layout.projectDirectory.file("../kffi-benchmark-jvm/src/jmh/resources/bench_fixture.c")
val benchFixtureOutputDirectory = layout.buildDirectory.dir("bench-fixture")

val benchFixtureArm64Directory = benchFixtureOutputDirectory.map { it.dir("arm64") }
val benchFixtureArm64Object = benchFixtureArm64Directory.map { it.file("bench_fixture.o") }
val benchFixtureArm64Archive = benchFixtureArm64Directory.map { it.file("libbench_fixture.a") }

val compileBenchFixtureObjectArm64 = tasks.register<Exec>("compileBenchFixtureObjectArm64") {
    group = "verification"
    description = "Compiles the bench fixture for the macOS arm64 native harness."
    inputs.file(benchFixtureSource)
    outputs.file(benchFixtureArm64Object)
    doFirst { benchFixtureArm64Directory.get().asFile.mkdirs() }
    commandLine(
        "cc", "-std=c11", "-fPIC", "-pthread", "-O2", "-arch", "arm64", "-c",
        benchFixtureSource.asFile.absolutePath,
        "-o", benchFixtureArm64Object.get().asFile.absolutePath,
    )
}

val archiveBenchFixtureArm64 = tasks.register<Exec>("archiveBenchFixtureArm64") {
    group = "verification"
    description = "Archives the bench fixture for the macOS arm64 native harness cinterop."
    dependsOn(compileBenchFixtureObjectArm64)
    inputs.file(benchFixtureArm64Object)
    outputs.file(benchFixtureArm64Archive)
    doFirst { benchFixtureArm64Directory.get().asFile.mkdirs() }
    commandLine(
        "ar", "rcs",
        benchFixtureArm64Archive.get().asFile.absolutePath,
        benchFixtureArm64Object.get().asFile.absolutePath,
    )
}

kotlin {
    val macosArm64Target = macosArm64()
    applyDefaultHierarchyTemplate()

    sourceSets {
        val macosMain by getting {
            dependencies {
                implementation(project(":kffi"))
                implementation(project(":kffi-benchmark-spi"))
            }
        }
    }

    val benchInteropArm64 = macosArm64Target.compilations.getByName("main").cinterops.create("benchFixture") {
        defFile(project.file("src/nativeInterop/cinterop/benchFixture.def"))
        includeDirs(benchFixtureHeaderDir.asFile.absolutePath)
        extraOpts("-libraryPath", benchFixtureArm64Directory.get().asFile.absolutePath)
    }
    tasks.named(benchInteropArm64.interopProcessingTaskName) {
        dependsOn(archiveBenchFixtureArm64)
    }

    macosArm64Target.binaries {
        executable("benchmark") {
            entryPoint = "org.graphiks.kffi.benchmark.native.main"
        }
    }

    val runBenchmarkNative = tasks.register<Exec>("runBenchmarkNative") {
        group = "verification"
        description = "Runs the Kotlin/Native benchmark harness and prints the markdown report."
        dependsOn("linkBenchmarkDebugExecutableMacosArm64")
        val binary = macosArm64Target.binaries.getExecutable("benchmark", "DEBUG")
        doFirst {
            commandLine(binary.outputFile.absolutePath)
        }
    }
}
