package part04.ch54.recursion

fun recurse(i: Int): Int = recurse(i + 1)

fun main() {
    println(recurse(1))
}