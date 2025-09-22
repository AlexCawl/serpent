package org.alexcawl.serpent.convention.plugin.configuration

import org.alexcawl.serpent.convention.common.configuration.kotlinMultiplatformConfiguration
import org.gradle.api.Project

internal class IosConfigurationPlugin: ConfigurationPlugin() {
    override fun Project.execute() {
        kotlinMultiplatformConfiguration {
            iosX64()
            iosArm64()
            iosSimulatorArm64()
        }
    }
}
