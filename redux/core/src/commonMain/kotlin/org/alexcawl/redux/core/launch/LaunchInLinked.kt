package org.alexcawl.redux.core.launch

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import org.alexcawl.redux.core.definition.Store
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

/**
 * Launch [block] of code in [org.alexcawl.redux.core.definition.Store] scope.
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