package org.alexcawl.redux.core.definition


/**
 * A functional interface that defines a state reduction operation in a Redux-like architecture.
 *
 * A [Reducer] is responsible for specifying how the application's state changes in response to an action.
 * It is a pure function that takes the current [State] and an action, then returns a new [State] instance
 * without modifying the original state (immutability is a core principle).
 *
 * The reducer function must be deterministic and free of side effects (e.g. no network calls, no mutations),
 * ensuring predictable state transitions.
 *
 * @param State The type of the state managed by this reducer. Should be immutable or treated as such.
 *
 * @see Store
 */
public fun interface Reducer<State> {
    /**
     * Applies a state transition based on the given action.
     *
     * @param state The current state before the action is applied. Must not be mutated.
     *
     * @param action The action describing what occurred. Typically a sealed class or interface in Kotlin.
     *
     * @return A new state instance representing the state after applying the action.
     */
    public operator fun invoke(state: State, action: Any): State
}
