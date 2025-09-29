@file:Suppress("FunctionName")

package org.alexcawl.redux.common.common.slice

import org.alexcawl.redux.common.common.usecase.StoreUseCase
import org.alexcawl.redux.common.common.usecase.UseCaseMiddleware
import org.alexcawl.redux.common.common.usecase.UseCaseMiddlewareBuilder
import org.alexcawl.redux.core.definition.Middleware

public typealias AppStateUseCase<Action> = StoreUseCase<AppState, Action, Unit>

public inline fun <reified Action: Any> AppStateUseCaseMiddleware(
    noinline builder: UseCaseMiddlewareBuilder<AppState>.() -> Unit
): Middleware<AppState> = UseCaseMiddleware<AppState, Action>(builder)
