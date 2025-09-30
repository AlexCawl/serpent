package org.alexcawl.redux.useCase

import kotlin.reflect.KClass

public interface UseCaseMiddlewareBuilder<State : Any> {
    public fun <Action : Any> registerUseCase(
        actionClass: KClass<Action>,
        useCaseFactory: UseCaseFactory<State, Action>,
    )
}
