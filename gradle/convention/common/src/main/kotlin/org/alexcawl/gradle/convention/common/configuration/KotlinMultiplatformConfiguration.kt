package org.alexcawl.gradle.convention.common.configuration

import org.alexcawl.gradle.convention.common.extension.kotlinMultiplatformExtension
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

@Throws(IllegalStateException::class)
public inline fun Project.kotlinMultiplatformConfiguration(
    block: KotlinMultiplatformExtension.() -> Unit,
) {
    when (val extension: KotlinMultiplatformExtension? = kotlinMultiplatformExtension) {
        null -> error("Kotlin Multiplatform plugin is not applied for ${project.name}")
        else -> extension.block()
    }
}
