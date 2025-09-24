package org.alexcawl.gradle.convention.plugin.configuration.compose

import org.alexcawl.gradle.convention.common.configuration.desktopConfiguration
import org.alexcawl.gradle.convention.common.jvmMainDependencies
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.alexcawl.gradle.convention.plugin.util.skikoNativeDistribution
import org.gradle.api.Project
import org.gradle.nativeplatform.platform.OperatingSystem
import org.gradle.nativeplatform.platform.internal.DefaultNativePlatform
import org.jetbrains.compose.ComposePlugin
import org.jetbrains.compose.desktop.application.dsl.TargetFormat

internal class JvmDesktopComposeConvention(
    override val moduleType: ModuleType,
) : DesktopComposeConvention {

    override val desktopTargetFormats: Array<TargetFormat>
        get() {
            val currentOs: OperatingSystem = DefaultNativePlatform.getCurrentOperatingSystem()
            return when {
                currentOs.isLinux -> arrayOf(TargetFormat.Deb, TargetFormat.Rpm)
                currentOs.isMacOsX -> arrayOf(TargetFormat.Dmg, TargetFormat.Pkg)
                currentOs.isWindows -> arrayOf(TargetFormat.Msi, TargetFormat.Exe)
                else -> error("Unsupported operating system: ${currentOs.displayName}")
            }
        }

    override fun Project.installConfiguration() {
        if (moduleType == ModuleType.APPLICATION) {
            desktopConfiguration {
                application {
                    nativeDistributions {
                        targetFormats(*desktopTargetFormats)
                    }
                }
            }
        }
    }

    override fun Project.installDependencies(composeDependencies: ComposePlugin.Dependencies) {
        jvmMainDependencies {
            implementation(skikoNativeDistribution)
            when (moduleType) {
                ModuleType.LIBRARY -> implementation(composeDependencies.desktop.common)
                ModuleType.APPLICATION -> implementation(composeDependencies.desktop.currentOs)
            }
        }
    }
}
