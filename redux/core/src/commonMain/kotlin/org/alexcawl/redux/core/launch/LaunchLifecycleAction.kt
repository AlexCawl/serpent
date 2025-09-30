package org.alexcawl.redux.core.launch

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import org.alexcawl.redux.core.combineScopes
import org.alexcawl.redux.core.definition.Store
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

/**
 * Recommended to use this api from ui layer.
 * Common use case is to bind init action to some screen lifecycle scope.
 * Most often [lifecycleScope] is android's viewmodel scope.
 */
public fun Store<*>.launchLifecycleAction(
    lifecycleScope: CoroutineScope,
    action: Any,
    context: CoroutineContext = EmptyCoroutineContext,
    start: CoroutineStart = CoroutineStart.DEFAULT,
): Job {
    val actionScope = combineScopes(
        lifecycleScope = lifecycleScope,
        dispatchScope = this
    )
    val resultContext = context.minusKey(Job.Key)
    return actionScope.launch(
        context = resultContext + ValidDispatchContext,
        start = start,
        block = { dispatch(action) },
    )
}
