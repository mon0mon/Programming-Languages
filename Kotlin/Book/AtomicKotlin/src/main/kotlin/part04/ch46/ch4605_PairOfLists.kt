package part04.ch46

import atomictest.eq

fun createPair() = Pair(1, "one")

fun main() {
    val (i, s) = createPair()
    i eq 1
    s eq "one"
}