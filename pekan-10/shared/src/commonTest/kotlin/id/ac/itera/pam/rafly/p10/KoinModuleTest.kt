package id.ac.itera.pam.rafly.p10

import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class KoinModuleTest {
    @AfterTest
    fun tearDown() {
        stopKoin()
    }

    @Test
    fun koinAppModuleBerhasilResolveSemuaDependensi() {
        val koin = startKoin { modules(koinAppModule) }.koin
        val clock = koin.get<ClockProvider>()
        val counter = koin.get<Counter>()
        val logger = koin.get<SessionLogger>()

        assertNotNull(clock)
        assertNotNull(counter)
        assertNotNull(logger)

        counter.increment()
        logger.record("Koin OK")
        assertEquals(1, counter.value.value)
        assertEquals(1, logger.logs.value.size)
    }
}
