package `205_Exception_handling`.s_2

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Exception handling
 * Stop breaking my coroutines
 * pg.117
 */
fun main(): Unit = runBlocking {
    // Don't wrap in a try-catch here. It will be ignored.
    try {
        launch {
            delay(1.toDuration(DurationUnit.SECONDS))
            throw Error("Some error")
        }
    } catch (e: Throwable) { // nope, does not help here
        println("Will not be printed")
    }

    launch {
        delay(2.toDuration(DurationUnit.SECONDS))
        println("Will not be printed")
    }
}

// Exception in thread "main" java.lang.Error: Some error...
