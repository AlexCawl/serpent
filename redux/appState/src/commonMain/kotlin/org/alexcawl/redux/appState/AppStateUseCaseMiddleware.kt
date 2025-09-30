package org.alexcawl.redux.appState

import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.useCase.UseCaseMiddlewareBuilder
import org.alexcawl.redux.useCase.useCaseMiddleware

public inline fun <reified Action: Any> appStateUseCaseMiddleware(
    noinline builder: UseCaseMiddlewareBuilder<AppState>.() -> Unit,
): Middleware<AppState> {
    return useCaseMiddleware<AppState, Action>(builder = builder)
}
