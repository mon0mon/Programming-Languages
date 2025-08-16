package part04.ch52

import atomictest.eq

fun first(): (Int) -> Int {
    val func = fun(i: Int) = i + 1
    func(1) eq 2
    return func
}

fun second(): (String) -> String {
    val func2 = { s: String -> "$s!" }
    func2("abc") eq "abc!"
    return func2
}

fun third(): () -> String {
    fun greet() = "Hi!"
    return ::greet
}

fun fourth() =
    fun() = "Hi!"

fun fifth() = { "Hi!" }

fun main() {
    val funRef1 = first()
    val funRef2 = second()
    val funRef3 = third()
    val funRef4 = fourth()
    val funRef5 = fifth()

    funRef1(42) eq 43
    funRef2("xyz") eq "xyz!"
    funRef3() eq "Hi!"
    funRef4() eq "Hi!"
    funRef5() eq "Hi!"
    first()(42) eq 43
    second()("xyz") eq "xyz!"
    third()() eq "Hi!"
    fourth()() eq "Hi!"
    fifth()() eq "Hi!"
}
