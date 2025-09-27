package org.alexcawl.serpent.redux.core.definition

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow

public interface Store<State>: CoroutineScope {
    public val state: StateFlow<State>
    public val dispatch: Dispatcher
}
