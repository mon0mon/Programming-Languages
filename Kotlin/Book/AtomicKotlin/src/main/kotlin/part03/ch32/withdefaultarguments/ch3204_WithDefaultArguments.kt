package part03.ch32.withdefaultarguments

import atomictest.eq

fun f(n: Int = 0) = n + 373

fun main() {
    f() eq 373
}