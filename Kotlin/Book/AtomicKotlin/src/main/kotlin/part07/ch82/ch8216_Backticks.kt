package part07.ch82

fun `A long name with spaces`() = Unit
fun `*how* is this working?`() = Unit
fun `'when' is a keyword`() = Unit
//  Name contains illegal characters: <>:
//fun `Illegal characters :<>`() = Unit

fun main() {
    `A long name with spaces`()
    `*how* is this working?`()
    `'when' is a keyword`()
}
