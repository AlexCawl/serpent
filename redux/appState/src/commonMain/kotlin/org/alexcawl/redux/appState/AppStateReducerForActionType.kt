package org.alexcawl.redux.appState

import org.alexcawl.redux.core.ReducerForActionType

public fun interface AppStateReducerForActionType<Action> : ReducerForActionType<AppState, Action>

public inline fun <reified Action> appStateReducerForActionType(
    appStateReducerForActionType: AppStateReducerForActionType<Action>,
): AppStateReducer {
    return AppStateReducer { state: AppState, action: Any ->
        if (action is Action) {
            appStateReducerForActionType(state = state, action = action)
        } else {
            state
        }
    }
}
