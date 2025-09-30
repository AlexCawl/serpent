@file:Suppress("FunctionName")

package org.alexcawl.redux.updateState

import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.reducerForActionType

/**
 * Reducer which applies changes from [UpdateStateAction].
 * You can use [updateState] helper function to describe state change right in Middleware dispatch block.
 */
public fun <State : Any> updateStateActionReducer(): Reducer<State> {
    return reducerForActionType<State, UpdateStateAction<State>> { state: State, action: UpdateStateAction<State> ->
        val newState: State = action.update(state)
        val sliceStateChanged: Boolean = state != newState
        if (sliceStateChanged) newState else state
    }
}
