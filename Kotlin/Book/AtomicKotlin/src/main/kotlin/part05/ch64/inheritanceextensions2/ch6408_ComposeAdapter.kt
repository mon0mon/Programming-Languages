package part05.ch64.inheritanceextensions2

import atomictest.*
import part05.ch64.LibType
import part05.ch64.utility1
import part05.ch64.utility2

class MyClass { //  open된 클래스가 아님
    fun g() = trace("g()")
    fun h() = trace("h()")
}

fun useMyClass(mc: MyClass) {
    mc.g()
    mc.h()
}

class MyClassAdaptedForLib : LibType {
    val field = MyClass()
    override fun f1() = field.h()

    override fun f2() = field.g()
}

fun main() {
    val mc = MyClassAdaptedForLib()
    utility1(mc)
    utility2(mc)
    useMyClass(mc.field)
    trace eq "h() g() g() h() g() h()"
}
