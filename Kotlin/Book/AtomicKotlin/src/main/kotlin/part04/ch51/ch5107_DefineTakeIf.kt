package part04.ch51

import atomictest.eq

fun <T> T.takeIf(
    perdicate: (T) -> Boolean
) : T? {
    return if (perdicate(this)) this else null
}

fun main() {
    "abc".takeIf { it != "XXX" } eq "abc"
    "XXX".takeIf { it != "XXX" } eq null
}