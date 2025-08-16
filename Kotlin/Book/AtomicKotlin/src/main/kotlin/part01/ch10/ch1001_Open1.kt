package part01.ch10

fun isOpen1(hour: Int): Unit {
    val open = 9
    val closed = 20
    println("Operating hours: $open - $closed")
    val status =
        if (hour >= open && hour <= closed)
            true
        else
            false
    println("Open: $status")
}

fun main() = isOpen1(6)