package org.alexcawl.serpent.convention.plugin.module

import org.gradle.api.Project

public class KotlinLibraryModulePlugin : ModulePlugin() {
    override fun Project.execute() {
        plugins.apply(KOTLIN_MULTIPLATFORM_PLUGIN_ID)
        plugins.apply(ANDROID_LIBRARY_PLUGIN_ID)
    }
}
