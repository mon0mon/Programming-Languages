package part04.ch49.manipulatinglists

import atomictest.eq

fun main() {
    val intRange = 1..3

    val resultString = "[" +
            "[(1, 1), (1, 2), (1, 3)], " +
            "[(2, 1), (2, 2), (2, 3)], " +
            "[(3, 1), (3, 2), (3, 3)]" +
            "]"
    intRange.map { a ->
        intRange.map { b -> a to b }
    } eq resultString

    val flattenResultString = "[" +
            "(1, 1), (1, 2), (1, 3), " +
            "(2, 1), (2, 2), (2, 3), " +
            "(3, 1), (3, 2), (3, 3)" +
            "]"
    intRange.map { a ->
        intRange.map { b -> a to b }
    }.flatten() eq flattenResultString
    intRange.flatMap { a ->
        intRange.map { b -> a to b }
    } eq flattenResultString
}