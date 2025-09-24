package org.alexcawl.gradle.convention.plugin.configuration

import io.gitlab.arturbosch.detekt.Detekt
import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.alexcawl.gradle.convention.common.convention.Convention
import org.alexcawl.gradle.convention.common.libs
import org.alexcawl.gradle.convention.plugin.KmpTarget
import org.alexcawl.gradle.convention.plugin.util.resolveEnabledKmpTargets
import org.gradle.api.Project
import org.gradle.kotlin.dsl.findByType
import org.gradle.kotlin.dsl.withType

internal class DetektConvention private constructor(
    private val configFilePath: String,
    private val kmpTargets: List<KmpTarget>,
): Convention {
    override fun Project.install() {
        plugins.apply(DETEKT_PLUGIN_ID)
        detekt {
            config.setFrom(files(configFilePath))
            libs.versions.version.util.detekt.get()
            source.setFrom(files(kmpTargets.toDetektSources()))
            parallel = true
            autoCorrect = true
        }
        tasks.withType<Detekt>().configureEach {
            exclude("**/resources/**")
            exclude("**/build/**")
            exclude("**/.build/**")
            exclude("**/generated/**")
            exclude("**/.gradle/**")

            reports {
                xml.outputLocation.set(layout.buildDirectory.file("reports/detekt-${project.name}.xml"))
            }
        }
    }

    private fun Project.detekt(block: DetektExtension.() -> Unit) {
        val extension: DetektExtension? = detektExtension
        when (extension) {
            null -> error("Detekt plugin is not applied for ${project.name}")
            else -> extension.block()
        }
    }

    private fun List<KmpTarget>.toDetektSources(): List<String> {
        val targets: List<KmpTarget> = this
        return buildList {
            targets.forEach {
                add("src/${it.name}Main/kotlin")
                add("src/${it.name}Test/kotlin")
            }
            if (targets.count() > 1) {
                add("src/commonMain/kotlin")
                add("src/commonTest/kotlin")
            }
            if (targets.contains(KmpTarget.JS) || targets.contains(KmpTarget.WASM_JS)) {
                add("src/webMain/kotlin")
                add("src/webTest/kotlin")
            }
            if (targets.contains(KmpTarget.IOS) || targets.contains(KmpTarget.MACOS)) {
                add("src/appleMain/kotlin")
                add("src/appleTest/kotlin")
            }
        }
    }

    private val Project.detektExtension: DetektExtension?
        get() = extensions.findByType<DetektExtension>(DetektExtension::class)

    internal companion object {
        private const val DETEKT_PLUGIN_ID = "io.gitlab.arturbosch.detekt"

        internal fun Project.detektConvention(
            configFilePath: String = "${rootDir}/detekt.yml",
            kmpTargets: List<KmpTarget> = resolveEnabledKmpTargets(),
        ): DetektConvention = DetektConvention(
            configFilePath = configFilePath,
            kmpTargets = kmpTargets,
        )
    }
}
