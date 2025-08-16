package concepts.classAndObjects.classes.constructors

/**
 * https://kotlinlang.org/docs/classes.html#constructors
 */
class Customer(name: String) {
    val customerKey = name.uppercase()
}