package `206_Coroutine_scope_functions`.s2_6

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
 * pg.133
 */

suspend fun main(): Unit = coroutineScope {
    launch {
        delay(1.toDuration(DurationUnit.SECONDS))
        println("World")
    }
    println("Hello, ")
}

// Hello,
// (1 sec)
// World
