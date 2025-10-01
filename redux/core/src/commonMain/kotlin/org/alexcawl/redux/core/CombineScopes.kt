package org.alexcawl.redux.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job

/**
 * Function that creates new [CoroutineScope], by binding parent job from [lifecycleScope]
 * and taking coroutineContext from [dispatchScope].
 */
internal fun combineScopes(
    lifecycleScope: CoroutineScope,
    dispatchScope: CoroutineScope,
): CoroutineScope {
    if (lifecycleScope === dispatchScope) {
        return lifecycleScope
    }
    val job = Job(parent = lifecycleScope.coroutineContext[Job.Key])
    return CoroutineScope(context = dispatchScope.coroutineContext + job)
}
