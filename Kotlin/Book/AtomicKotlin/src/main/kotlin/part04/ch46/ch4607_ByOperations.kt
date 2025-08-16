package part04.ch46

import atomictest.eq

data class Product(
    val description: String,
    val price: Double
)

fun main() {
    val products = listOf(
        Product("bread", 2.0),
        Product("wine", 5.0)
    )
    products.sumOf { it.price.toBigDecimal() } eq 7.0

    products.sortedByDescending { it.price } eq
            "[Product(description=wine, price=5.0)," +
            " Product(description=bread, price=2.0)]"
    products.minByOrNull { it.price } eq Product("bread", 2.0)
}