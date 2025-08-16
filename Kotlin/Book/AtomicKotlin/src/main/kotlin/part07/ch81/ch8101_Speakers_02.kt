package part07.ch81

import atomictest.eq

sealed interface Obj {}

class Person2 : Obj {
    fun speak() = "Hi!"
}

class Dog2 : Obj {
    fun bark() = "Ruff!"
}

class Robot2 : Obj {
    fun communication() = "Beep!"
}

fun talk2(speaker: Obj) = when (speaker) {
    is Person2 -> speaker.speak()
    is Dog2 -> speaker.bark()
    is Robot2 -> speaker.communication()
}

fun main() {
    talk2(Person2()) eq "Hi!"
    talk2(Dog2()) eq "Ruff!"
    talk2(Robot2()) eq "Beep!"
    //  The integer literal does not conform to the expected type Obj
//    talk2(11) eq "Not a talker"
}
