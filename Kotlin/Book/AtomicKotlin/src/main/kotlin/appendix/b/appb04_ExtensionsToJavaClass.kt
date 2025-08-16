package appendix.b

import appendix.b.interoperability.Chameleon
import atomictest.eq

fun Chameleon.adjustTemperature(
    isHot: Boolean
) {
    color = if (isHot) "grey" else "black"
}

fun main() {
    val chameleon = Chameleon()
    chameleon.size = 2
    chameleon.size eq 2
    chameleon.adjustTemperature(isHot = true)
    chameleon.color eq "grey"
}