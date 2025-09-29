package org.alexcawl.redux.common.logger

import org.alexcawl.redux.common.logger.RLogger.Level
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.CoroutineContext.Element

public class ReduxLoggerContextElement(private val lazyLogger: () -> RLogger) : RLogger, Element {

    override val key: CoroutineContext.Key<*> get() = Key

    public companion object Key : CoroutineContext.Key<ReduxLoggerContextElement>

    override fun log(
        level: Level,
        tag: String,
        msg: String,
        params: Map<String, Any>?
    ) {
        lazyLogger().log(level, tag, msg, params)
    }
}
