package org.alexcawl.redux.common

import kotlinx.coroutines.currentCoroutineContext
import kotlin.coroutines.CoroutineContext.Element
import kotlin.coroutines.CoroutineContext.Key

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
    currentCoroutineContext()[ExecPauseControllerContext]
        ?.pause(label = label)
}

public interface ExecPauseControllerContext: Element {
    public companion object ExecPauseControllerContextKey: Key<ExecPauseControllerContext>

    override val key: Key<*> get() = ExecPauseControllerContext

    public suspend fun pause(label: String?)
}
