package `204_Cancellation`.s_5

import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Cancellation
 * suspendCancellableCoroutine
 * pg.114
 */

suspend fun someTask() = suspendCancellableCoroutine<Unit> { cont ->
    cont.invokeOnCancellation {
        // do cleanup
    }
    // rest of the implementation
}
