package org.alexcawl.serpent.convention.plugin

import org.gradle.api.Project
import org.gradle.kotlin.dsl.add
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.getByType
import kotlin.reflect.KClass
import kotlin.reflect.jvm.jvmName

internal abstract class ExtensionPlugin<E : Any> : BasePlugin() {
    protected abstract val extensionType: KClass<E>

    final override fun Project.execute() {
        val extension: E = extensions.getByType<E>(type = extensionType)
        execute(extension = extension)
    }

    protected abstract fun Project.execute(extension: E)
}

internal inline fun <reified E : Any, reified P : ExtensionPlugin<E>> Project.applyPlugin(
    extensionName: String = E::class.jvmName,
    extension: () -> E,
) {
    extensions.add<E>(publicType = E::class, name = extensionName, extension = extension())
    plugins.apply(P::class)
}
