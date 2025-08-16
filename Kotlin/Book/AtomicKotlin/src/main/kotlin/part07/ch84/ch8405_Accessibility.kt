package part07.ch84

import atomictest.eq
import kotlin.properties.ReadOnlyProperty

class Person(
    private val first: String,
    private val last: String,
) {
    //  SAM 변환
    val name by ReadOnlyProperty<Person, String> {_, _ -> "$first $last"}
}

fun main() {
    val alien = Person("Floopy", "Noopers")
    alien.name eq "Floopy Noopers"
}
