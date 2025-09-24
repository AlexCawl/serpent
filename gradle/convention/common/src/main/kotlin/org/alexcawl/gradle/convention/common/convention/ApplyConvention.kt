package org.alexcawl.gradle.convention.common.convention

import org.gradle.api.Project

public fun Project.applyConvention(convention: Convention): Unit = with(convention) {
    logger.warn("+${convention::class}")
    install()
}
