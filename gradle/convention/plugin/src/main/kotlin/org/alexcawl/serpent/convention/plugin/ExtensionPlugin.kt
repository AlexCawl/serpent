package org.alexcawl.serpent.convention.plugin

import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.create
import org.gradle.kotlin.dsl.getByType
import kotlin.reflect.KClass

internal abstract class ExtensionPlugin<E : Any> : BasePlugin() {
    protected abstract val extensionType: KClass<E>

    final override fun Project.execute() {
        val extension: E = extensions.getByType<E>(type = extensionType)
        execute(extension = extension)
    }

    protected abstract fun Project.execute(extension: E)
}

internal inline fun <reified E : Any, reified P : ExtensionPlugin<E>> Project.extensionPlugin(
    extensionName: String,
    noinline extension: E.() -> Unit,
) {
    extensions.create<E>(name = extensionName)
    configure<E>(configuration = extension)
    plugins.apply(P::class)
}
