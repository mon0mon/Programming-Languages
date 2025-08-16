package part02.ch22.testing2

import atomictest.eq

fun main() {
    //  모든 테스트가 실패함
    calculateBMI(160, 68) eq "Normal weight"
//    calculateBMI(100, 68) eq "Under weight"
//    calculateBMI(200, 68) eq "Over weight"
}

fun calculateBMI(weight: Int, height: Int): String {
    val bmi = weight / (height * height) / 703.07
    return if (bmi < 18.5) "Underweight"
    else if (bmi < 25) "Normal weight"
    else "Overweight"
}