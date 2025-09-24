package org.alexcawl.gradle.convention.plugin.configuration.compose

import org.alexcawl.gradle.convention.common.androidMainDependencies
import org.alexcawl.gradle.convention.common.configuration.androidConfiguration
import org.alexcawl.gradle.convention.common.libs
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.Project
import org.jetbrains.compose.ComposePlugin

internal class AndroidComposeConvention(
    override val moduleType: ModuleType,
) : ComposeConvention {

    override fun Project.installConfiguration() {
        androidConfiguration {
            buildFeatures {
                compose = true
            }
            composeOptions {
                kotlinCompilerExtensionVersion = libs.versions.version.common.kotlinLanguage.get()
            }
        }
    }

    override fun Project.installDependencies(composeDependencies: ComposePlugin.Dependencies) {
        androidMainDependencies {
            implementation(composeDependencies.preview)
            implementation(composeDependencies.uiTooling)
        }
    }
}
