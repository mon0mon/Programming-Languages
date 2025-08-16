package part01.ch10

fun isOpen2(hour: Int): Unit {
    val open = 9
    val closed = 20
    println("Operating hours: $open - $closed")
    val status = hour >= open && hour <= closed
    println("Open: $status")
}

fun main() = isOpen2(6)