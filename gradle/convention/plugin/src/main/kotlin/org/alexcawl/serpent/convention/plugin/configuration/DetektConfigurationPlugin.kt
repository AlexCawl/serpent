package org.alexcawl.serpent.convention.plugin.configuration

import org.alexcawl.serpent.convention.common.configuration.DetektConfiguration
import org.alexcawl.serpent.convention.common.configuration.detektConfiguration
import org.gradle.api.Project

internal class DetektConfigurationPlugin : ConfigurationPlugin() {
    override fun Project.execute() {
        detektConfiguration { detektConfiguration: DetektConfiguration ->
            config.setFrom(
                with(receiver = detektConfiguration) { detektConfigPathValue }
            )
        }
    }
}
