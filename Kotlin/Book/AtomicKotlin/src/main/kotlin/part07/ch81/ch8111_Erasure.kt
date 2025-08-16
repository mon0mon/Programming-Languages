package part07.ch81

fun main() {
    val strings = listOf("a", "b", "c")
    val all: List<Any> = listOf(1, 2, "x")
    useList(strings)
    useList(all)
}

fun useList(list: List<Any>) {
    //  Cannot check for instance of erased type: List<String>
//    if (list is List<String>) {}
}
