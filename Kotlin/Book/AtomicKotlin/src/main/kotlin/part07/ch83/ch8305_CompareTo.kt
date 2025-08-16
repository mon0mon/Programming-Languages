package part07.ch83

import atomictest.eq

data class Contact(
    val name: String,
    val mobile: String
): Comparable<Contact> {
    override fun compareTo(other: Contact) = name.compareTo(other.name)
}

fun main() {
    val alice = Contact("Alice", "0123456789")
    val bob = Contact("Bob", "9876543219")
    val carl = Contact("Carl", "5678901234")
    (alice < bob) eq true
    (alice <= bob) eq true
    (alice > bob) eq false
    (alice >= bob) eq false
    val contracts = listOf(bob, carl, alice)
    contracts.sorted() eq listOf(alice, bob, carl)
    contracts.sortedDescending() eq listOf(carl, bob, alice)
}
