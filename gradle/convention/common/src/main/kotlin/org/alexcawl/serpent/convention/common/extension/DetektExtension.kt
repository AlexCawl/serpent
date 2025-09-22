package org.alexcawl.serpent.convention.common.extension

import io.gitlab.arturbosch.detekt.extensions.DetektExtension
import org.gradle.api.Project
import org.gradle.kotlin.dsl.findByType

@PublishedApi
internal val Project.detektExtension: DetektExtension?
    get() = extensions.findByType<DetektExtension>(DetektExtension::class)
