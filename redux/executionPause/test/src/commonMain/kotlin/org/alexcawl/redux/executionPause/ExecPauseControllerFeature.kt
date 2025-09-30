package org.alexcawl.redux.executionPause

import org.alexcawl.redux.core.ReduxFeature
import org.alexcawl.redux.core.definition.StoreEnhancer

public class ExecPauseControllerFeature<State>: ReduxFeature<State> {
    override val enhancer: StoreEnhancer<State> = ExecPauseControllerStoreEnhancer()
}
