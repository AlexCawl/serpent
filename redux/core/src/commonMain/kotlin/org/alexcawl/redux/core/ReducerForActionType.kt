@file:Suppress("FunctionName")

package org.alexcawl.redux.core

import org.alexcawl.redux.core.definition.Reducer

public fun interface ReducerForActionType<State, Action> {
    public operator fun invoke(state: State, action: Action): State
}

public inline fun <State, reified Action> reducerForActionType(
    reducerForActionType: ReducerForActionType<State, Action>,
): Reducer<State> {
    return Reducer { state: State, action: Any ->
        if (action is Action) {
            reducerForActionType(state = state, action = action)
        } else {
            state
        }
    }
}
