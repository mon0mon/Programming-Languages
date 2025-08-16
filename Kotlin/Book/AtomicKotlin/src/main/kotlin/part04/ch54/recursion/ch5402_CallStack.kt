package part04.ch54.recursion

fun illegalState() {
//    throw IllegalStateException()
}

fun fail() = illegalState()

fun main() {
    fail()
}