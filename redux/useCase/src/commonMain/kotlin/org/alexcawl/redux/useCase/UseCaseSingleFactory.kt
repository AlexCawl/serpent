package org.alexcawl.redux.useCase

import org.alexcawl.redux.core.definition.Store
import kotlin.concurrent.Volatile

@PublishedApi
internal class UseCaseSingleFactory<State : Any, Action : Any>(
    delegate: UseCaseFactory<State, Action>,
) : UseCaseFactory<State, Action> {

    private var _delegate: UseCaseFactory<State, Action>? = delegate

    @Volatile
    private var _useCase: UseCase<State, Action>? = null

    override fun create(store: Store<State>): UseCase<State, Action> {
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