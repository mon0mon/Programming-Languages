package part07.ch83

import atomictest.eq

fun main() {
    var list = listOf(1, 2)
    val intial = list
    list += 3
    list eq "[1, 2, 3]"
    list = list.plus(4)
    list eq "[1, 2, 3, 4]"
    intial eq "[1, 2]"
}
