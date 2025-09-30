@file:Suppress("FunctionName")

package org.alexcawl.redux.actionBus

import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.flow.Flow
import org.alexcawl.redux.core.definition.Store
import kotlin.coroutines.CoroutineContext

@PublishedApi
internal suspend fun requireActionsBus(): Flow<Any> =
    currentCoroutineContext().requireActionsBus()

@PublishedApi
internal fun Store<*>.requireActionsBus(): Flow<Any> =
    coroutineContext.requireActionsBus()

@PublishedApi
internal fun CoroutineContext.requireActionsBus(): Flow<Any> =
    requireNotNull(value = this[ActionsBusHolder]) {
        "Action bus must be required on CoroutineContext with 'ActionsBusHolder'."
    }.actionsBus
