package part03.ch30.extensionfunctions

import atomictest.eq

//  singleQuote()를 두 번 적용해서 작은따옴표를 두 개 붙인다
fun String.strangeQuote() = this.singleQuote().singleQuote()

fun String.tooManyQuotes() = doubleQuote().doubleQuote()

fun main() {
    "Hi".strangeQuote() eq "''Hi''"
    "Hi".tooManyQuotes() eq "\"\"Hi\"\""
}