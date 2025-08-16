package part02.ch23

import atomictest.*

fun averageIncome(income: Int, months: Int): Int = income / months

fun main() {
    averageIncome(3300, 3) eq 1100
    capture {
        averageIncome(5000, 0)
    } eq "ArithmeticException: / by zero"
}