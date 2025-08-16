package part05.ch72

import atomictest.eq

class Numbered2
private constructor(private val id: Int) {  //  Numbered2의 비공개 생성자
    override fun toString() = "#$id"

    companion object Factory {
        fun create(size: Int) =
            List(size) { Numbered2(it) }
    }
}

fun main() {
    Numbered2.create(0) eq "[]"
    Numbered2.create(5) eq "[#0, #1, #2, #3, #4]"
}
