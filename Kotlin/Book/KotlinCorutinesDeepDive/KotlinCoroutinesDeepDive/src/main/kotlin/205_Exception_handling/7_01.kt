package `205_Exception_handling`.s_7

import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Exception handling
 * Coroutine exception handler
 * pg.126
 */

fun main(): Unit = runBlocking {
    val handler = CoroutineExceptionHandler { ctx, exception ->
        println("Caught $exception")
    }
    val scope = CoroutineScope(SupervisorJob() + handler)
    scope.launch {
        delay(1.toDuration(DurationUnit.SECONDS))
        throw Error("Some error")
    }

    scope.launch {
        delay(2.toDuration(DurationUnit.SECONDS))
        println("Will be printed")
    }

    delay(3.toDuration(DurationUnit.SECONDS))
}
