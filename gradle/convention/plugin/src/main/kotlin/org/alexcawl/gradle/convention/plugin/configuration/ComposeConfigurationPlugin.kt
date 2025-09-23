@file:OptIn(ExperimentalComposeLibrary::class)

package org.alexcawl.gradle.convention.plugin.configuration

import org.alexcawl.gradle.convention.common.androidMainDependencies
import org.alexcawl.gradle.convention.common.commonMainDependencies
import org.alexcawl.gradle.convention.common.commonTestDependencies
import org.alexcawl.gradle.convention.common.configuration.androidConfiguration
import org.alexcawl.gradle.convention.common.jvmMainDependencies
import org.alexcawl.gradle.convention.common.libs
import org.alexcawl.gradle.convention.common.plugin.ExtensionPlugin
import org.alexcawl.gradle.convention.plugin.entity.ModuleType
import org.alexcawl.gradle.convention.plugin.util.skikoNativeDistribution
import org.gradle.api.Project
import org.gradle.kotlin.dsl.findByType
import org.jetbrains.compose.ComposePlugin
import org.jetbrains.compose.ExperimentalComposeLibrary
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import kotlin.reflect.KClass

internal data class ComposeModuleExtension(val moduleType: ModuleType)

internal class ComposeConfigurationPlugin : ExtensionPlugin<ComposeModuleExtension>() {
    override val extensionType: KClass<ComposeModuleExtension> by extension()

    override fun Project.execute(extension: ComposeModuleExtension) {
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
            implementation(composePluginDependencies.runtime)
            implementation(composePluginDependencies.foundation)
            implementation(composePluginDependencies.ui)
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
