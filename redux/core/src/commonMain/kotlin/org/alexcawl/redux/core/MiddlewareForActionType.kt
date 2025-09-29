@file:Suppress("FunctionName")

package org.alexcawl.redux.core

public typealias MiddlewareDispatchForActionType<State, Action> =
    suspend (store: Store<State>, next: Dispatcher, action: Action) -> Any

public inline fun <State, reified Action> MiddlewareForActionType(
    crossinline dispatch: MiddlewareDispatchForActionType<State, Action>,
): Middleware<State> =
    Middleware { store ->
        DispatchChain { next ->
            Dispatcher { action: Any ->
                if (action is Action) {
                    dispatch(store, next, action)
                } else {
                    next(action)
                }
            }
        }
    }
