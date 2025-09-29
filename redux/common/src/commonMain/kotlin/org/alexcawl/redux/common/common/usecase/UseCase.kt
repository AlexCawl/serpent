@file:Suppress("FunctionName")

package org.alexcawl.redux.common.common.usecase

import org.alexcawl.redux.core.definition.Store

public interface UseCase<Action: Any, R: Any> {
    public suspend fun execute(action: Action): R
}

public interface StoreUseCase<State: Any, Action: Any, R: Any>: UseCase<Action, R> {
    public val store: Store<State>
}
