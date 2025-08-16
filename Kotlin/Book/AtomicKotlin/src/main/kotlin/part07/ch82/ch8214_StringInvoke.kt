package part07.ch82

import atomictest.eq

operator fun String.invoke(
    f: (s: String) -> String,
) = f(this)

fun main() {
    "mumbling" { it.uppercase() } eq "MUMBLING"
}
