package part04.ch50

import atomictest.eq

fun main() {
    //  associateBy()는 Map<K, V>
    val map = people().associateBy { it.name }
    val resultMap = mapOf(
        "Alice" to Person("Alice", 21),
        "Arthricia" to Person("Arthricia", 15),
        "Bob" to Person("Bob", 25),
        "Bill" to Person("Bill", 25),
        "Birdperson" to Person("Birdperson", 42),
        "Charlie" to Person("Charlie", 21),
        "Crocubot" to Person("Crocubot", 42),
        "Franz" to Person("Franz", 21),
        "Revolio" to Person("Revolio", 33),
    )
    map eq resultMap
    //  groupBy는 Map<K, List<V>>
//    people().groupBy(Person::name) eq resultMap
}