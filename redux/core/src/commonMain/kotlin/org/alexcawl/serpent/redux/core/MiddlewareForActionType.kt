package org.alexcawl.serpent.redux.core

import org.alexcawl.serpent.redux.core.definition.DispatchChain
import org.alexcawl.serpent.redux.core.definition.Dispatcher
import org.alexcawl.serpent.redux.core.definition.Middleware
import org.alexcawl.serpent.redux.core.definition.Store

public fun interface MiddlewareForActionType<State, Action> {
    public suspend operator fun invoke(store: Store<State>, next: Dispatcher, action: Action): Any
}

public inline fun <State, reified Action> MiddlewareForActionType(
    dispatch: MiddlewareForActionType<State, Action>,
): Middleware<State> =
    Middleware { store ->
        DispatchChain { next ->
            Dispatcher { action: Any ->
                if (action is Action) {
                    dispatch(store, next, action)
                } else {
                    next.invoke(action)
                }
            }
        }
    }
