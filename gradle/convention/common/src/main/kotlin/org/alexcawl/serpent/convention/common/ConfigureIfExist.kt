package org.alexcawl.serpent.convention.common

import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.findByType

public inline fun <reified T : Any> Project.configureIfExist(noinline action: T.() -> Unit) {
    if (extensions.findByType<T>() == null) {
        logger.warn("Extension ${T::class.java} not found in ${project.name}")
        return
    }
    extensions.configure(action)
}
