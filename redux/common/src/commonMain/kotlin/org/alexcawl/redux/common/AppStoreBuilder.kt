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

    public fun appStateFeature(feature: AppStateReduxFeature)

    public fun reduxFeature(feature: ReduxFeature<AppState>)

    public fun initialState(state: AppState)

    public fun reduxLogger(logger: ReduxLogger)

    public fun actionLogTag(tag: String)

    public fun actionLogSerializer(serializer: ActionLogSerializer)

    public fun uncaughtExceptionHandler(handler: UncaughtExceptionHandler)

    public fun continuationInterceptor(interceptor: ContinuationInterceptor)

    public companion object {
        public fun build(block: AppStoreBuilder.() -> Unit): Store<AppState> {
            return AppStoreBuilderImpl()
                .apply(block = block)
                .build()
        }
    }
}
