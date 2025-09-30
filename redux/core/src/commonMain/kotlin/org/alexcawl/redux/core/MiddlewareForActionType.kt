@file:Suppress("FunctionName")

package org.alexcawl.redux.core

import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store

public fun interface  MiddlewareDispatchForActionType<State, Action> {
    public suspend operator fun invoke(store: Store<State>, next: Dispatcher, action: Action): Any
}

public inline fun <State, reified Action> middlewareForActionType(
    middlewareDispatchForActionType: MiddlewareDispatchForActionType<State, Action>,
): Middleware<State> {
    return Middleware { store: Store<State> ->
        DispatchChain { next: Dispatcher ->
            Dispatcher { action: Any ->
                if (action is Action) {
                    middlewareDispatchForActionType(store = store, next = next, action = action)
                } else {
                    next(action = action)
                }
            }
        }
    }
}
