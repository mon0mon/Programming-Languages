package part05.ch69

fun localClasses() {
    open class Amphibian
    class Frog : Amphibian()

    val amphibian: Amphibian = Frog()
}
