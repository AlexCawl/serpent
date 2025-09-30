package org.alexcawl.redux.executionPause

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update

internal class StoreExecutionPauseControllerContext: ExecutionPauseControllerContext {

    private val pauseMode = MutableStateFlow<PauseMode>(PauseMode.SkipAll)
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
            PauseMode.PauseOnEveryMark -> pauseInternal(label)

            is PauseMode.PauseOnMark -> {
                if (mode.matcher(label)) {
                    pauseInternal(label)
                }
            }

            PauseMode.SkipAll -> {} // no-op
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
