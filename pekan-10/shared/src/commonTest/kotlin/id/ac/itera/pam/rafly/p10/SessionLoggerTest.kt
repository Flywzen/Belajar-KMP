package id.ac.itera.pam.rafly.p10

import kotlin.test.Test
import kotlin.test.assertEquals

class SessionLoggerTest {
    @Test
    fun recordMencatatBeberapaEventDenganUrutanTepat() {
        var waktu = 1000L
        val fakeClock = object : ClockProvider {
            override fun nowMs(): Long = waktu
        }
        val logger = SessionLogger(fakeClock)

        logger.record("Buka Aplikasi")
        waktu = 2500L
        logger.record("Kirim Laporan")

        assertEquals(
            listOf("[1000] Buka Aplikasi", "[2500] Kirim Laporan"),
            logger.logs.value
        )
    }
}
