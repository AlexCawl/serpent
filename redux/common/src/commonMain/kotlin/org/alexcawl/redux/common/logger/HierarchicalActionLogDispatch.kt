@file:Suppress("FunctionName")

package org.alexcawl.redux.common.logger

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.updateAndGet
import kotlinx.coroutines.withContext
import org.alexcawl.redux.core.AsyncActionExecutionContext
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.MiddlewareDispatch
import org.alexcawl.redux.core.definition.Store
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.coroutineContext
import kotlin.jvm.JvmStatic

public class HierarchicalActionLogDispatch<State>(
    private val tag: String,
    private val indentStr: String = "|",
    private val indentSpaceLen: Int = 5,
    private val asyncActionIndentStr: String = "<",
    private val asyncActionIndentSpaceStr: String = "-",
    private val actionToString: (Any) -> String = { action -> "[$action]" },
): MiddlewareDispatch<State> {

    private val fullIndentStr = StringBuilder()
        .apply {
            append(indentStr)
            repeat(indentSpaceLen) {
                append(" ")
            }
        }
        .toString()

    override suspend fun invoke(store: Store<State>, next: Dispatcher, action: Any): Any {
        val asyncActionExecutionContext = coroutineContext[AsyncActionExecutionContext]
        val actionExecutionContext = coroutineContext[ActionExecutionContext]
        val currentDepth = actionExecutionContext?.actionCallStackDepth ?: 0
        val parentIndex = actionExecutionContext?.parentIndex
        val actionIndex = nextIndex()
        val indent = StringBuilder()
            .apply {
                repeat(currentDepth) { index ->
                    if (index == 0 && asyncActionExecutionContext != null) {
                        append(indentStr)
                        append(asyncActionIndentStr)
                        repeat(asyncActionExecutionContext.index) {
                            append(asyncActionIndentSpaceStr)
                        }
                        repeat(indentSpaceLen - asyncActionExecutionContext.index - 1) {
                            append(" ")
                        }
                    } else {
                        append(fullIndentStr)
                    }
                }
            }
            .toString()
        val parentIndexStr = parentIndex?.let { "[$it]" } ?: ""
        val actionAsStr = actionToString(action)
        RLogger.Companion.i(
            tag = tag,
            msg = """
            |$indent$parentIndexStr$actionAsStr[$actionIndex]
            """.trimMargin(),
            params = null,
        )
        return withContext(
            context = ActionExecutionContext(
                actionCallStackDepth = currentDepth + 1,
                parentIndex = actionIndex,
            ),
        ) { next(action) }
    }

    private companion object {

        @JvmStatic
        private val endToEndIndex = MutableStateFlow(0)

        @JvmStatic
        fun nextIndex(): Int = endToEndIndex.updateAndGet { it + 1 }
    }
}

private class ActionExecutionContext(
    val actionCallStackDepth: Int,
    val parentIndex: Int?,
): CoroutineContext.Element {

    override val key: CoroutineContext.Key<*> get() = Key

    companion object Key: CoroutineContext.Key<ActionExecutionContext>

    override fun toString(): String =
        "ActionExecutionContext(actionCallStackDepth=$actionCallStackDepth,parentIndex=$parentIndex)"
}
