package part05.ch69

import atomictest.eq
import part05.ch69.Airport.Plane

class Airport(private val code: String) {
    open class Plane {
        //  자신을 둘러싼 클래스의 private 프러퍼티에 접근할 수 있다
        fun contact(airpot: Airport) = "Contacting ${airpot.code}"
    }
    private class PrivatePlane : Plane()
    fun privatePlane(): Plane = PrivatePlane()
}

fun main() {
    val denver = Airport("DEN")
    var plane = Plane()
    plane.contact(denver) eq "Contacting DEN"
    //  다음과 같이 할 수 없다
    // Cannot access 'PrivatePlane': it is private in 'Airport'
//    val privatePlane = Airport.PrivatePlane()
    val frankfurt = Airport("FRA")
    plane = frankfurt.privatePlane()
    //  다음과 같이 할 수 없다
    //  Unresolved reference: PrivatePlane
//    val p = plane as PrivatePlane
    plane.contact(frankfurt) eq "Contacting FRA"
}
