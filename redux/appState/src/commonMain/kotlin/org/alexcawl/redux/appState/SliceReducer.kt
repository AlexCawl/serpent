package org.alexcawl.redux.appState

import org.alexcawl.redux.core.InitializeReduxStoreAction
import org.alexcawl.redux.core.ReducerForActionType
import org.alexcawl.redux.core.definition.Reducer

public inline fun <reified Slice : Any> sliceReducer(
    reducer: Reducer<Slice>,
): AppStateReducer {
    return AppStateReducer { state: AppState, action: Any ->
        state.updateSlice<Slice> {
            reducer(state = this, action = action)
        }
    }
}

public inline fun <reified Slice : Any> initialSliceReducer(
    crossinline initialState: () -> Slice,
): AppStateReducer {
    return appStateReducerForActionType<InitializeReduxStoreAction> { state: AppState, _: InitializeReduxStoreAction ->
        val sliceId: String = state.getSliceIdFor(sliceType = Slice::class)
        val stateSlice: Slice? = state.slices[sliceId] as? Slice
        if (stateSlice == null) {
            val initialSlice: Pair<String, Slice> = sliceId to initialState()
            state.copy(slices = state.slices + initialSlice)
        } else {
            state
        }
    }
}

public inline fun <reified Slice : Any, reified Action : Any> sliceReducerForActionType(
    reducer: ReducerForActionType<Slice, Action>,
): AppStateReducer {
    return appStateReducerForActionType<Action> { state: AppState, action: Action ->
        val sliceId: String = state.getSliceIdFor(sliceType = Slice::class)
        val stateSlice: Slice? = state.slices[sliceId] as? Slice
        if (stateSlice != null) {
            val newSlice: Slice = reducer(state = stateSlice, action = action)
            val sliceStateChanged: Boolean = stateSlice != newSlice
            if (sliceStateChanged) {
                val updateSliceState: Pair<String, Slice> = sliceId to newSlice
                state.copy(slices = state.slices + updateSliceState)
            } else {
                state
            }
        } else {
            state
        }
    }
}
