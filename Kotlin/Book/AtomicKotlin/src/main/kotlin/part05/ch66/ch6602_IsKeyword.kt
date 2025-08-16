package part05.ch66

fun main() {
    val b1: Base = Derived1()
    if (b1 is Derived1)
        b1.g()  //   'is' 검사의 영역 내부
    val b2: Base = Derived2()
    if (b2 is Derived2)
        b2.h()  //  'is' 검사의 영역 내부
}
