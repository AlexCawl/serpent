package org.alexcawl.serpent.convention.plugin.configuration

import org.alexcawl.serpent.convention.common.configuration.kotlinMultiplatformConfiguration
import org.gradle.api.Project

internal class MingwConfigurationPlugin : ConfigurationPlugin() {
    override fun Project.execute() {
        kotlinMultiplatformConfiguration {
            mingwX64()
        }
    }
}
