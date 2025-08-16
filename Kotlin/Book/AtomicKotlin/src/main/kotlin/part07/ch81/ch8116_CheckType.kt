package part07.ch81

import atomictest.eq

inline fun <reified T> check(t: Any) = t is T

//  Cannot check for instance of erased type: T
//fun <T> check1(t: Any) = t is T

fun main() {
    check<String>("1") eq true
    check<Int>("1") eq false
}
