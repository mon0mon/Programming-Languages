package `206_Coroutine_scope_functions`.s2_4

import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Coroutine scope functions
 * coroutineScope
 * pg.132
 */

suspend fun longTask() = coroutineScope {
    launch {
        delay(1.toDuration(DurationUnit.SECONDS))
        val name = coroutineContext[CoroutineName]?.name
        println("[$name] Finished task 1")
    }
    launch {
        delay(2.toDuration(DurationUnit.SECONDS))
        val name = coroutineContext[CoroutineName]?.name
        println("[$name] Finished task 2")
    }
}

fun main() = runBlocking(CoroutineName("Parent")) {
    val job = launch(CoroutineName("Parent")) {
        longTask()
    }
    delay(1.5.toDuration(DurationUnit.SECONDS))
    job.cancel()
}

// (1 sec)
// [Parent] Finished task 1
