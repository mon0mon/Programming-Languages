package part07.ch81

import atomictest.eq

class Car {
    override fun toString() = "Car"
}

class CarCrate(private var c: Car) {
    private fun put(car: Car) { c = car }
    fun get(): Car = c
}

class Sample(var s: String) {

}

fun main() {
    val cc = CarCrate(Car())
    val car = cc.get()
    car eq "Car"
}
