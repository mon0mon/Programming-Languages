package part03.ch39

import atomictest.eq

fun main() {
    val s: String? = "abc"
    s!!.length eq 3
}