package part04.ch52

import atomictest.eq
import javax.swing.plaf.metal.MetalIconFactory.FileIcon16

fun main() {
    val logMsg = StringBuilder()
    fun log(message: String) =
        logMsg.appendLine(message)
    log("Starting computation")
    val x = 42  //  계산을 흉내 냄
    log("Computation result: $x")
    logMsg.toString() eq """
        Starting computation
        Computation result: 42
    """.trimIndent()
}