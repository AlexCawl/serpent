@file:Suppress("FunctionName")

package org.alexcawl.redux.common.common

import org.alexcawl.redux.common.common.slice.AppState
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.MiddlewareDispatchForActionType
import org.alexcawl.redux.core.MiddlewareForActionType

public typealias ReduxUseCase<Action> = MiddlewareDispatchForActionType<AppState, Action>

public inline fun <reified Action> ReduxUseCase(
    crossinline execute: ReduxUseCase<Action>,
): Middleware<AppState> = MiddlewareForActionType(execute)

public inline fun <reified Action: Any> composeUseCasesByAction(
    vararg useCases: Middleware<AppState>,
): Middleware<AppState> = MiddlewareChainForAction<AppState, Action>(*useCases)
