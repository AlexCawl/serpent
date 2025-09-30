package org.alexcawl.redux.test

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import org.alexcawl.redux.common.ExecPauseControllerContext
import org.alexcawl.redux.core.ReduxFeature
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.definition.StoreCreator
import org.alexcawl.redux.core.definition.StoreEnhancer
import org.alexcawl.redux.test.PauseMode.PauseOnEveryMark
import org.alexcawl.redux.test.PauseMode.PauseOnMark
import org.alexcawl.redux.test.PauseMode.SkipAll

public class ExecPauseControllerFeature<State>: ReduxFeature<State> {
    override val enhancer: StoreEnhancer<State> = ExecPauseControllerStoreEnhancer()
}

public suspend fun Store<*>.resumeWithSkippingAll(
    label: String? = null,
) {
    resumeExec(
        resumeLabel = label,
        newMode = SkipAll,
    )
}

public suspend fun Store<*>.resumeWithPausing(
    label: String? = null,
) {
    resumeExec(
        resumeLabel = label,
        newMode = PauseOnEveryMark,
    )
}

public suspend fun Store<*>.resumeTo(
    resumeLabel: String? = null,
    pauseLabel: (String?) -> Boolean,
) {
    resumeExec(
        resumeLabel = resumeLabel,
        newMode = PauseOnMark(matcher = pauseLabel)
    )
}

private suspend inline fun Store<*>.resumeExec(
    resumeLabel: String? = null,
    newMode: PauseMode? = null
) {
    execPauseControllerContext?.resume(
        label = resumeLabel,
        newMode = newMode
    )
}

private inline val Store<*>.execPauseControllerContext: StoreExecPauseControllerContext?
    get() = requireNotNull(coroutineContext[ExecPauseControllerContext])
        as? StoreExecPauseControllerContext

private sealed interface PauseMode {

    data object SkipAll: PauseMode

    data object PauseOnEveryMark: PauseMode

    data class PauseOnMark(val matcher: (label: String?) -> Boolean): PauseMode
}

private class ExecPauseControllerStoreEnhancer<State>: StoreEnhancer<State> {

    override fun enhance(storeCreator: StoreCreator<State>): StoreCreator<State> {
        return StoreCreator { reducer, initialState, en: StoreEnhancer<State>? ->
            val store = storeCreator.create(reducer, initialState, en)
            object: Store<State> {
                override val coroutineContext = store.coroutineContext + StoreExecPauseControllerContext()
                override val state = store.state
                override val dispatch = store.dispatch
            }
        }
    }
}

private class StoreExecPauseControllerContext: ExecPauseControllerContext {

    private val pauseMode = MutableStateFlow<PauseMode>(SkipAll)
    private val pauses = mutableListOf<PauseMark>()

    private var mode: PauseMode
        get() = pauseMode.value
        set(newMode) {
            pauseMode.update { newMode }
        }

    suspend fun resume(
        label: String?,
        newMode: PauseMode?
    ) {
        newMode?.let { mode = it }
        val mark = label?.let {
            pauses.firstOrNull { it.label == label }
        } ?: pauses.firstOrNull { it.label == null }
        mark?.resume()
    }

    override suspend fun pause(label: String?) {
        when (val mode = pauseMode.value) {
            PauseOnEveryMark -> pauseInternal(label)

            is PauseOnMark -> {
                if (mode.matcher(label)) {
                    pauseInternal(label)
                }
            }

            SkipAll -> {} // no-op
        }
    }

    private suspend fun pauseInternal(label: String?) {
        PauseMark(label = label).pause()
    }

    private inner class PauseMark(
        val label: String? = null,
    ) {
        private val pause = MutableSharedFlow<Any?>()

        suspend fun pause() {
            pauses.add(this)
            pause.first()
        }

        suspend fun resume() {
            pauses.remove(element = this)
            pause.emit(value = this)
        }
    }
}
