package org.alexcawl.serpent.convention.plugin.module

import org.alexcawl.serpent.convention.plugin.BasePlugin
import org.alexcawl.serpent.convention.plugin.applyPlugin
import org.gradle.api.Project

public class KotlinLibraryModulePlugin : BasePlugin() {
    override fun Project.execute() {
        applyPlugin<CommonModuleExtension, CommonModulePlugin> {
            CommonModuleExtension(
                moduleType = ModuleType.LIBRARY,
                composeMode = ComposeMode.DISABLED,
                kmpTargets = enabledKmpTargets,
            )
        }
    }
}
