package org.alexcawl.redux.executionPause

import kotlinx.coroutines.currentCoroutineContext

/**
 * Suspend execution until manual resume.
 * Use [label] to resume/pause specific points.
 * This api used for tests if you need pause execution of some suspended function,
 * change some tests context environment, and then resume.
 *
 * Resume controls plugs in as separate dependency, in test source sets.
 *
 * Example: run "FooUseCase", pause it in a middle before api request,
 * then change stub result, resume execution.
 *
 * Use it wisely! Only if code can't be refactored easily to test it.
 */
public suspend fun pauseMark(label: String? = null) {
    currentCoroutineContext()[ExecutionPauseControllerContext]
        ?.pause(label = label)
}
