package part05.ch57

import atomictest.eq

enum class Material2 {
    Ceramic, Metal, Plastic
}

class GardenItem2(val name: String) {
    var material: Material2 = Material2.Plastic
    constructor(name: String, material: Material2): this(name) {
        this.material = material
    }
    constructor(material: Material2): this("Strange Thing", material)

    override fun toString() = "$material $name"
}

fun main() {
    GardenItem2("Elf").material eq Material2.Plastic
    GardenItem2("Snowman").name eq "Snowman"
    GardenItem2("Gazing Ball", Material2.Metal) eq "Metal Gazing Ball"
    GardenItem2(material = Material2.Ceramic) eq "Ceramic Strange Thing"
}