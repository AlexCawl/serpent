package org.alexcawl.serpent.convention.common.configuration

import org.alexcawl.serpent.convention.common.extension.kotlinMultiplatformExtension
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

public inline fun Project.kotlinMultiplatformConfiguration(
    block: KotlinMultiplatformExtension.() -> Unit,
) {
    when (val extension: KotlinMultiplatformExtension? = kotlinMultiplatformExtension) {
        null -> logger.warn("Kotlin Multiplatform plugin is not applied for ${project.name}")
        else -> extension.block()
    }
}
