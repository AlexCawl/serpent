package org.alexcawl.gradle.convention.plugin.configuration

import org.alexcawl.gradle.convention.common.convention.Convention
import org.alexcawl.gradle.convention.common.convention.applyConvention
import org.alexcawl.gradle.convention.plugin.configuration.compose.AndroidComposeConvention
import org.alexcawl.gradle.convention.plugin.configuration.compose.CommonComposeConvention
import org.alexcawl.gradle.convention.plugin.configuration.compose.ComposeConvention
import org.alexcawl.gradle.convention.plugin.configuration.compose.JvmDesktopComposeConvention
import org.alexcawl.gradle.convention.plugin.configuration.compose.LinuxDesktopComposeConvention
import org.alexcawl.gradle.convention.plugin.configuration.compose.MacosDesktopComposeConvention
import org.alexcawl.gradle.convention.plugin.configuration.compose.WindowsDesktopComposeConvention
import org.alexcawl.gradle.convention.plugin.KmpTarget
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.Project

internal class ComposeMultiplatformConvention(
    private val moduleType: ModuleType,
    private val kmpTargets: List<KmpTarget>,
) : Convention {

    override fun Project.install() {
        applyConvention(convention = CommonComposeConvention(moduleType = moduleType))
        kmpTargets.forEach { kmpTarget: KmpTarget ->
            val targetConvention: ComposeConvention? = when (kmpTarget) {
                KmpTarget.ANDROID -> AndroidComposeConvention(moduleType = moduleType)
                KmpTarget.JVM -> JvmDesktopComposeConvention(moduleType = moduleType)
                KmpTarget.LINUX -> LinuxDesktopComposeConvention(moduleType = moduleType)
                KmpTarget.WINDOWS -> WindowsDesktopComposeConvention(moduleType = moduleType)
                KmpTarget.MACOS -> MacosDesktopComposeConvention(moduleType = moduleType)
                else -> null
            }
            if (targetConvention != null) {
                applyConvention(convention = targetConvention)
            }
        }
    }
}
