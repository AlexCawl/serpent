package org.alexcawl.redux.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job

/**
 * Function that creates new [kotlinx.coroutines.CoroutineScope], by binding parent job from [lifecycleScope]
 * and taking coroutineContext from [dispatchScope].
 */
public fun combineScopes(
    lifecycleScope: CoroutineScope,
    dispatchScope: CoroutineScope,
): CoroutineScope {
    if (lifecycleScope === dispatchScope) {
        return lifecycleScope
    }
    val job = Job(parent = lifecycleScope.coroutineContext[Job.Key])
    return CoroutineScope(dispatchScope.coroutineContext + job)
}
