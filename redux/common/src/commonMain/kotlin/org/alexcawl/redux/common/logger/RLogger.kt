@file:Suppress("TooManyFunctions")

package org.alexcawl.redux.common.logger

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.currentCoroutineContext
import org.alexcawl.redux.common.logger.RLogger.Level.DEBUG
import org.alexcawl.redux.common.logger.RLogger.Level.ERROR
import org.alexcawl.redux.common.logger.RLogger.Level.FATAL
import org.alexcawl.redux.common.logger.RLogger.Level.INFO
import org.alexcawl.redux.common.logger.RLogger.Level.VERBOSE
import org.alexcawl.redux.common.logger.RLogger.Level.WARN
import kotlin.coroutines.CoroutineContext

public interface RLogger {

    public fun log(
        level: Level,
        tag: String,
        msg: String,
        params: Map<String, Any>? = null
    )

    public enum class Level {
        VERBOSE, DEBUG, INFO, WARN, ERROR, FATAL
    }

    public companion object {

        public suspend fun logRaw(level: Level, tag: String, msg: String, params: Map<String, Any>? = null) {
            rLogger()?.log(level = level, tag = tag, msg = msg, params = params)
        }

        public suspend fun v(tag: String, msg: String, params: Map<String, Any>? = null) {
            rLogger()?.v(tag = tag, msg = msg, params = params)
        }

        public suspend fun d(tag: String, msg: String, params: Map<String, Any>? = null) {
            rLogger()?.d(tag = tag, msg = msg, params = params)
        }

        public suspend fun i(tag: String, msg: String, params: Map<String, Any>? = null) {
            rLogger()?.i(tag = tag, msg = msg, params = params)
        }

        public suspend fun w(tag: String, msg: String, params: Map<String, Any>? = null) {
            rLogger()?.w(tag = tag, msg = msg, params = params)
        }

        public suspend fun e(tag: String, msg: String, params: Map<String, Any>? = null) {
            rLogger()?.e(tag = tag, msg = msg, params = params)
        }

        public suspend fun f(tag: String, msg: String, params: Map<String, Any>? = null) {
            rLogger()?.f(tag = tag, msg = msg, params = params)
        }

        private suspend inline fun rLogger(): RLogger? = currentCoroutineContext().rLogger
    }
}

public fun RLogger.v(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = VERBOSE, tag = tag, msg = msg, params = params)
}

public fun RLogger.d(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = DEBUG, tag = tag, msg = msg, params = params)
}

public fun RLogger.i(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = INFO, tag = tag, msg = msg, params = params)
}

public fun RLogger.w(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = WARN, tag = tag, msg = msg, params = params)
}

public fun RLogger.e(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = ERROR, tag = tag, msg = msg, params = params)
}

public fun RLogger.f(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = FATAL, tag = tag, msg = msg, params = params)
}

// ============================= CoroutineScope extensions ============================= //

public fun CoroutineScope.log(level: RLogger.Level, tag: String, msg: String, params: Map<String, Any>? = null) {
    rLogger?.log(level = level, tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logV(tag: String, msg: String, params: Map<String, Any>? = null) {
    rLogger?.v(tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logD(tag: String, msg: String, params: Map<String, Any>? = null) {
    rLogger?.d(tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logI(tag: String, msg: String, params: Map<String, Any>? = null) {
    rLogger?.i(tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logW(tag: String, msg: String, params: Map<String, Any>? = null) {
    rLogger?.w(tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logE(tag: String, msg: String, params: Map<String, Any>? = null) {
    rLogger?.e(tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logF(tag: String, msg: String, params: Map<String, Any>? = null) {
    rLogger?.f(tag = tag, msg = msg, params = params)
}

public inline val CoroutineScope.rLogger: RLogger? get() = coroutineContext.rLogger
public inline val CoroutineContext.rLogger: RLogger? get() = this[ReduxLoggerContextElement]

// ============================= Throwable extensions ============================= //

public suspend fun Throwable.logW(tag: String, msg: String? = null) {
    RLogger.e(
        tag = tag,
        msg = msg ?: "Warn cause: $this",
        params = mapOf("stackTrace" to stackTraceToString())
    )
}

public suspend fun Throwable.logE(tag: String, msg: String? = null) {
    RLogger.e(
        tag = tag,
        msg = msg ?: "Error cause: $this",
        params = mapOf("stackTrace" to stackTraceToString())
    )
}

public suspend fun Throwable.logF(tag: String, msg: String? = null) {
    RLogger.f(
        tag = tag,
        msg = msg ?: "Fatal cause: $this",
        params = mapOf("stackTrace" to stackTraceToString())
    )
}
