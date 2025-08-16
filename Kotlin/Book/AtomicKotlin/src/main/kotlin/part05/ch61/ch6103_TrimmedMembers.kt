package part05.ch61

import atomictest.*

fun trim(shape: Shape) {
    trace(shape.draw())
    trace(shape.erase())
    //  컴파일 되지 않는다.
//    shape.color()
//    shape.rotate()
}

fun main() {
    trim(Square())
    trim(Triangle())
    trace eq """
        Square.draw
        Square.erase
        Triangle.draw
        Triangle.erase
    """.trimIndent()
}
