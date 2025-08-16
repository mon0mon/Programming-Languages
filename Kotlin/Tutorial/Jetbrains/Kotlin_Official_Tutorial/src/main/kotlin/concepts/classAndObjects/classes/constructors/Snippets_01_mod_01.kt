package concepts.classAndObjects.classes.constructors

/**
 * https://kotlinlang.org/docs/classes.html#constructors
 */
class InitOrderDemo02(name: String) {
    val firstProperty = "First property: $name".also(::println)

    init {
        println("First initializer block that prints $name")
    }

    val secondProperty = "Second property: ${name.length}".also(::println)

    init {
        println("Second initializer block that prints ${name.length}")
    }

    init {
        println("3rd Init")
        test()
    }

    private fun test() {
        println("executing test()")
        println("firstProperty: $firstProperty")
        println("secondProperty: $secondProperty")
    }
}


fun main() {
    InitOrderDemo02("hello")
}