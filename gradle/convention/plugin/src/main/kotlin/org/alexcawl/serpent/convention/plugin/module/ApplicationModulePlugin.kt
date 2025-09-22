package org.alexcawl.serpent.convention.plugin.module

import org.alexcawl.serpent.convention.common.configuration.desktopConfiguration
import org.alexcawl.serpent.convention.common.projectVersionNameValue
import org.gradle.api.Project
import org.jetbrains.compose.desktop.application.dsl.TargetFormat

public class ApplicationModulePlugin : ModulePlugin() {
    override fun Project.execute() {
        plugins.apply(KOTLIN_MULTIPLATFORM_PLUGIN_ID)
        plugins.apply(ANDROID_APPLICATION_PLUGIN_ID)
        plugins.apply(COMPOSE_MULTIPLATFORM_PLUGIN_ID)
        plugins.apply(COMPOSE_COMPILER_PLUGIN_ID)
        installCompose(mode = InstallCompose.IN_APPLICATION)
        desktopConfiguration {
            application {
                nativeDistributions {
                    targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
                    packageVersion = projectVersionNameValue
                }
            }
        }
    }
}