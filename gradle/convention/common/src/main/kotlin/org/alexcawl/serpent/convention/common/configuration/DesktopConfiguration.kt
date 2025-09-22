package org.alexcawl.serpent.convention.common.configuration

import org.alexcawl.serpent.convention.common.extension.desktopExtension
import org.gradle.api.Project
import org.jetbrains.compose.desktop.DesktopExtension

public inline fun Project.desktopConfiguration(block: DesktopExtension.() -> Unit) {
    when (val extension: DesktopExtension? = desktopExtension) {
        null -> logger.warn("Compose desktop is not applied for ${project.name}")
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
