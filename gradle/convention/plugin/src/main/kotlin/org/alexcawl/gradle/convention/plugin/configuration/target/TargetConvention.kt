package org.alexcawl.gradle.convention.plugin.configuration.target

import org.alexcawl.gradle.convention.common.convention.Convention
import org.alexcawl.gradle.convention.plugin.ModuleType

internal interface TargetConvention : Convention {
    val moduleType: ModuleType
}
