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
import org.alexcawl.redux.exceptionHandler.UncaughtExceptionHandlerFeature
import org.alexcawl.redux.exceptionHandler.UncaughtExceptionHandler
import org.alexcawl.redux.logger.ActionLogSerializer
import org.alexcawl.redux.logger.ReduxLogger
import org.alexcawl.redux.logger.ReduxLoggerFeature
import org.alexcawl.redux.updateState.UpdateStateFeature
import kotlin.coroutines.ContinuationInterceptor

internal class AppStoreBuilderImpl : AppStoreBuilder {
    private val appStateFeatures: MutableList<AppStateReduxFeature> = mutableListOf()
    private val reduxFeatures: MutableList<ReduxFeature<AppState>> = mutableListOf()
    private var initialState: AppState = AppState.create()
    private var reduxLogger: ReduxLogger = ReduxLogger.Stub
    private var actionLogTag: String = ""
    private var actionLogSerializer: ActionLogSerializer = ActionLogSerializer.Default
    private var uncaughtExceptionHandler: UncaughtExceptionHandler = UncaughtExceptionHandler.Default
    private var continuationInterceptor: ContinuationInterceptor = Dispatchers.Default.limitedParallelism(parallelism = 1)

    override fun appStateFeature(feature: AppStateReduxFeature) {
        appStateFeatures.add(element = feature)
    }

    override fun reduxFeature(feature: ReduxFeature<AppState>) {
        reduxFeatures.add(element = feature)
    }

    override fun initialState(appState: AppState) {
        initialState = appState
    }

    override fun reduxLogger(logger: ReduxLogger) {
        TODO("Not yet implemented")
    }

    override fun actionLogTag(tag: String) {
        actionLogTag = tag
    }

    override fun actionLogSerializer(serializer: ActionLogSerializer) {
        actionLogSerializer = serializer
    }

    override fun uncaughtExceptionHandler(handler: UncaughtExceptionHandler) {
        uncaughtExceptionHandler = handler
    }

    override fun continuationInterceptor(interceptor: ContinuationInterceptor) {
        continuationInterceptor = interceptor
    }

    internal fun build(): Store<AppState> {
        val commonFeatures: List<ReduxFeature<AppState>> = listOf(
            UpdateStateFeature<AppState>(),
            ActionsBusFeature<AppState>(),
            ReduxLoggerFeature<AppState>(
                tag = actionLogTag,
                reduxLogger = reduxLogger,
                actionLogSerializer = actionLogSerializer,
            ),
            UncaughtExceptionHandlerFeature<AppState>(uncaughtExceptionHandler = uncaughtExceptionHandler),
        )
        val storeScope = CoroutineScope(Job() + continuationInterceptor)
        return createStoreWithFeatures(
            coroutineScope = storeScope,
            allFeatures = commonFeatures + reduxFeatures + appStateFeatures,
            initialState = initialState,
        )
    }
}
