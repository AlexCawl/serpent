package org.alexcawl.serpent.convention.plugin

import org.gradle.api.Project

internal abstract class ConditionPlugin : BasePlugin() {
    protected abstract fun Project.condition(): ConditionResult

    protected abstract fun Project.executeAfterCondition()

    final override fun Project.execute() {
        when (val conditionResult: ConditionResult = condition()) {
            is ConditionResult.False -> logger.warn(conditionResult.cause)
            is ConditionResult.True -> executeAfterCondition()
        }
    }

    protected sealed interface ConditionResult {
        object True : ConditionResult

        data class False(val cause: String) : ConditionResult
    }
}
