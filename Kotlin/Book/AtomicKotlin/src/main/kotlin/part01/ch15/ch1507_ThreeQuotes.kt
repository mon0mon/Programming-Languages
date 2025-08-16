package part01.ch15

fun json(q: String, a: Int) = """{
    "question" : "$q",
    "answer" : $a
}"""

fun main() {
    println(json("The Ultimate", 42))
}