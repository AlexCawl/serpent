package org.alexcawl.redux.logger

import kotlinx.coroutines.CoroutineScope
import org.alexcawl.redux.logger.ReduxLogger.Level.DEBUG
import org.alexcawl.redux.logger.ReduxLogger.Level.ERROR
import org.alexcawl.redux.logger.ReduxLogger.Level.FATAL
import org.alexcawl.redux.logger.ReduxLogger.Level.INFO
import org.alexcawl.redux.logger.ReduxLogger.Level.VERBOSE
import org.alexcawl.redux.logger.ReduxLogger.Level.WARN

public fun ReduxLogger.v(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = VERBOSE, tag = tag, msg = msg, params = params)
}

public fun ReduxLogger.d(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = DEBUG, tag = tag, msg = msg, params = params)
}

public fun ReduxLogger.i(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = INFO, tag = tag, msg = msg, params = params)
}

public fun ReduxLogger.w(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = WARN, tag = tag, msg = msg, params = params)
}

public fun ReduxLogger.e(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = ERROR, tag = tag, msg = msg, params = params)
}

public fun ReduxLogger.f(tag: String, msg: String, params: Map<String, Any>? = null) {
    log(level = FATAL, tag = tag, msg = msg, params = params)
}

// ============================= CoroutineScope extensions ============================= //

public fun CoroutineScope.log(
    level: ReduxLogger.Level,
    tag: String,
    msg: String,
    params: Map<String, Any>? = null,
) {
    reduxLogger?.log(level = level, tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logV(tag: String, msg: String, params: Map<String, Any>? = null) {
    reduxLogger?.v(tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logD(tag: String, msg: String, params: Map<String, Any>? = null) {
    reduxLogger?.d(tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logI(tag: String, msg: String, params: Map<String, Any>? = null) {
    reduxLogger?.i(tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logW(tag: String, msg: String, params: Map<String, Any>? = null) {
    reduxLogger?.w(tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logE(tag: String, msg: String, params: Map<String, Any>? = null) {
    reduxLogger?.e(tag = tag, msg = msg, params = params)
}

public fun CoroutineScope.logF(tag: String, msg: String, params: Map<String, Any>? = null) {
    reduxLogger?.f(tag = tag, msg = msg, params = params)
}

// ============================= Throwable extensions ============================= //

public suspend fun Throwable.logW(tag: String, msg: String? = null) {
    ReduxLogger.e(
        tag = tag,
        msg = msg ?: "Warn cause: $this",
        params = mapOf("stackTrace" to stackTraceToString())
    )
}

public suspend fun Throwable.logE(tag: String, msg: String? = null) {
    ReduxLogger.e(
        tag = tag,
        msg = msg ?: "Error cause: $this",
        params = mapOf("stackTrace" to stackTraceToString())
    )
}

public suspend fun Throwable.logF(tag: String, msg: String? = null) {
    ReduxLogger.f(
        tag = tag,
        msg = msg ?: "Fatal cause: $this",
        params = mapOf("stackTrace" to stackTraceToString())
    )
}
