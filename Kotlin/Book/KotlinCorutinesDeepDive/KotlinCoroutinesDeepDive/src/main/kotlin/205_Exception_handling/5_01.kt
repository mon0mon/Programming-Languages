package `205_Exception_handling`.s_5

import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.supervisorScope
import kotlin.time.DurationUnit
import kotlin.time.toDuration

/**
 * Part 2: Kotlin Coroutines library
 * Exception handling
 * Await
 * pg.124
 */

class MyException : Throwable()

suspend fun main() = supervisorScope {
    val str1 = async<String> {
        delay(1.toDuration(DurationUnit.SECONDS))
        throw MyException()
    }

    val str2 = async {
        delay(2.toDuration(DurationUnit.SECONDS))
        "Text2"
    }

    try {
        println(str1.await())
    } catch (e: MyException) {
        println(e)
    }

    println(str2.await())
}
