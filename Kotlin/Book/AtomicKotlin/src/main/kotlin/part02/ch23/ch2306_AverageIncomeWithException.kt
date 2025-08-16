package part02.ch23

import atomictest.*

fun averageIncome2(income: Int, months: Int): Int =
    if (months == 0)
        throw IllegalArgumentException("Months can't be zero")
    else
        income / months

fun main() {
    averageIncome2(3300, 3) eq 1100
    capture {
        averageIncome2(5000, 0)
    } eq "IllegalArgumentException: " + "Months can't be zero"
}