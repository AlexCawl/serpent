package org.alexcawl.redux.logger

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.updateAndGet
import kotlinx.coroutines.withContext
import org.alexcawl.redux.core.definition.Dispatcher
import org.alexcawl.redux.core.definition.MiddlewareDispatch
import org.alexcawl.redux.core.definition.Store
import org.alexcawl.redux.core.launch.AsyncActionExecutionContext
import org.alexcawl.redux.core.launch.asyncActionExecutionContext
import kotlin.jvm.JvmStatic

internal class HierarchicalActionLogDispatch<State>(
    private val tag: String,
    private val indentStr: String = "|",
    private val indentSpaceLen: Int = 5,
    private val asyncActionIndentStr: String = "<",
    private val asyncActionIndentSpaceStr: String = "-",
    private val actionToString: (Any) -> String = { action -> "[$action]" },
) : MiddlewareDispatch<State> {

    private val fullIndentStr = buildString {
        append(value = indentStr)
        repeat(times = indentSpaceLen) {
            append(value = " ")
        }
    }

    override suspend fun invoke(store: Store<State>, next: Dispatcher, action: Any): Any {
        val asyncActionExecutionContext: AsyncActionExecutionContext? = asyncActionExecutionContext()
        val actionExecutionContext: ActionExecutionContext? = actionExecutionContext()
        val currentDepth: Int = actionExecutionContext?.actionCallStackDepth ?: 0
        val parentIndex: Int? = actionExecutionContext?.parentIndex
        val actionIndex: Int = nextIndex()
        val indent: String = buildString {
            repeat(times = currentDepth) { index: Int ->
                if (index == 0 && asyncActionExecutionContext != null) {
                    append(value = indentStr)
                    append(value = asyncActionIndentStr)
                    repeat(times = asyncActionExecutionContext.index) {
                        append(value = asyncActionIndentSpaceStr)
                    }
                    repeat(times = indentSpaceLen - asyncActionExecutionContext.index - 1) {
                        append(value = " ")
                    }
                } else {
                    append(value = fullIndentStr)
                }
            }
        }
        val parentIndexStr: String = parentIndex?.let { "[$it]" } ?: ""
        val actionAsStr: String = actionToString(action)
        ReduxLogger.i(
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
        ) {
            next(action = action)
        }
    }

    private companion object {

        @JvmStatic
        private val endToEndIndex = MutableStateFlow(0)

        @JvmStatic
        fun nextIndex(): Int = endToEndIndex.updateAndGet { value: Int -> value + 1 }
    }
}
