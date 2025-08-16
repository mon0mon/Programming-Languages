package part07.ch84

import atomictest.eq
import part04.ch54.recursion.fibonacci
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

class Fibonacci : ReadWriteProperty<Any?, Long> {
    private var current: Long = 0
    override fun getValue(thisRef: Any?, property: KProperty<*>) = current

    override fun setValue(thisRef: Any?, property: KProperty<*>, value: Long) {
        current = fibonacci(value.toInt())
    }
}

fun main() {
    var fib by Fibonacci()
    fib eq 0L
    fib = 22L
    fib eq 17711L
    fib = 90L
    fib eq 2880067194370816120L
}
