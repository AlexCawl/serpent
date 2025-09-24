package org.alexcawl.gradle.convention.plugin.configuration

import org.alexcawl.gradle.convention.common.convention.Convention
import org.alexcawl.gradle.convention.common.convention.applyConvention
import org.alexcawl.gradle.convention.plugin.configuration.target.AndroidTargetConvention.Companion.androidTargetConvention
import org.alexcawl.gradle.convention.plugin.configuration.target.CommonTargetConvention
import org.alexcawl.gradle.convention.plugin.configuration.target.IosTargetConvention.Companion.iosTargetConvention
import org.alexcawl.gradle.convention.plugin.configuration.target.JsTargetConvention
import org.alexcawl.gradle.convention.plugin.configuration.target.JvmTargetConvention.Companion.jvmTargetConvention
import org.alexcawl.gradle.convention.plugin.configuration.target.LinuxTargetConvention
import org.alexcawl.gradle.convention.plugin.configuration.target.MacosTargetConvention
import org.alexcawl.gradle.convention.plugin.configuration.target.TargetConvention
import org.alexcawl.gradle.convention.plugin.configuration.target.WasmJsTargetConvention
import org.alexcawl.gradle.convention.plugin.configuration.target.WindowsTargetConvention
import org.alexcawl.gradle.convention.plugin.KmpTarget
import org.alexcawl.gradle.convention.plugin.ModuleType
import org.gradle.api.Project

internal class KotlinMultiplatformConvention(
    private val moduleType: ModuleType,
    private val kmpTargets: List<KmpTarget>,
) : Convention {

    override fun Project.install() {
        applyConvention(convention = CommonTargetConvention(moduleType = moduleType))
        kmpTargets.forEach { kmpTarget: KmpTarget ->
            val targetConvention: TargetConvention = when (kmpTarget) {
                KmpTarget.ANDROID -> androidTargetConvention(moduleType = moduleType)
                KmpTarget.IOS -> iosTargetConvention(moduleType = moduleType)
                KmpTarget.JS -> JsTargetConvention(moduleType = moduleType)
                KmpTarget.WASM_JS -> WasmJsTargetConvention(moduleType = moduleType)
                KmpTarget.JVM -> jvmTargetConvention(moduleType = moduleType)
                KmpTarget.LINUX -> LinuxTargetConvention(moduleType = moduleType)
                KmpTarget.WINDOWS -> WindowsTargetConvention(moduleType = moduleType)
                KmpTarget.MACOS -> MacosTargetConvention(moduleType = moduleType)
            }
            applyConvention(convention = targetConvention)
        }
    }
}
