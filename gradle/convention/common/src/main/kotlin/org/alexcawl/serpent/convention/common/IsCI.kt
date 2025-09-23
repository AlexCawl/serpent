package org.alexcawl.serpent.convention.common

import org.gradle.api.Project

public val Project.isCI: Boolean
    get() = providers.environmentVariable("CI")
        .getOrElse("${false}")
        .toBoolean() || providers.gradleProperty("ci").isPresent
