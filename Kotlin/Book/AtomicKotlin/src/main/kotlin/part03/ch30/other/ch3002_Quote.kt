package part03.ch30.other

import atomictest.eq
import part03.ch30.extensionfunctions.doubleQuote
import part03.ch30.extensionfunctions.singleQuote

fun main() {
    "Single".singleQuote() eq "'Single'"
    "Double".doubleQuote() eq "\"Double\""
}