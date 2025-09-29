@file:Suppress("FunctionName")

package org.alexcawl.redux.common.common

import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.ReducerForActionType

/**
 * Reducer which applies changes from [UpdateStateAction].
 * You can use [updateState] helper function to describe state change right in Middleware dispatch block.
 */
public fun <State: Any> UpdateStateActionReducer(): Reducer<State> {
    return ReducerForActionType<State, UpdateStateAction<State>> reducer@{ state, action ->
        val newState = action.update(state)
        val sliceStateChanged = state != newState
        return@reducer if (sliceStateChanged) newState else state
    }
}

public typealias UpdateState<State> = State.() -> State

public class UpdateStateAction<State>(
    public val update: UpdateState<State>,
    public val clarification: String? = null,
) {
    override fun toString(): String {
        val updateClarification = clarification ?: "Unknown"
        return "UpdateStateAction($updateClarification)"
    }
}

public suspend fun <State: Any> Dispatcher.updateState(
    clarification: String? = null,
    update: UpdateState<State>,
) {
    val action = UpdateStateAction(update = update, clarification = clarification)
    this.invoke(action)
}
