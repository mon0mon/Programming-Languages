package part02.ch17

class Hamster {
    fun speak() = "Squeak! "
    fun exercise() =
        this.speak() + speak() + "Running on wheel"
}

fun main() {
    val hamster = Hamster()
    println(hamster.exercise())
}