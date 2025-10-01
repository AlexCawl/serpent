package org.alexcawl.redux.appState

import org.alexcawl.redux.core.InitializeReduxStoreAction
import org.alexcawl.redux.core.ReducerForActionType
import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.reducerForActionType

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
    return reducerForActionType<AppState, InitializeReduxStoreAction> { state: AppState, _: InitializeReduxStoreAction ->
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
    val sliceReducer: AppStateReducer = sliceReducer<Slice> { slice: Slice, action: Any ->
        reducer(state = slice, action = action as Action)
    }
    return reducerForActionType<AppState, Action>(reducer = sliceReducer::invoke)
}
