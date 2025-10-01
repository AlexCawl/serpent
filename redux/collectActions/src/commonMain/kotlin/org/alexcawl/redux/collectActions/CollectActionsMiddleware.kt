package org.alexcawl.redux.collectActions

import kotlinx.coroutines.currentCoroutineContext
import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store

internal class CollectActionsMiddleware<State>: Middleware<State> {
    override fun chainIn(store: Store<State>): DispatchChain {
        return DispatchChain { next: Dispatcher ->
            Dispatcher { action: Any ->
                currentCoroutineContext().actionsCollector().collectAction(action = action)
                next(action = action)
            }
        }
    }
}