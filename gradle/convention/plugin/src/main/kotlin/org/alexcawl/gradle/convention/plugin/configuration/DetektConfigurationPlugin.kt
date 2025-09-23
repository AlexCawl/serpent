package org.alexcawl.gradle.convention.plugin.configuration

import io.gitlab.arturbosch.detekt.Detekt
import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.alexcawl.gradle.convention.common.libs
import org.alexcawl.gradle.convention.common.plugin.ExtensionPlugin
import org.alexcawl.gradle.convention.plugin.entity.KmpTarget
import org.gradle.api.Project
import org.gradle.kotlin.dsl.findByType
import org.gradle.kotlin.dsl.withType
import kotlin.reflect.KClass

internal data class DefaultConfigurationExtension(
    val configFilePath: String,
    val kmpTargets: List<KmpTarget>,
)

internal class DefaultConfigurationPlugin : ExtensionPlugin<DefaultConfigurationExtension>() {
    override val extensionType: KClass<DefaultConfigurationExtension> by extension()

    override fun Project.execute(extension: DefaultConfigurationExtension) {
        detekt {
            config.setFrom(files(extension.configFilePath))
            libs.versions.version.util.detekt.get()
            source.setFrom(files(extension.kmpTargets.toDetektSources()))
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
        if (extension == null) {
            logger.warn("Detekt plugin is not applied for ${project.name}")
            return
        }
        extension.block()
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
}
