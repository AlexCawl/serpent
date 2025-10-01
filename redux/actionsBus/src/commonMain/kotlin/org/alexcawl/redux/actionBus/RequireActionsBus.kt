@file:Suppress("FunctionName")

package org.alexcawl.redux.actionBus

import kotlinx.coroutines.flow.Flow
import org.alexcawl.redux.core.definition.Store
import kotlin.coroutines.CoroutineContext

internal fun Store<*>.requireActionsBus(): Flow<Any> =
    coroutineContext.requireActionsBus()

internal fun CoroutineContext.requireActionsBus(): Flow<Any> =
    requireNotNull(value = this[ActionsBusHolder]) {
        "Action bus must be required on CoroutineContext with 'ActionsBusHolder'."
    }.actionsBus
