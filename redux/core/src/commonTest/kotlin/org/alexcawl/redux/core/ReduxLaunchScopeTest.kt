package org.alexcawl.redux.core

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.test.runTest
import org.alexcawl.redux.core.launch.launchAction
import org.alexcawl.redux.core.launch.launchActionLinked
import org.alexcawl.redux.core.launch.launchIn
import org.alexcawl.redux.core.launch.launchInLinked
import org.alexcawl.redux.core.launch.launchLifecycleAction
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ReduxLaunchScopeTest {

    @ExperimentalCoroutinesApi
    @Test
    fun all_launches_ties_to_store_scope_job() = runTest {
        val storeJob = Job()
        val store = createStore(
            coroutineScope = CoroutineScope(storeJob),
            reducer = { state, _ -> state },
            preloadedState = Any(),
        )

        val launchAction = store.launchAction(
            action = Any(),
            start = CoroutineStart.LAZY,
        )

        val launchActionLinked = store.launchActionLinked(
            action = Any(),
            start = CoroutineStart.LAZY,
        )

        val launchIn = store.launchIn(start = CoroutineStart.LAZY) {}

        val launchInLinked = store.launchInLinked(start = CoroutineStart.LAZY) {}

        assertEquals(
            expected = launchAction.parent,
            actual = storeJob,
            message = "launchAction parent not equals to store Job",
        )
        assertEquals(
            expected = launchActionLinked.parent,
            actual = storeJob,
            message = "launchActionLinked parent not equals to store Job",
        )
        assertEquals(
            expected = launchIn.parent,
            actual = storeJob,
            message = "launchIn parent not equals to store Job",
        )
        assertEquals(
            expected = launchInLinked.parent,
            actual = storeJob,
            message = "launchInLinked parent not equals to store Job",
        )
    }

    @ExperimentalCoroutinesApi
    @Test
    fun all_launches_with_custom_job_ties_to_store_scope_job() = runTest {
        val storeJob = Job()
        val customJob = Job()
        val store = createStore(
            coroutineScope = CoroutineScope(storeJob),
            reducer = { state, _ -> state },
            preloadedState = Any(),
        )

        val launchAction = store.launchAction(
            action = Any(),
            context = customJob,
            start = CoroutineStart.LAZY,
        )

        val launchActionLinked = store.launchActionLinked(
            action = Any(),
            context = customJob,
            start = CoroutineStart.LAZY,
        )

        val launchIn = store.launchIn(
            context = customJob,
            start = CoroutineStart.LAZY
        ) {}

        val launchInLinked = store.launchInLinked(
            context = customJob,
            start = CoroutineStart.LAZY
        ) {}

        assertEquals(
            expected = launchAction.parent,
            actual = storeJob,
            message = "launchAction parent not equals to store Job",
        )
        assertEquals(
            expected = launchActionLinked.parent,
            actual = storeJob,
            message = "launchActionLinked parent not equals to store Job",
        )
        assertEquals(
            expected = launchIn.parent,
            actual = storeJob,
            message = "launchIn parent not equals to store Job",
        )
        assertEquals(
            expected = launchInLinked.parent,
            actual = storeJob,
            message = "launchInLinked parent not equals to store Job",
        )

        store.cancel()

        assertTrue(message = "launchAction did not canceled after store cancellation") { launchAction.isCancelled }
        assertTrue(message = "launchActionLinked did not canceled after store cancellation") { launchActionLinked.isCancelled }
        assertTrue(message = "launchIn did not canceled after store cancellation") { launchIn.isCancelled }
        assertTrue(message = "launchInLinked did not canceled after store cancellation") { launchInLinked.isCancelled }
    }

    @ExperimentalCoroutinesApi
    @Test
    fun lifecycle_launches_ties_to_lifecycle_scope_job() = runTest {
        val storeJob = Job()
        val store = createStore(
            coroutineScope = CoroutineScope(storeJob),
            reducer = { state, _ -> state },
            preloadedState = Any(),
        )
        val lifecycleJob = Job()
        val lifecycleScope = CoroutineScope(lifecycleJob + Dispatchers.Default)
        val lifecycleAction = store.launchLifecycleAction(
            lifecycleScope = lifecycleScope,
            action = Any(),
            context = Job(), // expect that this will not take any effect
            start = CoroutineStart.LAZY,
        )

        assertEquals(
            expected = lifecycleAction.parent?.parent,
            actual = lifecycleJob,
            message = "lifecycleAction.parent.parent not equals to lifecycleJob",
        )

        store.cancel()
        assertFalse { lifecycleAction.isCancelled }

        lifecycleScope.cancel()
        assertTrue { lifecycleAction.isCancelled }
    }
}
