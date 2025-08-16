package part05.ch70

import atomictest.eq

object JustOne {
    val n = 2
    fun f() = n * 10
    fun g() = this.n * 20
}

fun main() {
//    val x = JustOne() // 오류
    JustOne.n eq 2
    JustOne.f() eq 20
    JustOne.g() eq 40
}
