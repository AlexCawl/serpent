package org.alexcawl.redux.updateState

import org.alexcawl.redux.core.ReduxFeature
import org.alexcawl.redux.core.definition.Reducer

public class UpdateStateFeature<State : Any> : ReduxFeature<State> {
    override val reducer: Reducer<State> = updateStateActionReducer<State>()
}
