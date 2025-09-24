package org.alexcawl.gradle.convention.plugin.configuration

import org.alexcawl.gradle.convention.common.configuration.kotlinMultiplatformConfiguration
import org.alexcawl.gradle.convention.common.plugin.ExtensionPlugin
import org.alexcawl.gradle.convention.common.plugin.applyPlugin
import org.alexcawl.gradle.convention.plugin.entity.ComposeMode
import org.alexcawl.gradle.convention.plugin.entity.KmpTarget
import org.alexcawl.gradle.convention.plugin.entity.ModuleType
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import kotlin.reflect.KClass

internal data class DefaultConfigurationExtension(
    val moduleType: ModuleType,
    val composeMode: ComposeMode,
    val kmpTargets: List<KmpTarget>,
)

internal class DefaultConfigurationPlugin : ExtensionPlugin<DefaultConfigurationExtension>() {
    override val extensionType: KClass<DefaultConfigurationExtension> by extension()

    override fun Project.execute(extension: DefaultConfigurationExtension) {
        // Common
        plugins.apply(KOTLIN_MULTIPLATFORM_PLUGIN_ID)
        kotlinMultiplatformConfiguration(KotlinMultiplatformExtension::explicitApi)
        when (extension.moduleType) {
            ModuleType.LIBRARY -> plugins.apply(ANDROID_LIBRARY_PLUGIN_ID)
            ModuleType.APPLICATION -> plugins.apply(ANDROID_APPLICATION_PLUGIN_ID)
        }
        when (extension.composeMode) {
            ComposeMode.DISABLED -> Unit
            ComposeMode.ENABLED -> {
                plugins.apply(COMPOSE_MULTIPLATFORM_PLUGIN_ID)
                plugins.apply(COMPOSE_COMPILER_PLUGIN_ID)
                applyPlugin<ComposeModuleExtension, ComposeConfigurationPlugin> {
                    ComposeModuleExtension(moduleType = extension.moduleType)
                }
            }
        }

        // Platforms
        extension.kmpTargets.forEach { kmpTarget: KmpTarget ->
            when (kmpTarget) {
                KmpTarget.ANDROID -> plugins.apply(type = AndroidTargetConfigurationPlugin::class)
                KmpTarget.IOS -> {
                    applyPlugin<IosTargetConfigurationExtension, IosTargetConfigurationPlugin> {
                        IosTargetConfigurationExtension(moduleType = extension.moduleType)
                    }
                }
                KmpTarget.JS -> plugins.apply(type = JsTargetConfigurationPlugin::class)
                KmpTarget.WASM_JS -> plugins.apply(type = WasmJsTargetConfigurationPlugin::class)
                KmpTarget.JVM -> plugins.apply(type = JvmTargetConfigurationPlugin::class)
                KmpTarget.LINUX -> plugins.apply(type = LinuxTargetConfigurationPlugin::class)
                KmpTarget.WINDOWS -> plugins.apply(type = MingwTargetConfigurationPlugin::class)
                KmpTarget.MACOS -> plugins.apply(type = MacosTargetConfigurationPlugin::class)
            }
        }

        // Detekt
        plugins.apply(DETEKT_PLUGIN_ID)
        applyPlugin<DetektConfigurationExtension, DetektConfigurationPlugin> {
            DetektConfigurationExtension(
                configFilePath = "${rootDir}/detekt.yml",
                kmpTargets = extension.kmpTargets,
            )
        }
    }

    private companion object Plugins {
        private const val COMPOSE_MULTIPLATFORM_PLUGIN_ID: String = "org.jetbrains.compose"
        private const val COMPOSE_COMPILER_PLUGIN_ID: String = "org.jetbrains.kotlin.plugin.compose"
        private const val KOTLIN_MULTIPLATFORM_PLUGIN_ID: String = "org.jetbrains.kotlin.multiplatform"
        private const val ANDROID_APPLICATION_PLUGIN_ID: String = "com.android.application"
        private const val ANDROID_LIBRARY_PLUGIN_ID: String = "com.android.library"
        private const val DETEKT_PLUGIN_ID = "io.gitlab.arturbosch.detekt"
    }
}
