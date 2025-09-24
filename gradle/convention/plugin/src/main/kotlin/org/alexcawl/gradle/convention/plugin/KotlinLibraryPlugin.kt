package org.alexcawl.gradle.convention.plugin

import org.alexcawl.gradle.convention.common.plugin.DslPlugin
import org.alexcawl.gradle.convention.common.plugin.applyPlugin
import org.alexcawl.gradle.convention.plugin.configuration.DefaultConfigurationExtension
import org.alexcawl.gradle.convention.plugin.configuration.DefaultConfigurationPlugin
import org.alexcawl.gradle.convention.plugin.entity.ComposeMode
import org.alexcawl.gradle.convention.plugin.entity.ModuleType
import org.alexcawl.gradle.convention.plugin.util.resolveEnabledKmpTargets
import org.gradle.api.Project

public class KotlinLibraryPlugin : DslPlugin() {
    override fun Project.execute() {
        applyPlugin<DefaultConfigurationExtension, DefaultConfigurationPlugin> {
            DefaultConfigurationExtension(
                moduleType = ModuleType.LIBRARY,
                composeMode = ComposeMode.DISABLED,
                kmpTargets = resolveEnabledKmpTargets(),
            )
        }
    }
}
