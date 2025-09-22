package org.alexcawl.serpent.convention.common.configuration

import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.alexcawl.serpent.convention.common.extension.detektExtension
import org.gradle.api.Project
import java.io.File

public inline fun Project.detektConfiguration(
    block: DetektExtension.(DetektConfiguration) -> Unit,
) {
    when (val extension: DetektExtension? = detektExtension) {
        null -> logger.warn("Detekt plugin is not applied for ${project.name}")
        else -> extension.block(DetektConfigurationImpl)
    }
}

public interface DetektConfiguration {
    public val Project.detektConfigPathValue: String
}

@PublishedApi
internal object DetektConfigurationImpl : DetektConfiguration {
    override val Project.detektConfigPathValue: String
        get() = File(rootDir.absolutePath, "detekt.yml").absolutePath
}
