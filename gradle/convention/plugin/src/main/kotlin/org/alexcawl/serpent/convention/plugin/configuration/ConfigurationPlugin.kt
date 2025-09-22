package org.alexcawl.serpent.convention.plugin.configuration

import org.gradle.api.Plugin
import org.gradle.api.Project

internal abstract class ConfigurationPlugin : Plugin<Project> {
    final override fun apply(target: Project): Unit = target.execute()

    protected abstract fun Project.execute()
}
