package part04.ch52

import atomictest.eq
import part04.ch52.localfunctions.favoriteSpeakers
import part04.ch52.localfunctions.sessions

fun main() {
    sessions.any { session ->
        if (session.title.contains("Kotlin") && session.speaker in favoriteSpeakers) {
            return@any true
        }
        //  .. 추가 검사
        false
    } eq true
}