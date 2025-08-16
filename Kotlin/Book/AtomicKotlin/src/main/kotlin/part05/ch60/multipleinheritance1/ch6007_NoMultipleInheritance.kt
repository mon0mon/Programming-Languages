package part05.ch60.multipleinheritance1

open class Animal
open class Mammal : Animal()
open class AquaticAnimal : Animal()

//  기반 클래스가 둘 이상이면 컴파일 되지 않는다.
//  Only one class may appear in a supertype list
//class Dolphin : Mammal(), AquaticAnimal()