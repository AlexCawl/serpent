@file:Suppress("FunctionName")

package org.alexcawl.redux.useCase

import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store
import kotlin.reflect.KClass

public inline fun <State: Any, reified Action: Any> useCaseMiddleware(
    noinline builder: UseCaseMiddlewareBuilder<State>.() -> Unit,
): Middleware<State> {
    return useCaseMiddleware(actionTypeFilter = Action::class, builder = builder)
}

public fun <State: Any> useCaseMiddleware(
    actionTypeFilter: KClass<*>,
    builder: UseCaseMiddlewareBuilder<State>.() -> Unit,
): Middleware<State> {
    return UseCaseMiddlewareBuilderImpl<State>(actionType = actionTypeFilter)
        .apply(block = builder)
        .build()
}

private fun <State : Any> useCaseMiddleware(
    actionType: KClass<*>,
    factories: MutableMap<KClass<*>, UseCaseFactory<*, Any>>,
): Middleware<State> {
    return Middleware { store: Store<State> ->
        DispatchChain { next: Dispatcher ->
            Dispatcher { action: Any ->
                if (actionType.isInstance(value = action)) {
                    @Suppress("UNCHECKED_CAST")
                    val factory: UseCaseFactory<State, Any>? = factories[action::class] as? UseCaseFactory<State, Any>
                    val useCase: UseCase<State, Any>? = factory?.create(store = store)
                    useCase?.execute(action = action) ?: next(action = action)
                } else {
                    next(action = action)
                }
            }
        }
    }
}

private class UseCaseMiddlewareBuilderImpl<State : Any>(
    private val actionType: KClass<*>,
): UseCaseMiddlewareBuilder<State> {

    private val factories: MutableMap<KClass<*>, UseCaseFactory<*, Any>> = mutableMapOf()

    @Suppress("UNCHECKED_CAST")
    override fun <Action : Any> registerUseCase(
        actionClass: KClass<Action>,
        useCaseFactory: UseCaseFactory<State, Action>
    ) {
        val useCaseNotRegistered: Boolean = factories[actionClass] == null
        if (useCaseNotRegistered) {
            factories[actionClass] = useCaseFactory as UseCaseFactory<*, Any>
        } else {
            error("UseCase with action class: $actionClass already registered.")
        }
    }

    fun build(): Middleware<State> {
        return useCaseMiddleware(actionType = actionType, factories = factories)
    }
}
