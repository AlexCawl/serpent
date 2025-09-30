package org.alexcawl.redux.executionPause

import org.alexcawl.redux.core.definition.Store

public suspend fun Store<*>.resumeWithSkippingAll(
    label: String? = null,
) {
    resumeExec(
        resumeLabel = label,
        newMode = PauseMode.SkipAll,
    )
}

public suspend fun Store<*>.resumeWithPausing(
    label: String? = null,
) {
    resumeExec(
        resumeLabel = label,
        newMode = PauseMode.PauseOnEveryMark,
    )
}

public suspend fun Store<*>.resumeTo(
    resumeLabel: String? = null,
    pauseLabel: (String?) -> Boolean,
) {
    resumeExec(
        resumeLabel = resumeLabel,
        newMode = PauseMode.PauseOnMark(matcher = pauseLabel)
    )
}

private suspend inline fun Store<*>.resumeExec(
    resumeLabel: String? = null,
    newMode: PauseMode? = null
) {
    executionPauseControllerContext?.resume(
        label = resumeLabel,
        newMode = newMode
    )
}

private inline val Store<*>.executionPauseControllerContext: StoreExecutionPauseControllerContext?
    get() = requireNotNull(coroutineContext[ExecutionPauseControllerContext])
            as? StoreExecutionPauseControllerContext
