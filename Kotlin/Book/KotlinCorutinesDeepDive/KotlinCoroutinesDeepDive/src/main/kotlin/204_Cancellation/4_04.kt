package `204_Cancellation`.s_4

import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.yield
import java.time.Duration
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Cancellation
 * Stopping the unstoppable
 * pg.113
 */

suspend fun main(): Unit = coroutineScope {
    val job = Job()
    launch(job) {
        repeat(1000) { num ->
            Thread.sleep(Duration.ofMillis(200))
            ensureActive()
            println("Printing $num")
        }
    }

    delay(1.1.toDuration(DurationUnit.SECONDS))
    job.cancelAndJoin()
    println("Cancelled successfully")
    delay(1.toDuration(DurationUnit.SECONDS))
}
