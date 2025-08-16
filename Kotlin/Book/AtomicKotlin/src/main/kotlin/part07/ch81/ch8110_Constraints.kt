package part07.ch81

import kotlin.random.Random

private val rnd = Random(47)

//  action()에 접근할 수 있지만 정확한 타입을 반환할 수 없다
fun List<Disposable>.inexact(): Disposable {
    val d = this[rnd.nextInt(size)]
    d.action()
    return d
}

//  제약이 없어서 action()에 접근할 수 없다
fun <T> List<T>.noAccess(): T {
    val d = this[rnd.nextInt(size)]
    //  Unresolved reference: action
//    d.action()
    return d
}

//  action()에 접근하고 정확한 타입을 반환한다
fun <T: Disposable> List<T>.both(): T {
    val d = this[rnd.nextInt(size)]
    d.action()
    return d
}

fun main() {
    val i = recyclables.inexact()
    val n = recyclables.noAccess()
    val b = recyclables.both()
}
