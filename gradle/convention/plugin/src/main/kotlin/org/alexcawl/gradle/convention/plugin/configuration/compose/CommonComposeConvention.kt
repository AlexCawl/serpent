@file:OptIn(ExperimentalComposeLibrary::class)

package org.alexcawl.gradle.convention.plugin.configuration.compose

import org.alexcawl.gradle.convention.common.commonMainDependencies
import org.alexcawl.gradle.convention.common.commonTestDependencies
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.Project
import org.jetbrains.compose.ComposePlugin
import org.jetbrains.compose.ExperimentalComposeLibrary

internal class CommonComposeConvention(
    override val moduleType: ModuleType,
) : ComposeConvention {

    override fun Project.installDependencies(composeDependencies: ComposePlugin.Dependencies) {
        commonMainDependencies {
            implementation(composeDependencies.runtime)
            implementation(composeDependencies.foundation)
            implementation(composeDependencies.ui)
            implementation(composeDependencies.components.resources)
            implementation(composeDependencies.components.uiToolingPreview)
        }
        commonTestDependencies {
            implementation(composeDependencies.uiTest)
        }
    }
}
