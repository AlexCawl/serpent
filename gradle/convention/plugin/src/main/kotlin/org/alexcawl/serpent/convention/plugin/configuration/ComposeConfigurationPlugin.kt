package org.alexcawl.serpent.convention.plugin.configuration

import org.alexcawl.serpent.convention.common.configuration.androidConfiguration
import org.alexcawl.serpent.convention.common.libs
import org.gradle.api.Project

internal class ComposeConfigurationPlugin : ConfigurationPlugin() {
    override fun Project.execute() {
        androidConfiguration {
            buildFeatures {
                compose = true
            }
            composeOptions {
                kotlinCompilerExtensionVersion = libs.versions.version.common.kotlinLanguage.get()
            }
        }
    }
}
