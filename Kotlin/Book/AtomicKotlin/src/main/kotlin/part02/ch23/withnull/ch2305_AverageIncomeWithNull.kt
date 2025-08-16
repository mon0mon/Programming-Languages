package part02.ch23.withnull

import atomictest.*

fun averageIncome(income: Int, months: Int): Int? =
    if (months == 0)
        null
    else
        income / months

fun main() {
    averageIncome(3300, 3) eq 1100
    averageIncome(5000, 0) eq null
}
