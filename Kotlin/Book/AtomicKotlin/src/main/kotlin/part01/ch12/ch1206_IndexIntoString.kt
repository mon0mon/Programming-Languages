package part01.ch12

fun main() {
    val s = "abc"
    var originalStr = "";
    var additionStr = "";
    for (i in 0.. s.lastIndex) {
        originalStr += s[i];
        additionStr += s[i] + 1;
    }
    println(originalStr)
    println(additionStr)
}