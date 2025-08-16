package part06.ch76

import atomictest.eq
import part06.ch74.DataFile

fun main() {
    DataFile("Results.txt").useLines {
        it.filter { "#" in it }.first()
    } eq "# ok"
    DataFile("Results.txt").useLines { lines ->
        lines.filter { line ->
            "#" in line
        }.first()
    } eq "# ok"
}
