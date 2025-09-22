package org.alexcawl.serpent.convention.common.extension

import org.gradle.api.Project
import org.gradle.kotlin.dsl.findByType
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmExtension

@PublishedApi
internal val Project.jvmExtension: KotlinJvmExtension?
    get() = extensions.findByType(KotlinJvmExtension::class)
