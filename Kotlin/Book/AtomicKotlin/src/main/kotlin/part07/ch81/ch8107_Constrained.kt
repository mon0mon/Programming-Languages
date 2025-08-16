package part07.ch81

import atomictest.eq

fun <T : Disposable> nameOf(dispoable: T) = dispoable.name

//  확장 함수
fun <T : Disposable> T.name() = name

fun main() {
    recyclables.map { nameOf(it) } eq "[Plastic, Metal, Cardboard]"
    recyclables.map { it.name() } eq "[Plastic, Metal, Cardboard]"
}
