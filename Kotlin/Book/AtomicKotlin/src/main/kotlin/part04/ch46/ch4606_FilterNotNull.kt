package part04.ch46

import atomictest.eq

fun main() {
    val list = listOf(1, 2, null)
    list.filterNotNull() eq "[1, 2]"

    val list2: List<Int> = listOf(1, 2)
    list.filterNotNull() eq "[1, 2]"
}