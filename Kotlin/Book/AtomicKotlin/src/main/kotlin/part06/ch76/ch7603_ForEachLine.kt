package part06.ch76

import atomictest.*
import part06.ch74.DataFile

fun main() {
    DataFile("Results.txt").forEachLine {
        if (it.startsWith("#"))
            trace("$it")
    }
    trace eq "# ok"
}
