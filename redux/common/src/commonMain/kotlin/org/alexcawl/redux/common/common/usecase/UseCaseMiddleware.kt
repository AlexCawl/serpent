@file:Suppress("FunctionName")

package org.alexcawl.redux.common.common.usecase

import org.alexcawl.redux.core.definition.DispatchChain
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.Middleware
import org.alexcawl.redux.core.definition.Store
import kotlin.reflect.KClass

public inline fun <State: Any, reified Action: Any> UseCaseMiddleware(
    noinline builder: UseCaseMiddlewareBuilder<State>.() -> Unit
): Middleware<State> = UseCaseMiddleware(Action::class, builder)

public fun <State: Any> UseCaseMiddleware(
    actionTypeFilter: KClass<*>,
    builder: UseCaseMiddlewareBuilder<State>.() -> Unit
): Middleware<State> {
    return UseCaseMiddlewareBuilderImpl<State>(actionTypeFilter).apply(builder).build()
}

private typealias GetGenericUseCaseFactory = UseCaseFactory<*, Any, *>

private fun <State> UseCaseMiddleware(
    actionType: KClass<*>,
    factories: MutableMap<KClass<*>, GetGenericUseCaseFactory>,
): Middleware<State> {
    return Middleware { store: Store<State> ->
        DispatchChain { next ->
            Dispatcher { action ->
                if (actionType.isInstance(action)) {
                    @Suppress("UNCHECKED_CAST")
                    val factory = factories[action::class] as? UseCaseFactory<State, Any, *>
                    val useCase = factory?.create(store)
                    useCase?.execute(action) ?: next(action)
                } else {
                    next(action)
                }
            }
        }
    }
}

private class UseCaseMiddlewareBuilderImpl<State>(
    private val actionType: KClass<*>
): UseCaseMiddlewareBuilder<State> {

    private val factories: MutableMap<KClass<*>, GetGenericUseCaseFactory> = mutableMapOf()

    @Suppress("UNCHECKED_CAST")
    override fun <Action: Any, R: Any> registerUseCase(
        actionClass: KClass<Action>,
        useCaseFactory: UseCaseFactory<State, Action, R>
    ) {
        val useCaseNotRegistered = factories[actionClass] == null
        if (useCaseNotRegistered) {
            factories[actionClass] = useCaseFactory as GetGenericUseCaseFactory
        } else {
            error("UseCase with action class: $actionClass already registered.")
        }
    }

    fun build(): Middleware<State> {
        return UseCaseMiddleware(actionType, factories)
    }
}
