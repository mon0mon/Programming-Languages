package ch78

import part06.ch78.allGood
import part06.ch78.fortyTwo
import kotlin.test.*

class SampleTest {
    @Test
    fun testFortyTwo() {
        expect(42, "Incorrect,") { fortyTwo() }
    }

    @Test
    fun testAllGood() {
        assertTrue(allGood(), "Not good")
    }
}
