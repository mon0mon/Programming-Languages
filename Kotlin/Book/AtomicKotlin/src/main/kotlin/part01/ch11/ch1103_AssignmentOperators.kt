package part01.ch11

fun main() {
    var n = 10
    var d = 3
    print(n)
    while (n > d) {
        n -= d
        print(" - $d")
    }
    println(" = $n")
    var m = 10
    print(m)
    m %= d
    println(" % $d = $m")
}