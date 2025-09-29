@file:Suppress("FunctionName")

package org.alexcawl.redux.common.common

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.launchIn

public typealias UpstreamDecoratorForActionType<State, Action> = (store: Store<State>, upstream: Flow<Action>) -> Flow<Any>

public inline fun <State, reified Action> FlowMiddlewareForActionType(
    crossinline upstreamDecorator: UpstreamDecoratorForActionType<State, Action>,
): Middleware<State> =
    Middleware { store ->
        DispatchChain chain@{ next ->
            val upstream by lazy upstream@{
                val upstream = MutableSharedFlow<Action>()
                val actionStream = upstreamDecorator(store, upstream)
                store.launchIn {
                    actionStream.collect { next(it) }
                }
                return@upstream upstream
            }
            return@chain Dispatcher { action ->
                if (action is Action) {
                    upstream.emit(action)
                } else {
                    next(action)
                }
            }
        }
    }
