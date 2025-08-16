package part07.ch82

import atomictest.eq

class A(val i: Int)

data class D(val i: Int)

//  equals() 연산자 오버라이드의 경우 반드시 멤버 함수로 오버라이드 해야함
//  'operator' modifier is inapplicable on this function: must be a member functio
//operator fun A.equals(input: A) {
//    TODO("Not Implemented")
//}

fun main() {
    //  일반 클래스
    val a = A(1)
    val b = A(1)
    val c = a
    (a == b) eq false
    (a == c) eq true
    //  데이터 클래스
    val d = D(1)
    val e = D(1)
    (d == e) eq true
}
