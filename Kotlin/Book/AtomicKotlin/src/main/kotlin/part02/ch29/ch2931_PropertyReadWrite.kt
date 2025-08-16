package part02.ch29

import atomictest.eq

class Holder(var i: Int)

fun main() {
    val holder = Holder(10)
    holder.i eq 10
    holder.i = 20
}