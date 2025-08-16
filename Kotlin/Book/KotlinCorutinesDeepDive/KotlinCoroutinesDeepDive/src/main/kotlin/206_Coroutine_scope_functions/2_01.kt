package `206_Coroutine_scope_functions`.s2

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Coroutine scope functions
 * coroutineScope
 * pg.130
 */

fun main() = runBlocking {
    val a = coroutineScope {
        delay(1.toDuration(DurationUnit.SECONDS))
        10
    }
    println("a is calculated")

    val b = coroutineScope {
        delay(1.toDuration(DurationUnit.SECONDS))
        20
    }

    println(a) // 10
    println(b) // 20
}

// (1 sec)
// a is calculated
// (1 sec)
// 10
// 20
