package part02.ch20

private var index = 0
private class Animal(val name: String)

private fun recordAnimal(animal: Animal): Unit {
    println("Animal #$index: ${animal.name}")
    index++
}

fun recordAnimals(): Unit {
    recordAnimal(Animal("Tiger"))
    recordAnimal(Animal("Antelope"))
}

fun recordAnimalsCount(): Unit {
    println("$index animals are here!")
}