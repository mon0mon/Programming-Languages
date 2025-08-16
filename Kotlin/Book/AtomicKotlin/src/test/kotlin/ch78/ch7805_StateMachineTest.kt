package ch78

import part06.ch78.State
import part06.ch78.StateMachine
import kotlin.test.*

class StateMachineTest {
    val sm = StateMachine()
    @Test
    fun start() {
        sm.start()
        assertEquals(State.On, sm.state)
    }
    @Test
    fun `paused and resume`() {
        sm.start()
        sm.pause()
        assertEquals(State.Paused, sm.state)
        sm.resume()
        assertEquals(State.On, sm.state)
        sm.pause()
        assertEquals(State.Paused, sm.state)
    }
}
