package id.ac.itera.pam.rafly.p10

import kotlin.test.Test
import kotlin.test.assertEquals

class CounterTest {
    @Test
    fun nilaiAwalAdalahNol() {
        val counter = Counter()
        assertEquals(0, counter.value.value)
    }

    @Test
    fun incrementDanDecrementTidakPernahNegatif() {
        val counter = Counter()
        counter.decrement()
        assertEquals(0, counter.value.value)
        counter.increment()
        counter.increment()
        counter.decrement()
        assertEquals(1, counter.value.value)
    }

    @Test
    fun resetMengembalikanKeNol() {
        val counter = Counter()
        counter.increment()
        counter.increment()
        counter.reset()
        assertEquals(0, counter.value.value)
    }
}
