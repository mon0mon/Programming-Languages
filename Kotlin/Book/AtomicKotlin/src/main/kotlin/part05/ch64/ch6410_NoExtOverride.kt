package part05.ch64

import atomictest.*

open class Base {
    open fun f() = "Base.f()"
}

class Derived : Base() {
    override fun f() = "Derived.f()"
}

fun Base.g() = "Base.g()"
fun Derived.g() = "Derived.g()"

//  Base 타입으로 파라미터를 전달 받으므로
//  Base의 확장함수인 Base.g()가 호출됨
//      즉 확장함수에서는 다형성이 적용되지 않음
fun useBase(b: Base) {
    trace("Received ${b::class.simpleName}")
    trace(b.f())
    trace(b.g())
}

/**
 * 멤버함수
 * - 타입의 핵심을 반영해야함
 * - 해당 타입에 반드시 필수적인 연산을 포함할 필요가 있음
 *
 * 확장함수
 * - 해당 타입의 편의 기능 및 외부 연산을 위한 기능
 */
fun main() {
    useBase(Base())
    useBase(Derived())
    trace eq """
        Received Base
        Base.f()
        Base.g()
        Received Derived
        Derived.f()
        Base.g()
    """.trimIndent()
}
