package org.alexcawl.serpent.convention.plugin.configuration

import org.gradle.api.Project
import org.gradle.kotlin.dsl.getByType
import kotlin.reflect.KClass

internal abstract class ExtensionConfigurationPlugin<E : Any> : ConfigurationPlugin() {
    protected abstract val extensionType: KClass<E>

    final override fun Project.execute() {
        val extension: E = extensions.getByType<E>(type = extensionType)
        execute(extension = extension)
    }

    protected abstract fun Project.execute(extension: E)
}
