package part01.ch15

fun isNumRange(n: Int) = n in 50..100

fun notLowerCase(ch: Char) = ch !in 'a' ..'z'

fun main() {
    val i1 = 11
    val i2 = 100
    val c1 = 'K'
    val c2 = 'k'
    println("$i1 ${isNumRange(i1)}")
    println("$i2 ${isNumRange(i2)}")
    println("$c1 ${notLowerCase(c1)}")
    println("$c2 ${notLowerCase(c2)}")
}