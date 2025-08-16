package `205_Exception_handling`.s_6

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Exception handling
 * CancellationException does not propagate to its parent
 * pg.125
 */

object MyNonPropagatingException : CancellationException()

suspend fun main(): Unit = coroutineScope {
    launch {  // 1
        launch {  // 2
            delay(2.toDuration(DurationUnit.SECONDS))
            println("Will not be printed")
        }
        throw MyNonPropagatingException // 3
    }

    launch {  // 4
        delay(2.toDuration(DurationUnit.SECONDS))
        println("Will be printed")
    }
}

// (2 sec)
// Will be printed
