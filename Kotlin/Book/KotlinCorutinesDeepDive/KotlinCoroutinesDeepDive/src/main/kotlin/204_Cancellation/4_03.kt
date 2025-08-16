package `204_Cancellation`.s_4

import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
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
 * pg.112
 */

suspend fun main(): Unit = coroutineScope {
    val job = Job()
    launch(job) {
        do {
            Thread.sleep(Duration.ofMillis(200))
            println("Printing")
        } while (isActive)
    }

    delay(1.1.toDuration(DurationUnit.SECONDS))
    job.cancelAndJoin()
    println("Cancelled successfully")
    delay(1.toDuration(DurationUnit.SECONDS))
}
