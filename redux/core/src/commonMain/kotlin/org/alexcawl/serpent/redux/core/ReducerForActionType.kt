package org.alexcawl.serpent.redux.core

import org.alexcawl.serpent.redux.core.definition.Reducer

public interface ReducerForActionType<State, Action> {
    public operator fun invoke(state: State, action: Action): State
}

public inline fun <State, reified Action> ReducerForActionType(
    reducer: ReducerForActionType<State, Action>,
): Reducer<State> =
    Reducer { state: State, action: Any ->
        if (action is Action) {
            reducer(state = state, action = action)
        } else {
            state
        }
    }
