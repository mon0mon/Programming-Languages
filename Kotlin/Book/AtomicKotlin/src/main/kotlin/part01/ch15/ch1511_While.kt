package part01.ch15

fun testConditionWhile(i: Int) = i < 100

fun main() {
    var i = 0
    while (testConditionWhile(i)) {
        print(".")
        i += 10
    }
}