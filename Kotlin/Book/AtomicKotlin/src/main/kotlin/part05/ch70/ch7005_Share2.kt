package part05.ch70

import atomictest.eq

fun g() {
    Shared.i += 7
}

fun main() {
    f()
    g()
    Shared.i eq 12
}
