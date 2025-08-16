package part04.ch49.manipulatinglists

import atomictest.eq

class Book(
    val title: String,
    val authors: List<String>,
)

fun main() {
    val books = listOf(
        Book("1984", listOf("George Orwell")),
        Book("Ulysses", listOf("James Joyce")),
    )

    val resultList = listOf("George Orwell", "James Joyce")
    books.map { it.authors }.flatten() eq resultList
    books.flatMap { it.authors } eq resultList
}