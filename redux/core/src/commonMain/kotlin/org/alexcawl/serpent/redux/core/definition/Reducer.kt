package org.alexcawl.serpent.redux.core.definition

public fun interface Reducer<State> {
    public operator fun invoke(state: State, action: Any): State
}
