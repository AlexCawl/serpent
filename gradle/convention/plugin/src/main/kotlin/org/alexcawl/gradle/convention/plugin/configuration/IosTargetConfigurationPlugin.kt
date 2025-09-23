package org.alexcawl.gradle.convention.plugin.configuration

import org.alexcawl.gradle.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.gradle.convention.common.plugin.DslPlugin
import org.gradle.api.Project

internal class IosTargetConfigurationPlugin : DslPlugin() {
    override fun Project.execute() {
        kotlinMultiplatformConfiguration {
            iosArm64()
            iosSimulatorArm64()
        }
    }
}
