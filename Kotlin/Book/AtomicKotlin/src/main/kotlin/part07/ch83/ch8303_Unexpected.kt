package part07.ch83

import atomictest.eq

fun main() {
    var list = listOf(1, 2)
    //  '+=' on a read-only list creates a new list under the hood
    list += 3   //  어쩌면 예상과 다를 수 있음
    list eq "[1, 2, 3]"
}
