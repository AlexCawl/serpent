package org.alexcawl.serpent.redux.core.definition

public fun interface Dispatcher {
    public suspend operator fun invoke(action: Any): Any
}
