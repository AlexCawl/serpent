@file:Suppress("FunctionName")

package org.alexcawl.redux.common.common

import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.composeDispatchChain

public fun <State : Any> MiddlewareChain(
    vararg middlewares: Middleware<State>,
): Middleware<State> = Middleware container@{ store ->
    val chain = middlewares.map { middleware -> middleware.chainIn(store) }
    return@container DispatchChain { next -> composeDispatchChain(chain).linkWith(next) }
}

public inline fun <State : Any, reified Action : Any> MiddlewareChainForAction(
    vararg middlewares: Middleware<State>,
): Middleware<State> =
    Middleware container@{ store ->
        val chain = middlewares.map { middleware -> middleware.chainIn(store) }
        return@container DispatchChain chain@{ next ->
            val dispatcher = composeDispatchChain(chain).linkWith(next)
            return@chain Dispatcher { action ->
                if (action is Action) {
                    dispatcher(action)
                } else {
                    next(action)
                }
            }
        }
    }
