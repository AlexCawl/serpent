package org.alexcawl.redux.useCase

import org.alexcawl.redux.core.definition.Store

public fun interface UseCaseFactory<State : Any, Action : Any> {
    public fun create(store: Store<State>): UseCase<State, Action>
}
