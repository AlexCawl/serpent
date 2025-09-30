package org.alexcawl.redux.useCase

public inline fun <State : Any, reified Action : Any> UseCaseMiddlewareBuilder<State>.factory(
    factory: UseCaseFactory<State, Action>,
) {
    return registerUseCase(actionClass = Action::class, useCaseFactory = factory)
}
