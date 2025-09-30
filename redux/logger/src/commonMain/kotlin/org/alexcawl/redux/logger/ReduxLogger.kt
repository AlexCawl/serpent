@file:Suppress("TooManyFunctions")

package org.alexcawl.redux.logger

public interface ReduxLogger {

    public fun log(level: Level, tag: String, msg: String, params: Map<String, Any>? = null)

    public enum class Level {
        VERBOSE, DEBUG, INFO, WARN, ERROR, FATAL
    }

    public companion object {

        public suspend fun logRaw(level: Level, tag: String, msg: String, params: Map<String, Any>? = null) {
            reduxLogger()?.log(level = level, tag = tag, msg = msg, params = params)
        }

        public suspend fun v(tag: String, msg: String, params: Map<String, Any>? = null) {
            reduxLogger()?.v(tag = tag, msg = msg, params = params)
        }

        public suspend fun d(tag: String, msg: String, params: Map<String, Any>? = null) {
            reduxLogger()?.d(tag = tag, msg = msg, params = params)
        }

        public suspend fun i(tag: String, msg: String, params: Map<String, Any>? = null) {
            reduxLogger()?.i(tag = tag, msg = msg, params = params)
        }

        public suspend fun w(tag: String, msg: String, params: Map<String, Any>? = null) {
            reduxLogger()?.w(tag = tag, msg = msg, params = params)
        }

        public suspend fun e(tag: String, msg: String, params: Map<String, Any>? = null) {
            reduxLogger()?.e(tag = tag, msg = msg, params = params)
        }

        public suspend fun f(tag: String, msg: String, params: Map<String, Any>? = null) {
            reduxLogger()?.f(tag = tag, msg = msg, params = params)
        }
    }

    public data object Stub : ReduxLogger {
        override fun log(level: Level, tag: String, msg: String, params: Map<String, Any>?): Unit = Unit
    }
}
