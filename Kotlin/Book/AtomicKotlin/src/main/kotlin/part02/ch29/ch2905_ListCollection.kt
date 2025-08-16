package part02.ch29

import atomictest.eq

fun main() {
    val list = listOf(19.2, 88.3, 22.1)
    list[1] eq 88.3
    list.reversed() eq listOf(22.1, 88.3, 19.2)
    list.sorted() eq listOf(19.2, 22.1, 88.3)
    list.sum() eq 129.6
}