package part01.ch12

fun main() {
    val range1 = 1..10
    val range2 = 0 until 10
    //  Kotlin 1.8 이후 도입
    //  정수뿐만 아니라 실수에 대해서도 사용 가능
    val range3 = 0 ..< 10
    println(range1)
    println(range2)
    println(range3)
}