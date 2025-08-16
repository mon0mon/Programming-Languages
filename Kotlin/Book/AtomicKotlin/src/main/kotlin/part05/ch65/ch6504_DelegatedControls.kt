package part05.ch65

import atomictest.eq

class DelegatedControls(
    private val controls: SpaceShipControls = SpaceShipControls()
): Controls by controls {
    override fun turboBoost() = "${controls.turboBoost()}... boooooooost!"
}

fun main() {
    val controls = DelegatedControls()
    controls.forward(100) eq "forward 100"
    controls.turboBoost() eq "turbo boost... boooooooost!"
}
