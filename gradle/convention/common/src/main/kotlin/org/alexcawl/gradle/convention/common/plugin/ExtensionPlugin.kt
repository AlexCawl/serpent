package org.alexcawl.gradle.convention.common.plugin

import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType
import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KClass

public abstract class ExtensionPlugin<E : Any> : DslPlugin() {
    protected abstract val extensionType: KClass<E>

    final override fun Project.execute() {
        val extension: E = extensions.getByType<E>(type = extensionType)
        execute(extension = extension)
    }

    protected abstract fun Project.execute(extension: E)

    protected inline fun <T, reified V : Any> extension(): ReadOnlyProperty<T, KClass<V>> {
        return ReadOnlyProperty { _, _ -> V::class }
    }
}
