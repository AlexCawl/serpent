package org.alexcawl.serpent.convention.plugin.module

import org.alexcawl.serpent.convention.common.configuration.desktopConfiguration
import org.alexcawl.serpent.convention.common.projectVersionNameValue
import org.alexcawl.serpent.convention.plugin.BasePlugin
import org.alexcawl.serpent.convention.plugin.applyPlugin
import org.gradle.api.Project
import org.jetbrains.compose.desktop.application.dsl.TargetFormat

public class ApplicationModulePlugin : BasePlugin() {
    override fun Project.execute() {
        applyPlugin<CommonModuleExtension, CommonModulePlugin> {
            CommonModuleExtension(
                moduleType = ModuleType.APPLICATION,
                composeMode = ComposeMode.ENABLED,
                kmpTargets = enabledKmpTargets,
            )
        }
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
