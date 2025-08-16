package part02.ch29

import atomictest.*

fun main() {
    trace("Hello,")
    trace(47)
    trace("World!")
    trace eq """
        Hello,
        47
        World!
    """.trimIndent()
}