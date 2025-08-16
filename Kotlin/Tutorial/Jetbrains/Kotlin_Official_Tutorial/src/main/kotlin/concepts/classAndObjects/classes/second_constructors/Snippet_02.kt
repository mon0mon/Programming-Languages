package concepts.classAndObjects.classes.second_constructors

class Person2(val name: String) {
    val children: MutableList<Person2> = mutableListOf()
    constructor(name: String, parent: Person2) : this(name) {
        parent.children.add(this)
    }
}