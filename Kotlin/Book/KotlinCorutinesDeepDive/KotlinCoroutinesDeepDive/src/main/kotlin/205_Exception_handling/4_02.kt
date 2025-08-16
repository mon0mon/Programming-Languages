package `205_Exception_handling`.s_4

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.supervisorScope
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Exception handling
 * supervisorScope
 * pg.122
 */
fun main(): Unit = runBlocking {
    supervisorScope {
        launch {
            delay(1.toDuration(DurationUnit.SECONDS))
            throw Error("Some error")
        }

        launch {
            delay(2.toDuration(DurationUnit.SECONDS))
            println("Will be printed")
        }
    }

    delay(1.toDuration(DurationUnit.SECONDS))
    println("Done")
}

// Exception...
// Will be printed
// (1 sec)
// Done
