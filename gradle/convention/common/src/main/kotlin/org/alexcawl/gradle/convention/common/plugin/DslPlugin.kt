package org.alexcawl.gradle.convention.common.plugin

import org.gradle.api.Plugin
import org.gradle.api.Project

public abstract class DslPlugin : Plugin<Project> {
    final override fun apply(target: Project): Unit = target.execute()

    protected abstract fun Project.execute()
}
