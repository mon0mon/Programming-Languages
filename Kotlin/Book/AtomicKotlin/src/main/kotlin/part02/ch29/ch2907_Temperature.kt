package part02.ch29

import atomictest.*

class Temperature {
    var current = 0.0
    var sacle = "f"
    fun setFahrenheit(now: Double): Unit {
        current = now
        sacle = "f"
    }

    fun setCelsius(now: Double): Unit {
        current = now
        sacle = "c"
    }

    fun getFahrenheit(): Double =
        if (sacle == "f")
            current
        else
            current * 9.0 / 5.0 + 32.0

    fun getCelsius(): Double =
        if (sacle == "c")
            current
        else
            (current - 32.0) * 5.0 / 9.0
}

fun main() {
    val temp = Temperature()
    temp.setFahrenheit(98.6)
    temp.getFahrenheit() eq 98.6
    temp.getCelsius() eq 37.0
    temp.setCelsius(100.0)
    temp.getFahrenheit() eq 212.0
}
