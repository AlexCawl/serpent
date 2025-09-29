@file:Suppress("FunctionName")

package org.alexcawl.redux.core

import org.alexcawl.redux.core.definition.Reducer

public typealias ReducerForActionType<State, Action> = (state: State, action: Action) -> State

public inline fun <State, reified Action> ReducerForActionType(
    crossinline reducer: ReducerForActionType<State, Action>,
): Reducer<State> =
    Reducer { state: State, action: Any ->
        if (action is Action) {
            reducer(state, action)
        } else {
            state
        }
    }
