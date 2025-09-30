package org.alexcawl.redux.common

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import org.alexcawl.redux.actionBus.ActionsBusFeature
import org.alexcawl.redux.appState.AppState
import org.alexcawl.redux.appState.AppStateReduxFeature
import org.alexcawl.redux.core.ReduxFeature
import org.alexcawl.redux.core.createStoreWithFeatures
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.exceptionHandler.StoreUncaughtExceptionHandler
import org.alexcawl.redux.exceptionHandler.StoreUncaughtExceptionHandlerFeature
import org.alexcawl.redux.logger.ReduxLogger
import org.alexcawl.redux.logger.ReduxLoggerFeature
import org.alexcawl.redux.updateState.UpdateStateFeature
import kotlin.coroutines.ContinuationInterceptor

public fun createAppStore(
    appFeatures: List<AppStateReduxFeature>,
    initialState: AppState,
    reduxLogger: () -> ReduxLogger,
    tag: String = "",
    actionToString: ((Any) -> String)? = null,
    storeUncaughtExceptionHandler: (() -> StoreUncaughtExceptionHandler)? = null,
    systemFeatures: List<ReduxFeature<AppState>> = emptyList(),
    dispatcher: ContinuationInterceptor = Dispatchers.Default.limitedParallelism(parallelism = 1),
): Store<AppState> {
    val commonFeatures: List<ReduxFeature<AppState>> = listOf(
        UpdateStateFeature<AppState>(),
        ActionsBusFeature<AppState>(),
        ReduxLoggerFeature<AppState>(tag = tag, reduxLogger = reduxLogger, actionToString = actionToString),
        StoreUncaughtExceptionHandlerFeature<AppState>(storeUncaughtExceptionHandler = storeUncaughtExceptionHandler),
    )
    val storeScope = CoroutineScope(Job() + dispatcher)
    return createStoreWithFeatures(
        coroutineScope = storeScope,
        allFeatures = commonFeatures + systemFeatures + appFeatures,
        initialState = initialState,
    )
}
