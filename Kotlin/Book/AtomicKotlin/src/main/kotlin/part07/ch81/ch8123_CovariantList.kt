package part07.ch81

import part07.ch81.variance.*
import part07.ch81.variance.Dog

fun main() {
    val catList = listOf(Cat())
    val petList : List<Pet> = catList
    var mutablePetList : MutableList<Pet> = mutableListOf(Cat())
    mutablePetList.add(Dog())
    //  타입 불일치 (type mismatch)
//    mutablePetList = mutableListOf<Cat>(Cat())
}
