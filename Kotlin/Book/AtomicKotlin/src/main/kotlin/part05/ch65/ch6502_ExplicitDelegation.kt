package part05.ch65

import atomictest.eq

class ExplicitControls : Controls {
    private val controls = SpaceShipControls()
    //  수동으로 위임 구현하기
    override fun up(velocity: Int) = controls.up(velocity)

    override fun down(velocity: Int) = controls.down(velocity)

    override fun left(velocity: Int) = controls.left(velocity)

    override fun right(velocity: Int) = controls.right(velocity)

    override fun forward(velocity: Int) = controls.forward(velocity)

    override fun back(velocity: Int) = controls.back(velocity)

    override fun turboBoost() = controls.turboBoost() + "... boooooooost!"
}

fun main() {
    val controls = ExplicitControls()
    controls.forward(100) eq "forward 100"
    controls.turboBoost() eq "turbo boost... boooooooost!"
}
