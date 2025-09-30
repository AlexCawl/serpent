@file:Suppress("FunctionName")

package org.alexcawl.redux.appState

import org.alexcawl.redux.useCase.UseCase

public interface AppStateUseCase<Action : Any> : UseCase<AppState, Action>
