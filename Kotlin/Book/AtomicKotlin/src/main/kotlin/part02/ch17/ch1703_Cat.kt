package part02.ch17

class Cat {
    fun meow() = "mrrrow!"
}

fun main() {
    val cat = Cat()
    val m1 = cat.meow()
    println(m1)
}