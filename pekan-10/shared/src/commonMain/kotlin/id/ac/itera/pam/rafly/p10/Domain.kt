package id.ac.itera.pam.rafly.p10

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.koin.dsl.module

interface ClockProvider {
    fun nowMs(): Long
}

class SystemClockProvider : ClockProvider {
    override fun nowMs(): Long = 1_700_000_000_000L
}

class Counter {
    private val _value = MutableStateFlow(0)
    val value: StateFlow<Int> = _value.asStateFlow()

    fun increment() { _value.value += 1 }
    fun decrement() { if (_value.value > 0) _value.value -= 1 }
    fun reset() { _value.value = 0 }
}

class SessionLogger(private val clock: ClockProvider) {
    private val _logs = MutableStateFlow<List<String>>(emptyList())
    val logs: StateFlow<List<String>> = _logs.asStateFlow()

    fun record(event: String) {
        _logs.value = _logs.value + "[${clock.nowMs()}] $event"
    }
}

class AppModule(
    val clock: ClockProvider = SystemClockProvider(),
    val counter: Counter = Counter(),
    val logger: SessionLogger = SessionLogger(clock)
)

val koinAppModule = module {
    single<ClockProvider> { SystemClockProvider() }
    single { Counter() }
    single { SessionLogger(get()) }
}
