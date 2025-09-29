package org.alexcawl.redux.core

import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store

public fun interface MiddlewareForActionType<State, Action> {
    public suspend operator fun invoke(store: Store<State>, next: Dispatcher, action: Action): Any
}

public inline fun <State, reified Action> createMiddlewareForActionType(
    middleware: MiddlewareForActionType<State, Action>,
): Middleware<State> =
    Middleware { store ->
        DispatchChain { next ->
            Dispatcher { action: Any ->
                if (action is Action) {
                    middleware(store, next, action)
                } else {
                    next.invoke(action)
                }
            }
        }
    }
