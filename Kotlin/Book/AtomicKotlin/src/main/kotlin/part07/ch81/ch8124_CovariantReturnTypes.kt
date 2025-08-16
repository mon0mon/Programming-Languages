package part07.ch81

interface Parent
interface Child : Parent

interface X {
    fun f(): Parent
}

interface Y : X {
    override fun f(): Child
}
