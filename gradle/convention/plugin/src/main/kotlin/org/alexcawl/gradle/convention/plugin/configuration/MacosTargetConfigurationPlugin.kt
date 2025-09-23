package org.alexcawl.gradle.convention.plugin.configuration

import org.alexcawl.gradle.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.gradle.convention.common.plugin.DslPlugin
import org.gradle.api.Project

internal class MacosTargetConfigurationPlugin : DslPlugin() {
    override fun Project.execute() {
        kotlinMultiplatformConfiguration {
            macosX64()
            macosArm64()
        }
    }
}
