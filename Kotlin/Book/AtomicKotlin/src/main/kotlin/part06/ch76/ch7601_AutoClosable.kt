package part06.ch76

import atomictest.eq
import part06.ch74.DataFile

fun main() {
    DataFile("Results.txt")
        .bufferedReader()
        .use { it.readLines().first() } eq "Results"
}
