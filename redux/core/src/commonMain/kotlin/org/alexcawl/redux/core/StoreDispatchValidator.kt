@file:Suppress("FunctionName")

package org.alexcawl.redux.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.launch
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

public fun <State> StoreDispatchValidator(): Middleware<State> = Middleware { _, next, action ->
    val isValidDispatchContext = currentCoroutineContext()[ValidDispatchContext] != null
    if (isValidDispatchContext) {
        next.invoke(action)
    } else {
        error("Actions must be dispatched only on store context.")
    }
}

internal data object ValidDispatchContext: CoroutineContext.Element, CoroutineContext.Key<ValidDispatchContext> {
    override val key: CoroutineContext.Key<*> get() = ValidDispatchContext
}

public class AsyncActionExecutionContext(
    public val index: Int
) : CoroutineContext.Element {

    override val key: CoroutineContext.Key<*> get() = Key

    public companion object Key : CoroutineContext.Key<AsyncActionExecutionContext>

    override fun toString(): String =
        "AsyncActionExecutionContext(index=$index)"
}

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
 * Launch new coroutine in [Store] scope with action dispatch call ([Store.dispatch]).
 *
 * Takes current coroutine context and use it as argument to new one.
 * This approach allows you to hierarchically “link” action dispatch contexts,
 * and execute actions without suspending parent coroutine until child action is done.
 *
 * This can be useful for logging the hierarchy of action calls.
 */
public suspend inline fun Store<*>.launchActionLinked(
    action: Any,
    context: CoroutineContext = EmptyCoroutineContext,
    start: CoroutineStart = CoroutineStart.DEFAULT,
): Job {
    val newContext = currentCoroutineContext() + context
    val asyncActionExecutionIndex = currentCoroutineContext()[AsyncActionExecutionContext]?.index ?: 0

    return launchIn(
        context = newContext + AsyncActionExecutionContext(asyncActionExecutionIndex + 1),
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
 * Launch [block] of code in [Store] scope.
 *
 * Takes current coroutine context and use it as argument to new one.
 * This approach allows you to hierarchically “link” action dispatch contexts,
 * and execute actions without suspending parent coroutine until child action is done.
 *
 * This can be useful for logging the hierarchy of action calls.
 */
public suspend inline fun Store<*>.launchInLinked(
    context: CoroutineContext = EmptyCoroutineContext,
    start: CoroutineStart = CoroutineStart.DEFAULT,
    noinline block: suspend CoroutineScope.() -> Unit,
): Job {
    val newContext = currentCoroutineContext() + context
    val asyncActionExecutionIndex = currentCoroutineContext()[AsyncActionExecutionContext]?.index ?: 0

    return launchIn(
        context = newContext + AsyncActionExecutionContext(asyncActionExecutionIndex + 1),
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
