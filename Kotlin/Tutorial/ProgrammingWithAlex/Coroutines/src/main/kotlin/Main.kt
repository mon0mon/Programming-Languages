package xyz.mon0mon

import kotlinx.coroutines.*
import kotlinx.coroutines.Dispatchers.Default
import kotlin.time.DurationUnit
import kotlin.time.toDuration

fun main() { // executed on the main thread
    println("Main program starts: ${Thread.currentThread().name}")

    val start = System.currentTimeMillis()
    val parentJob = CoroutineScope(Default).launch {

        val job1 = launch {
            println(getData1(Thread.currentThread().name))
            if (!isActive) {
                return@launch
            }
        }
        job1.cancelAndJoin()
        val job2 = launch {
            println(getData2(Thread.currentThread().name))
        }
    }
    runBlocking {
        parentJob.join()
    }
    parentJob.invokeOnCompletion {
        it?.let {
            println("Parent job FAILED: ${it.message}")
        } ?: println("Parent job SUCCESS!")
    }
    println("elapsedTime = ${System.currentTimeMillis() - start}")

    println("Main program ends: ${Thread.currentThread().name}")
}

private suspend fun getData1(threadName: String): String {
    println("Fake work1 starts: $threadName")
    delay(2.toDuration(DurationUnit.SECONDS))
    println("Fake work1 end: $threadName")

    return "Result 1"
}

private suspend fun getData2(threadName: String): String {
    println("Fake work2 starts: $threadName")
    delay(2.toDuration(DurationUnit.SECONDS))
    println("Fake work2 end: $threadName")

    return "Result 2"
}
