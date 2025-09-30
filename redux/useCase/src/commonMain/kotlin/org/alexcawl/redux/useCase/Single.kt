package org.alexcawl.redux.useCase

public inline fun <State : Any, reified Action : Any> UseCaseMiddlewareBuilder<State>.single(
    factory: UseCaseFactory<State, Action>,
) {
    val singleFactory: UseCaseSingleFactory<State, Action> = UseCaseSingleFactory(delegate = factory)
    return factory(factory = singleFactory)
}
