package part03.ch38

import atomictest.eq
import kotlin.math.exp

fun checkLength(s: String?, expected: Int): Unit {
    val length1 = if (s != null) s.length else 0
    val length2 = s?.length ?: 0
    length1 eq expected
    length2 eq expected
}

fun main() {
    checkLength("abc", 3)
    checkLength(null, 0)
}