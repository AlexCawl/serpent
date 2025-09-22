@file:OptIn(ExperimentalComposeLibrary::class)

package org.alexcawl.serpent.convention.plugin.module

import org.alexcawl.serpent.convention.common.androidMainDependencies
import org.alexcawl.serpent.convention.common.commonMainDependencies
import org.alexcawl.serpent.convention.common.commonTestDependencies
import org.alexcawl.serpent.convention.common.configuration.androidConfiguration
import org.alexcawl.serpent.convention.common.jvmMainDependencies
import org.alexcawl.serpent.convention.common.libs
import org.alexcawl.serpent.convention.plugin.ExtensionPlugin
import org.alexcawl.serpent.convention.plugin.skikoNativeDistribution
import org.gradle.api.Project
import org.gradle.kotlin.dsl.findByType
import org.jetbrains.compose.ComposePlugin
import org.jetbrains.compose.ExperimentalComposeLibrary
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import kotlin.reflect.KClass

internal interface ComposeConfigurationExtension {
    var moduleType: ModuleType
}

internal class ComposeConfigurationPlugin : ExtensionPlugin<ComposeConfigurationExtension>() {
    override val extensionType: KClass<ComposeConfigurationExtension>
        get() = ComposeConfigurationExtension::class

    override fun Project.execute(extension: ComposeConfigurationExtension) {
        val moduleType: ModuleType = extension.moduleType
        val composePluginDependencies: ComposePlugin.Dependencies? = compose
        if (composePluginDependencies == null) {
            logger.warn("Compose plugin is not applied. Skipping installation of Compose dependencies in ${project.name}")
            return
        }
        androidConfiguration {
            buildFeatures {
                compose = true
            }
            composeOptions {
                kotlinCompilerExtensionVersion = libs.versions.version.common.kotlinLanguage.get()
            }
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
            when (moduleType) {
                ModuleType.LIBRARY ->
                    implementation(composePluginDependencies.desktop.common)

                ModuleType.APPLICATION ->
                    implementation(composePluginDependencies.desktop.currentOs)
            }
        }
    }

    private val Project.compose: ComposePlugin.Dependencies?
        get() = extensions.findByType<KotlinMultiplatformExtension>()
            ?.extensions
            ?.getByName("compose") as? ComposePlugin.Dependencies
}
