package org.alexcawl.gradle.convention.common.configuration

import org.alexcawl.gradle.convention.common.extension.desktopExtension
import org.gradle.api.Project
import org.jetbrains.compose.desktop.DesktopExtension

@Throws(IllegalStateException::class)
public inline fun Project.desktopConfiguration(block: DesktopExtension.() -> Unit) {
    when (val extension: DesktopExtension? = desktopExtension) {
        null -> error("Compose desktop is not applied for ${project.name}")
        else -> extension.block()
    }
}

public inline fun Project.desktopConfiguration(
    applicationClass: String,
    applicationPackage: String,
    block: DesktopExtension.() -> Unit = {},
) {
    desktopConfiguration {
        application {
            mainClass = applicationClass
            nativeDistributions {
                packageName = applicationPackage
            }
        }
        block()
    }
}
