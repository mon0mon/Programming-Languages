package part05.ch60.abstractclasses

interface IntList {
    val name: String
    //  컴파일되지 않는다.
    //  Property initializers are not allowed in interfaces
//    val list = listOf(0)
}