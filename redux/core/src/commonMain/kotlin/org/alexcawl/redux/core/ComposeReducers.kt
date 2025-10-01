package org.alexcawl.redux.core

import org.alexcawl.redux.core.definition.Reducer

internal fun <State> composeReducers(
    reducers: List<Reducer<State>>,
): Reducer<State> {
    return Reducer { state: State, action: Any ->
        reducers.fold<Reducer<State>, State>(initial = state) { state: State, reducer: Reducer<State> ->
            reducer(state = state, action = action)
        }
    }
}

/**
 * Combines two reducers with the + operator.
 */
public operator fun <State> Reducer<State>.plus(
    other: Reducer<State>,
): Reducer<State> {
    return Reducer { state: State, action: Any ->
        other(state = this(state = state, action = action), action = action)
    }
}
