package org.alexcawl.gradle.convention.plugin.configuration.compose

import org.alexcawl.gradle.convention.common.configuration.desktopConfiguration
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.Project
import org.jetbrains.compose.desktop.application.dsl.TargetFormat

internal class LinuxDesktopComposeConvention(
    override val moduleType: ModuleType,
) : DesktopComposeConvention {

    override val desktopTargetFormats: Array<TargetFormat> =
        arrayOf(TargetFormat.Deb, TargetFormat.Rpm)

    override fun Project.installConfiguration() {
        if (moduleType == ModuleType.APPLICATION) {
            desktopConfiguration {
                nativeApplication {
                    distributions {
                        targetFormats(*desktopTargetFormats)
                    }
                }
            }
        }
    }
}
