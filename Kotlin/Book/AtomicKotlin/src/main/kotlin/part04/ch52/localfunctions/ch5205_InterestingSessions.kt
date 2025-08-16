package part04.ch52.localfunctions

import atomictest.eq

fun main() {
    sessions.any(
        fun(session: Session): Boolean {
            if (session.title.contains("Kotlin") && session.speaker in favoriteSpeakers) {
                return true
            }
            //  ... 추가 검사
            return false
        }
    ) eq true
}