package part02.ch18

class Sofa {
    val cover: String = "Loveseat cover"
}

fun main() {
    var sofa = Sofa()

    //  Val cannot reassign
    //  sofa.cover = "New cover"
    sofa = Sofa()
}