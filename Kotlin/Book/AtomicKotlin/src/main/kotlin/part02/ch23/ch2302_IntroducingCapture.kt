package part02.ch23

import atomictest.*

fun main() {
    capture {
        "!$".toInt()
    } eq "NumberFormatException: " +
            """For input string: "1$"""
}