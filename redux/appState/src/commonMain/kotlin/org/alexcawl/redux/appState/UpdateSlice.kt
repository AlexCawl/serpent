package org.alexcawl.redux.appState

import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.updateState.UpdateState
import org.alexcawl.redux.updateState.updateState

public suspend inline fun <reified Slice: Any> Dispatcher.updateSlice(
    crossinline update: UpdateState<Slice>,
): Unit = updateState<AppState>(
    clarification = Slice::class.asSliceId()
) {
    updateSlice<Slice>(update)
}

public inline fun <reified Slice: Any> AppState.updateSlice(
    updateSlice: UpdateState<Slice>,
): AppState {
    val stateSlice: Slice = slice<Slice>()
    val newSlice: Slice = stateSlice.updateSlice()
    val sliceStateChanged: Boolean = stateSlice != newSlice

    return if (sliceStateChanged) {
        val sliceId = getSliceIdFor(sliceType = Slice::class)
        val updateSliceState: Pair<String, Slice> = sliceId to newSlice
        copy(slices = slices + updateSliceState)
    } else {
        this
    }
}
