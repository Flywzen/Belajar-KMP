package id.ac.itera.pam.rafly.p10

import kotlin.test.Test
import kotlin.test.assertEquals

class TestingDiTest {
    @Test
    fun counterTidakBolehNegatifDanBisaReset() {
        val counter = Counter()
        counter.decrement()
        assertEquals(0, counter.value.value)
        counter.increment()
        counter.increment()
        assertEquals(2, counter.value.value)
        counter.reset()
        assertEquals(0, counter.value.value)
    }

    @Test
    fun sessionLoggerMencatatDenganFakeClock() {
        val fakeClock = object : ClockProvider {
            override fun nowMs(): Long = 12345L
        }
        val logger = SessionLogger(fakeClock)
        logger.record("Login")
        assertEquals(listOf("[12345] Login"), logger.logs.value)
    }
}
