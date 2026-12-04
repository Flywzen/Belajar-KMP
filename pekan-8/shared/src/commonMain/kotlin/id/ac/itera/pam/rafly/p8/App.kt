package id.ac.itera.pam.rafly.p8

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.pam.rafly.p8.theme.KyotoColors
import id.ac.itera.pam.rafly.p8.theme.KyotoDuskTheme

@Composable
fun App() = KyotoDuskTheme {
    var status by remember { mutableStateOf("Tekan tombol untuk memicu fitur platform") }
    Scaffold { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Pertemuan 8 · Platform Specific & DI", style = MaterialTheme.typography.titleLarge, color = KyotoColors.WarmPeach)
            Text("Muhammad Rafly Yahya Ramadhan · 123140148", style = MaterialTheme.typography.labelMedium, color = KyotoColors.MistySlate)
            Button(onClick = { status = AppContainer.haptic.getar() }) {
                Text("Uji Haptic / Platform Service")
            }
            Text(status, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
