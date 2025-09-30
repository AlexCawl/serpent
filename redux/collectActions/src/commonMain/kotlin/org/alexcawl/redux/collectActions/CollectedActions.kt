package org.alexcawl.redux.collectActions

import kotlinx.coroutines.CoroutineScope

internal fun CoroutineScope.collectedActions(): List<Any> {
    return coroutineContext.actionsCollector().collectedActions
}
