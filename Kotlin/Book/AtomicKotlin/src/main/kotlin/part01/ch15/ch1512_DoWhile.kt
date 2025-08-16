package part01.ch15

fun testConditionDoWhile(i: Int) = i < 100

fun main() {
    var i = 0
    do {
        print(".")
        i += 10
    } while (testConditionDoWhile(i))
}