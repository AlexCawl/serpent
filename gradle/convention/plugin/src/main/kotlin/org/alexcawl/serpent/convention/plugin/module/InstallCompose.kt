@file:OptIn(ExperimentalComposeLibrary::class)

package org.alexcawl.serpent.convention.plugin.module

import org.alexcawl.serpent.convention.common.androidMainDependencies
import org.alexcawl.serpent.convention.common.commonMainDependencies
import org.alexcawl.serpent.convention.common.commonTestDependencies
import org.alexcawl.serpent.convention.common.jvmMainDependencies
import org.alexcawl.serpent.convention.plugin.configuration.ComposeConfigurationPlugin
import org.alexcawl.serpent.convention.plugin.skikoNativeDistribution
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.findByType
import org.jetbrains.compose.ComposePlugin
import org.jetbrains.compose.ExperimentalComposeLibrary
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

internal enum class InstallCompose {
    IN_LIBRARY,
    IN_APPLICATION,
}

internal fun Project.installCompose(mode: InstallCompose) {
    plugins.apply(type = ComposeConfigurationPlugin::class)
    val composePluginDependencies: ComposePlugin.Dependencies? = compose
    if (composePluginDependencies == null) {
        logger.warn("Compose plugin is not applied. Skipping installation of Compose dependencies in ${project.name}")
        return
    }
    commonMainDependencies {
        implementation(composePluginDependencies.foundation)
        implementation(composePluginDependencies.components.resources)
        implementation(composePluginDependencies.components.uiToolingPreview)
    }

    commonTestDependencies {
        implementation(composePluginDependencies.uiTest)
    }

    androidMainDependencies {
        implementation(composePluginDependencies.preview)
        implementation(composePluginDependencies.uiTooling)
    }

    jvmMainDependencies {
        implementation(skikoNativeDistribution)
        when (mode) {
            InstallCompose.IN_LIBRARY -> implementation(composePluginDependencies.desktop.common)
            InstallCompose.IN_APPLICATION -> implementation(composePluginDependencies.desktop.currentOs)
        }
    }
}

internal val Project.compose: ComposePlugin.Dependencies?
    get() = extensions.findByType<KotlinMultiplatformExtension>()
        ?.extensions
        ?.getByName("compose") as? ComposePlugin.Dependencies
