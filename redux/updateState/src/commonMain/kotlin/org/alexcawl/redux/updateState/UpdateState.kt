package org.alexcawl.redux.updateState

import org.alexcawl.redux.core.definition.Dispatcher

public typealias UpdateState<State> = State.() -> State

public suspend fun <State: Any> Dispatcher.updateState(
    clarification: String,
    update: UpdateState<State>,
) {
    val action: UpdateStateAction<State> = UpdateStateAction<State>(
        clarification = clarification,
        update = update,
    )
    this(action = action)
}
