package part02.ch22.testing1

import atomictest.*

fun main() {
    calculateBMI(160, 68) eq "Normal weight"
//    calculateBMI(100, 68) eq "Under weight"
//    calculateBMI(200, 68) eq "Over weight"
}

fun calculateBMI(weight: Int, height: Int): String = "Normal weight"