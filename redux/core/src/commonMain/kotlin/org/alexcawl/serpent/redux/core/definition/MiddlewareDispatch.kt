package org.alexcawl.serpent.redux.core.definition

public fun interface MiddlewareDispatch<State> {
    public suspend operator fun invoke(store: Store<State>, next: Dispatcher, action: Any): Any
}
