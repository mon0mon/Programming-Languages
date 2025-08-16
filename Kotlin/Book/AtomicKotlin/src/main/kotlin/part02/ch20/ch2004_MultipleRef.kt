package part02.ch20

class Counter(var start: Int) {
    fun incremnt(): Unit {
        start += 1
    }

    override fun toString(): String = start.toString()
}

class CounterHolder(counter: Counter) {
    private val ctr = counter
    override fun toString(): String = "CounterHolder: " + ctr
}

fun main() {
    val c = Counter(11)
    val ch = CounterHolder(c)
    println(ch)
    c.incremnt()
    println(ch)
    val ch2 = CounterHolder(Counter(9))
    println(ch2)
}