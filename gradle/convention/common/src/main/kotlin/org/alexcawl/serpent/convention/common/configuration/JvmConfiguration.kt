package org.alexcawl.serpent.convention.common.configuration

import org.alexcawl.serpent.convention.common.extension.jvmExtension
import org.gradle.api.Project
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.kotlin.dsl.withType
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmCompilerOptions
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmExtension
import org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile

public inline fun Project.jvmConfiguration(block: KotlinJvmExtension.() -> Unit) {
    when (val extension: KotlinJvmExtension? = jvmExtension) {
        null -> logger.warn("Jvm plugin is not applied for ${project.name}")
        else -> extension.block()
    }
}

public inline fun Project.kotlinCompilerConfiguration(
    crossinline block: KotlinJvmCompilerOptions.() -> Unit,
) {
    tasks.withType<KotlinJvmCompile>().configureEach {
        compilerOptions {
            block()
        }
    }
}

public inline fun Project.javaCompilerConfiguration(
    crossinline block: JavaCompile.() -> Unit,
) {
    tasks.withType<JavaCompile>().configureEach {
        block(this)
    }
}
