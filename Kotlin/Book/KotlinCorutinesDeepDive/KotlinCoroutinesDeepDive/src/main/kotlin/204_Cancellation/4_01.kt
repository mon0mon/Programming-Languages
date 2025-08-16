package `204_Cancellation`.s_4

import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Cancellation
 * Stopping the unstoppable
 * pg.110
 */

suspend fun main(): Unit = coroutineScope {
    val job = Job()
    launch(job) {
        repeat(1_000) { i->
            // We might have some complex operations or reading files here
            Thread.sleep(200)
            println("Printing $i")
        }
    }

    delay(1.toDuration(DurationUnit.SECONDS))
    job.cancelAndJoin()
    println("Cancelled successfully")
    delay(1.toDuration(DurationUnit.SECONDS))
}
