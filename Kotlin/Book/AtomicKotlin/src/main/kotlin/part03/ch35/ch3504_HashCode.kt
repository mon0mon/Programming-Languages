package part03.ch35

import atomictest.eq

data class Key(val name: String, val id: Int)

fun main() {
    val korov: Key = Key("Korvo", 19)
    korov.hashCode() eq -2041757108
    val map = HashMap<Key, String>()
    map[korov] = "Alien"
    map[korov] eq "Alien"
    val set = HashSet<Key>()
    set.add(korov)
    set.contains(korov) eq true
}