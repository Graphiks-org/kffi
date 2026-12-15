@file:OptIn(ExperimentalKotlinGradlePluginApi::class)

package ygdrasil.conventions

import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.plugin.KotlinPublicationFormat

plugins {
    id("com.vanniktech.maven.publish")
}

// Kotlin 2.5.0 publication format: the platform artifacts (everything except JVM and
// Android) ship inside a single XZ-compressed `.kar` archive instead of a separate
// directory of files per target, which keeps the Maven Central upload small. The format
// only exists for Kotlin Multiplatform projects; the Android-only modules published here
// keep a single JVM/Android artifact and are left untouched.
plugins.withId("org.jetbrains.kotlin.multiplatform") {
    extensions.configure<KotlinMultiplatformExtension> {
        publishing {
            publicationFormat.set(KotlinPublicationFormat.KOTLIN_ARCHIVE)
        }
    }
}

group = "org.graphiks.kffi"
version = (project.findProperty("releaseVersion") as? String)
    ?.trim()
    ?.takeIf { it.isNotBlank() }
    ?: "1.0.0-SNAPSHOT"

val isPublishing = project.findProperty("signingInMemoryKey")?.toString()?.trim()?.isNotBlank() == true
    || project.findProperty("signing.keyId")?.toString()?.trim()?.isNotBlank() == true

mavenPublishing {
    if (isPublishing) {
        publishToMavenCentral()
        signAllPublications()
    }
    coordinates(group.toString(), project.name.removePrefix("kffi-"), version.toString())

    pom {
        // A searchable display name on Maven Central, following the Kalligraphie convention:
        // `:kffi-harfbuzz` publishes as "Kffi Harfbuzz" rather than the bare module name,
        // while the module keeps its `kffi-` Gradle project name.
        name.set(
            project.name.split('-').joinToString(" ") { segment ->
                segment.replaceFirstChar { it.uppercaseChar() }
            }
        )
        description.set("Kffi multiplatform FFI support for Kotlin")
        url.set("https://github.com/Graphiks-org/kffi")
        inceptionYear.set("2024")

        licenses {
            license {
                name.set("MIT")
                url.set("https://opensource.org/license/MIT")
            }
        }

        developers {
            developer {
                id.set("amommers")
                name.set("Alexandre Mommers")
            }
        }

        scm {
            connection.set("scm:git:https://github.com/Graphiks-org/kffi.git")
            developerConnection.set("scm:git:ssh://github.com/Graphiks-org/kffi.git")
            url.set("https://github.com/Graphiks-org/kffi")
        }
    }
}
