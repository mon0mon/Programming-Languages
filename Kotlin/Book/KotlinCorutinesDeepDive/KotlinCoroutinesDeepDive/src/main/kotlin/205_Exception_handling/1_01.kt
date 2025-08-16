package `205_Exception_handling`.s_1

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Exception handling
 * pg.116
 */
fun main(): Unit = runBlocking {
    launch {
        launch {
            delay(1.toDuration(DurationUnit.SECONDS))
            throw Error("Some error")
        }

        launch {
            delay(2.toDuration(DurationUnit.SECONDS))
            println("Will not be printed")
        }

        launch {
            delay(0.5.toDuration(DurationUnit.SECONDS)) // faster than the exception
            println("Will be printed")
        }
    }

    launch {
        delay(2.toDuration(DurationUnit.SECONDS))
        println("Will not be printed")
    }
}

// Will be printed
// Exception in thread "main" java.lang.Error: Some error...
