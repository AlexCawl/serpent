package org.alexcawl.serpent.convention.plugin.module

internal interface BaseModuleExtension {
    var moduleType: ModuleType
    var composeMode: ComposeMode
    var kmpTargets: List<KmpTarget>
}
