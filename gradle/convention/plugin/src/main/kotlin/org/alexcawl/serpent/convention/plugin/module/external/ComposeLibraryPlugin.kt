package org.alexcawl.serpent.convention.plugin.module.external

import org.alexcawl.serpent.convention.plugin.BasePlugin
import org.alexcawl.serpent.convention.plugin.applyPlugin
import org.alexcawl.serpent.convention.plugin.module.CommonModuleExtension
import org.alexcawl.serpent.convention.plugin.module.CommonModulePlugin
import org.alexcawl.serpent.convention.plugin.module.ComposeMode
import org.alexcawl.serpent.convention.plugin.module.ModuleType
import org.alexcawl.serpent.convention.plugin.module.enabledKmpTargets
import org.gradle.api.Project

public class ComposeLibraryPlugin : BasePlugin() {
    override fun Project.execute() {
        applyPlugin<CommonModuleExtension, CommonModulePlugin> {
            CommonModuleExtension(
                moduleType = ModuleType.LIBRARY,
                composeMode = ComposeMode.ENABLED,
                kmpTargets = enabledKmpTargets,
            )
        }
    }
}
