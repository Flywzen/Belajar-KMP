package id.ac.itera.pam.rafly.p10

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.pam.rafly.p10.theme.KyotoColors
import id.ac.itera.pam.rafly.p10.theme.KyotoDuskTheme

@Composable
fun App() = KyotoDuskTheme {
    val module = remember { AppModule() }
    val count by module.counter.value.collectAsState()
    val logs by module.logger.logs.collectAsState()

    Scaffold { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Pertemuan 10 · Testing & Dependency Injection", style = MaterialTheme.typography.titleLarge, color = KyotoColors.WarmPeach)
            Text("Muhammad Rafly Yahya Ramadhan · 123140148", style = MaterialTheme.typography.labelMedium, color = KyotoColors.MistySlate)
            Text("Counter: $count", style = MaterialTheme.typography.headlineMedium)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { module.counter.increment(); module.logger.record("Increment -> ${module.counter.value.value}") }) { Text("+1") }
                OutlinedButton(onClick = { module.counter.decrement(); module.logger.record("Decrement") }) { Text("-1") }
                TextButton(onClick = { module.counter.reset(); module.logger.record("Reset") }) { Text("Reset") }
            }
            Text("Session Logs:", style = MaterialTheme.typography.titleMedium)
            logs.takeLast(5).forEach { Text(it, color = KyotoColors.MistySlate) }
        }
    }
}
