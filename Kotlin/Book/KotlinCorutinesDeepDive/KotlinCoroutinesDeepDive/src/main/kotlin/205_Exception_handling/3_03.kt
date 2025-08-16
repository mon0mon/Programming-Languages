package `205_Exception_handling`.s_3

import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Exception handling
 * SupervisorJob
 * pg.121
 */
fun main(): Unit = runBlocking {
    val job = SupervisorJob()

    launch(job) {
        delay(1.toDuration(DurationUnit.SECONDS))
        throw Error("Some error")
    }

    launch(job) {
        delay(2.toDuration(DurationUnit.SECONDS))
        println("Will be printed")
    }

    job.join()
}

// (1 sec)
// Exception...
// (1 sec)
// Will be printed
