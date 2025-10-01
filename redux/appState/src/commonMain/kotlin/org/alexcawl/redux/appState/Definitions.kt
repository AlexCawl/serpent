package org.alexcawl.redux.appState

import org.alexcawl.redux.core.ReduxFeature
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.MiddlewareDispatch
import org.alexcawl.redux.core.definition.Reducer
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer
import org.alexcawl.redux.useCase.UseCase
import org.alexcawl.redux.useCase.UseCaseFactory
import org.alexcawl.redux.useCase.UseCaseMiddlewareBuilder
import org.alexcawl.redux.useCase.useCaseMiddleware

public typealias AppStateMiddleware = Middleware<AppState>

public typealias AppStateMiddlewareDispatch = MiddlewareDispatch<AppState>

public typealias AppStateReducer = Reducer<AppState>

public typealias AppStateStore = Store<AppState>

public typealias AppStateStoreCreator = StoreCreator<AppState>

public typealias AppStateStoreEnhancer = StoreEnhancer<AppState>

public typealias AppStateReduxFeature = ReduxFeature<AppState>

public typealias AppStateUseCase<Action> = UseCase<AppState, Action>

public typealias AppStateUseCaseFactory<Action> = UseCaseFactory<AppState, Action>

public typealias AppStateUseCaseMiddlewareBuilder = UseCaseMiddlewareBuilder<AppState>

public inline fun <reified Action: Any> appStateUseCaseMiddleware(
    noinline builder: AppStateUseCaseMiddlewareBuilder.() -> Unit,
): Middleware<AppState> {
    return useCaseMiddleware<AppState, Action>(builder = builder)
}
