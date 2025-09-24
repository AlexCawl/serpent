package org.alexcawl.gradle.convention.plugin

import org.alexcawl.gradle.convention.common.convention.applyConvention
import org.alexcawl.gradle.convention.plugin.util.resolveEnabledKmpTargets
import org.gradle.api.Plugin
import org.gradle.api.Project

public class KotlinLibraryPlugin : Plugin<Project> {
    override fun apply(target: Project): Unit = with(target) {
        applyConvention(
            convention = KotlinModuleConvention(
                moduleType = ModuleType.LIBRARY,
                kmpTargets = resolveEnabledKmpTargets(),
            )
        )
    }
}
