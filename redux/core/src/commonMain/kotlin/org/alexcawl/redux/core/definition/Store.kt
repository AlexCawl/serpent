package org.alexcawl.redux.core.definition

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow

/**
 * Represents a central store in a Redux-like state management architecture.
 *
 * A [Store] holds the application state, exposes it via a [StateFlow], and allows state changes
 * only through the [dispatch] method. It follows the unidirectional data flow pattern:
 * actions are dispatched, processed by reducers (or middleware), and result in a new state.
 *
 * The store itself does not modify the state directly. Instead, it delegates action handling
 * to a reducer or middleware chain, which produces a new state instance, ensuring immutability.
 *
 * @param State The type of the state held by this store. Must be immutable or effectively immutable
 *              to ensure predictable state transitions.
 *
 * @property state A [StateFlow] that emits the current state and allows observers to react
 *                to state changes in a coroutine-friendly way. Observers receive the current
 *                state immediately upon subscription and subsequent updates whenever the state changes.
 *
 * @property dispatch A [Dispatcher] function used to submit actions to the store.
 *                   Actions are typically plain objects representing an event or intent
 *                   to change the state. The dispatcher routes the action through
 *                   the store’s middleware and reducer chain to compute a new state.
 *
 * @see CoroutineScope
 * @see StateFlow
 * @see Dispatcher
 */
public interface Store<State> : CoroutineScope {
    public val state: StateFlow<State>
    public val dispatch: Dispatcher
}
