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
 * pg.120
 */
fun main(): Unit = runBlocking {
    // Don't do that, SupervisorJob with one children
    // and no parent works similar to just Job
    launch(SupervisorJob()) { // 1
        launch {
            delay(1.toDuration(DurationUnit.SECONDS))
            throw Error("Some error")
        }

        launch {
            delay(2.toDuration(DurationUnit.SECONDS))
            println("Will not be printed")
        }
    }

    delay(3.toDuration(DurationUnit.SECONDS))
}

// Exception
