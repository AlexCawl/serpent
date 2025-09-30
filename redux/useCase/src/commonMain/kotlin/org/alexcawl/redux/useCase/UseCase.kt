@file:Suppress("FunctionName")

package org.alexcawl.redux.useCase

import org.alexcawl.redux.core.definition.Store

public interface UseCase<State: Any, Action: Any> {
    public val store: Store<State>

    public suspend fun execute(action: Action)
}
