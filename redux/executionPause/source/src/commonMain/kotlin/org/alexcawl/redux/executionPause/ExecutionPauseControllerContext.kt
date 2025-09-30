package org.alexcawl.redux.executionPause

import kotlin.coroutines.CoroutineContext.Element
import kotlin.coroutines.CoroutineContext.Key

public interface ExecutionPauseControllerContext : Element {

    override val key: Key<*>
        get() = ExecutionPauseControllerContextKey

    public suspend fun pause(label: String?)

    public companion object ExecutionPauseControllerContextKey : Key<ExecutionPauseControllerContext>
}
