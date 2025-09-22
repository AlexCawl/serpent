package org.alexcawl.serpent.convention.plugin.module

import org.alexcawl.serpent.convention.plugin.BasePlugin
import org.alexcawl.serpent.convention.plugin.extensionPlugin
import org.gradle.api.Project

public class KotlinLibraryModulePlugin : BasePlugin() {
    override fun Project.execute() {
        extensionPlugin<BaseModuleExtension, BaseModulePlugin>(extensionName = "module") {
            moduleType = ModuleType.LIBRARY
            composeMode = ComposeMode.DISABLED
            kmpTargets = enabledKmpTargets
        }
    }
}
