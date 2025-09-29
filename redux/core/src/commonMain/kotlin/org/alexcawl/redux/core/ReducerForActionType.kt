@file:Suppress("FunctionName")

package org.alexcawl.redux.core

public typealias ReducerForActionType<State, Action> = (state: State, action: Action) -> State

public inline fun <State, reified Action> ReducerForActionType(
    crossinline reducer: ReducerForActionType<State, Action>,
): Reducer<State> =
    { state, action ->
        if (action is Action) {
            reducer(state, action)
        } else {
            state
        }
    }
