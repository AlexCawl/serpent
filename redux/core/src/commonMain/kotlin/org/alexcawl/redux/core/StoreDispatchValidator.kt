@file:Suppress("FunctionName")

package org.alexcawl.redux.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.launch
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

public fun Store<*>.launchAction(
    action: Any,
    context: CoroutineContext = EmptyCoroutineContext,
    start: CoroutineStart = CoroutineStart.DEFAULT,
): Job {
    return launchIn(
        context = context,
        start = start,
        block = { dispatch(action) },
    )
}

/**
 * Launch [block] of code in [Store] scope.
 * Removes any [Job] key from input [context], this way we guarantee
 * that all launches will be tied to the [Store] scope.
 */
public fun Store<*>.launchIn(
    context: CoroutineContext = EmptyCoroutineContext,
    start: CoroutineStart = CoroutineStart.DEFAULT,
    block: suspend CoroutineScope.() -> Unit,
): Job {
    val resultContext = context.minusKey(Job) // allow only store[Job] as parent
    return launch(
        context = resultContext + ValidDispatchContext,
        start = start,
        block = block
    )
}

/**
 * Recommended to use this api from ui layer.
 * Common use case is to bind init action to some screen lifecycle scope.
 * Most often [lifecycleScope] is android's viewmodel scope.
 */
public fun Store<*>.lifecycleAction(
    lifecycleScope: CoroutineScope,
    action: Any,
    context: CoroutineContext = EmptyCoroutineContext,
    start: CoroutineStart = CoroutineStart.DEFAULT,
): Job {
    val actionScope = combineScopes(
        lifecycleScope = lifecycleScope,
        dispatchScope = this
    )
    val resultContext = context.minusKey(Job)
    return actionScope.launch(
        context = resultContext + ValidDispatchContext,
        start = start,
        block = { dispatch(action) },
    )
}

public fun <State> storeDispatchValidator(): Middleware<State> =
    middleware { _: Store<State>, next: Dispatcher, action: Any ->
        val isValidDispatchContext: Boolean = currentCoroutineContext()[ValidDispatchContext] != null
        if (isValidDispatchContext) {
            next.invoke(action = action)
        } else {
            error("Actions must be dispatched only on store context.")
        }
    }

internal data object ValidDispatchContext : CoroutineContext.Element, CoroutineContext.Key<ValidDispatchContext> {
    override val key: CoroutineContext.Key<*>
        get() = ValidDispatchContext
}
