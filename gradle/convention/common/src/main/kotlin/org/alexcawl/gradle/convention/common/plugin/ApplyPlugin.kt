package org.alexcawl.gradle.convention.common.plugin

import org.gradle.api.Project
import org.gradle.kotlin.dsl.add
import org.gradle.kotlin.dsl.apply

public inline fun <reified E : Any, reified P : ExtensionPlugin<E>> Project.applyPlugin(
    extensionName: String? = null,
    factory: () -> E,
) {
    val name: String = extensionName
        ?: E::class.simpleName
        ?: error("Extension name is not specified")
    extensions.add<E>(publicType = E::class, name = name, extension = factory())
    plugins.apply(P::class)
}
