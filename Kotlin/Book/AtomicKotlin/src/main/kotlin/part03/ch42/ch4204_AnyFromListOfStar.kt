package part03.ch42

import atomictest.eq

fun main() {
    val list: List<*> = listOf(1, 2)
    val any = list[0]
    any eq 1
}