@file:Suppress("FunctionName")

package org.alexcawl.redux.common.common

import org.alexcawl.redux.common.common.slice.AppState
import org.alexcawl.redux.core.definition.Middleware

public inline fun <reified Action> ReduxFlowUseCase(
    crossinline upstreamDecorator: UpstreamDecoratorForActionType<AppState, Action>,
): Middleware<AppState> = FlowMiddlewareForActionType(upstreamDecorator)
