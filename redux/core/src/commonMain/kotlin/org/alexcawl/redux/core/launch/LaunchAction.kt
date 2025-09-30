package org.alexcawl.redux.core.launch

import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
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
