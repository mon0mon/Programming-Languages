package part07.ch82

import atomictest.eq

data class Molecule2(
    val id: Int = idCount++,
    var attached: Molecule2? = null
) {
    companion object {
        private var idCount = 0
    }
    operator fun plus(other: Molecule2) {
        if (other.attached != null) {
            other.attached = null
        }
        attached = other
    }
}

fun main() {
    val m1 = Molecule2()
    val m2 = Molecule2()
    m1 + m2
    m1 eq "Molecule2(id=0, attached=Molecule2(id=1, attached=null))"
    m2 + m1
    m2 eq "Molecule2(id=1, attached=Molecule2(id=0, attached=null))"
}
