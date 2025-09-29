package org.alexcawl.redux.common.common.usecase

import org.alexcawl.redux.core.definition.Store
import kotlin.concurrent.Volatile
import kotlin.reflect.KClass

public interface UseCaseMiddlewareBuilder<State> {

    public fun <Action: Any, R: Any> registerUseCase(
        actionClass: KClass<Action>,
        useCaseFactory: UseCaseFactory<State, Action, R>
    )
}

public fun interface UseCaseFactory<State, Action: Any, R: Any> {
    public fun create(store: Store<State>): UseCase<Action, R>
}

public inline fun <State, reified Action: Any, R: Any> UseCaseMiddlewareBuilder<State>.factory(
    factory: UseCaseFactory<State, Action, R>
): Unit = registerUseCase(Action::class, factory)

public inline fun <State, reified Action: Any, R: Any> UseCaseMiddlewareBuilder<State>.single(
    factory: UseCaseFactory<State, Action, R>
): Unit = factory(UseCaseSingleFactory(factory))

@PublishedApi
internal class UseCaseSingleFactory<State, Action: Any, R: Any>(
    delegate: UseCaseFactory<State, Action, R>
): UseCaseFactory<State, Action, R> {

    private var _delegate: UseCaseFactory<State, Action, R>? = delegate

    @Volatile
    private var _useCase: UseCase<Action, R>? = null

    override fun create(store: Store<State>): UseCase<Action, R> {
        val useCase = _useCase
        if (useCase != null) {
            return useCase
        }
        return atomicBlock(lock = this) {
            val useCase2 = _useCase
            if (useCase2 != null) {
                useCase2
            } else {
                val createdUseCase = _delegate!!.create(store)
                _useCase = createdUseCase
                _delegate = null
                createdUseCase
            }
        }
    }
}
