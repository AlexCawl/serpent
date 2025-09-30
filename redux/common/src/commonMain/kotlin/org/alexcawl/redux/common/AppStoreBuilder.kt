package org.alexcawl.redux.common

import org.alexcawl.redux.appState.AppState
import org.alexcawl.redux.appState.AppStateReduxFeature
import org.alexcawl.redux.core.ReduxFeature
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.exceptionHandler.UncaughtExceptionHandler
import org.alexcawl.redux.logger.ActionLogSerializer
import org.alexcawl.redux.logger.ReduxLogger
import kotlin.apply
import kotlin.coroutines.ContinuationInterceptor

public sealed interface AppStoreBuilder {

    public fun appStateFeature(appFeature: AppStateReduxFeature)

    public fun reduxFeature(reduxFeature: ReduxFeature<AppState>)

    public fun initialState(appState: AppState)

    public fun reduxLogger(reduxLogger: ReduxLogger)

    public fun actionLogTag(actionLogTag: String)

    public fun actionLogSerializer(actionLogSerializer: ActionLogSerializer)

    public fun uncaughtExceptionHandler(uncaughtExceptionHandler: UncaughtExceptionHandler)

    public fun continuationInterceptor(continuationInterceptor: ContinuationInterceptor)

    public companion object {
        public fun build(block: AppStoreBuilder.() -> Unit): Store<AppState> {
            return AppStoreBuilderImpl().apply(block = block).build()
        }
    }
}
