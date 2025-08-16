package part07.ch83

import atomictest.eq

data class Person(
    val name: String,
    val age: Int
) {
    //  컴파일러가 다음 두 함수를 생성해준다
//    fun component1() = name
//    fun component2() = age
}

fun main() {
    val person = Person("Alice", 29)
    val (name, age) = person
    //  앞의 구조 분해 대입은 다음과 같은 방식으로 처리된다
    val name_ = person.component1()
    val age_ = person.component2()
    name eq "Alice"
    age eq 29
    name_ eq "Alice"
    age_ eq 29
}
