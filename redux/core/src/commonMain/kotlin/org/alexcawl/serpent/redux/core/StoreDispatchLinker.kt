package org.alexcawl.serpent.redux.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import org.alexcawl.serpent.redux.core.definition.Store
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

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
        block = { dispatch.invoke(action) },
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

@PublishedApi
internal class AsyncActionExecutionContext(val index: Int) : CoroutineContext.Element {
    override val key: CoroutineContext.Key<*> get() = Key

    companion object Key : CoroutineContext.Key<AsyncActionExecutionContext>

    override fun toString(): String = "AsyncActionExecutionContext(index=$index)"
}
