package part07.ch85

import atomictest.eq
import kotlin.properties.Delegates

class Team {
    var msg = ""
    var captain: String by Delegates.observable("<0>") {
        prop, old, new -> msg += "${prop.name} $old to $new "
    }
}

fun main() {
    val team = Team()
    team.captain = "Adam"
    team.captain = "Amanda"
    team.msg eq "captain <0> to Adam captain Adam to Amanda"
}
