package part06.ch74

import part02.ch29.Roots
import kotlin.math.sqrt

class Robots (
    val root1: Double,
    val root2: Double
)

fun quadraticZeroes(
    a: Double,
    b: Double,
    c: Double,
): Roots {
    require(a != 0.0) { "a is zero" }
    val underRadical = b * b - 4 * a * c
    require(underRadical >= 0) {
        "Negative underRadical: $underRadical"
    }
    val squareRoot = sqrt(underRadical)
    val root1 = (-b - squareRoot) / 2 * a
    val root2 = (-b + squareRoot) / 2 * a
    return Roots(root1, root2)
}
