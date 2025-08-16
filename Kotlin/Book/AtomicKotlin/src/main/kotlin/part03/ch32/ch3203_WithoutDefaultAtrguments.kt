package part03.ch32

import atomictest.eq

fun f(n: Int) = n + 373
fun f() = part03.ch32.withdefaultarguments.f(0)

fun main() {
    f() eq 373
}