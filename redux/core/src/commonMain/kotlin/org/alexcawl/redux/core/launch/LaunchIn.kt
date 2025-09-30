package org.alexcawl.redux.core.launch

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import org.alexcawl.redux.core.definition.Store
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

/**
 * Launch [block] of code in [org.alexcawl.redux.core.definition.Store] scope.
 * Removes any [kotlinx.coroutines.Job] key from input [context], this way we guarantee
 * that all launches will be tied to the [org.alexcawl.redux.core.definition.Store] scope.
 */
public fun Store<*>.launchIn(
    context: CoroutineContext = EmptyCoroutineContext,
    start: CoroutineStart = CoroutineStart.DEFAULT,
    block: suspend CoroutineScope.() -> Unit,
): Job {
    val resultContext = context.minusKey(Job.Key) // allow only store[Job] as parent
    return launch(
        context = resultContext + ValidDispatchContext,
        start = start,
        block = block
    )
}
