package `205_Exception_handling`.s_3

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
 * SupervisorJob
 * pg.119
 */
fun main(): Unit = runBlocking {
    val scope = CoroutineScope(SupervisorJob())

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

// Exception in thread "DefaultDispatcher-worker-1" java.lang.Error: Some error
// Will be printed
