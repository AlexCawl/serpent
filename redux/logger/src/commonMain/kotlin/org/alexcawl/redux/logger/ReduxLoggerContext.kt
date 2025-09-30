package org.alexcawl.redux.logger

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.currentCoroutineContext
import org.alexcawl.redux.logger.ReduxLogger.Level
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.CoroutineContext.Element
import kotlin.coroutines.CoroutineContext.Key

internal data class ReduxLoggerContext(
    private val reduxLogger: () -> ReduxLogger,
) : ReduxLogger, Element {

    override val key: Key<*> = ReduxLoggerContextKey

    companion object ReduxLoggerContextKey : Key<ReduxLoggerContext>

    override fun log(level: Level, tag: String, msg: String, params: Map<String, Any>?) {
        reduxLogger().log(level = level, tag = tag, msg = msg, params = params)
    }
}

internal inline val CoroutineScope.reduxLogger: ReduxLogger?
    get() = coroutineContext.reduxLogger

internal inline val CoroutineContext.reduxLogger: ReduxLogger?
    get() = this[ReduxLoggerContext]

internal suspend inline fun reduxLogger(): ReduxLogger? {
    return currentCoroutineContext().reduxLogger
}
