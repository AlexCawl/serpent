package org.alexcawl.serpent.convention.plugin.module

import org.gradle.api.Project

public class ComposeLibraryModulePlugin : ModulePlugin() {
    override fun Project.execute() {
        plugins.apply(KOTLIN_MULTIPLATFORM_PLUGIN_ID)
        plugins.apply(ANDROID_LIBRARY_PLUGIN_ID)
        plugins.apply(COMPOSE_MULTIPLATFORM_PLUGIN_ID)
        plugins.apply(COMPOSE_COMPILER_PLUGIN_ID)
        installCompose(mode = InstallCompose.IN_LIBRARY)
    }
}
