package part07.ch82

import atomictest.eq

fun equalsWithIf(a: E?, b: E?) =
    if (a === null)
        b === null
    else
        a == b

fun equalsWithElvis(a: E?, b: E?) =
    a?.equals(b) ?: (b === null)


