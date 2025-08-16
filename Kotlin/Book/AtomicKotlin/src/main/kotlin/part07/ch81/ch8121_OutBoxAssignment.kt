package part07.ch81

import part07.ch81.variance.*

val outCatBox: OutBox<Cat> = OutBox(Cat())
val outPetBox: OutBox<Pet> = outCatBox
val outAnyBox: OutBox<Any> = outCatBox

fun getting() {
    val cat = outCatBox.get()
    val pet = outPetBox.get()
    val any = outAnyBox.get()
}
