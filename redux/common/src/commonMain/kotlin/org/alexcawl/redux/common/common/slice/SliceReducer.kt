@file:Suppress("FunctionName")

package org.alexcawl.redux.common.common.slice

import org.alexcawl.redux.common.common.UpdateState
import org.alexcawl.redux.common.common.updateState
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.InitializeReduxStoreAction
import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.ReducerForActionType

public typealias SliceReducer = Reducer<AppState>

public inline fun <reified Slice: Any> SliceReducer(
    crossinline reducer: Reducer<Slice>
): SliceReducer = { state, action ->
    state.updateSlice<Slice> {
        reducer(this, action)
    }
}

public inline fun <reified Slice: Any> InitialSliceReducer(
    crossinline initialState: () -> Slice
): SliceReducer = ReducerForActionType<AppState, InitializeReduxStoreAction> { state, _ ->
    val sliceId = state.getSliceIdFor(Slice::class)
    val stateSlice = state.slices[sliceId] as? Slice
    if (stateSlice == null) {
        val initialSlice = sliceId to initialState()
        state.copy(slices = state.slices + initialSlice)
    } else {
        state
    }
}

public inline fun <reified Slice: Any, reified Action: Any> SliceReducerForActionType(
    crossinline reducer: ReducerForActionType<Slice, Action>
): SliceReducer {
    return ReducerForActionType<AppState, Action>(
        reducer = SliceReducer<Slice> { state, action ->
            reducer(state, action as Action)
        }
    )
}

public suspend inline fun <reified Slice: Any> Dispatcher.updateSlice(
    crossinline update: UpdateState<Slice>,
): Unit = updateState<AppState>(
    clarification = Slice::class.simpleName
) { updateSlice(update) }

public inline fun <reified Slice: Any> AppState.updateSlice(
    updateSlice: UpdateState<Slice>
): AppState {
    val stateSlice = slice<Slice>()
    val newSlice = stateSlice.updateSlice()
    val sliceStateChanged = stateSlice != newSlice

    return if (sliceStateChanged) {
        val sliceId = getSliceIdFor(Slice::class)
        val updateSliceState = sliceId to newSlice
        copy(slices = slices + updateSliceState)
    } else {
        this
    }
}
