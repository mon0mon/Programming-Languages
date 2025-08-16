package part07.ch84

import atomictest.eq
import part06.ch74.DataFile

class Configuration {
    var user by FileDelegate()
    var id by FileDelegate()
    var project by FileDelegate()
}

fun main() {
    val config = Configuration()
    config.user = "Luciano"
    config.id = "Ramalho47"
    config.project = "MyLittlePython"
    DataFile("user.txt").readText() eq "Luciano"
    DataFile("id.txt").readText() eq "Ramalho47"
    DataFile("project.txt").readText() eq "MyLittlePython"
}
