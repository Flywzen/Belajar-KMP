package id.ac.itera.pam.rafly.p9

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.pam.rafly.p9.theme.KyotoColors
import id.ac.itera.pam.rafly.p9.theme.KyotoDuskTheme
import kotlinx.coroutines.launch

data class PesanChat(val dariUser: Boolean, val teks: String)

@Composable
fun App() = KyotoDuskTheme {
    val repo: AiRepository = remember { SmartFallbackAiRepository() }
    val scope = rememberCoroutineScope()
    var input by remember { mutableStateOf("") }
    val chat = remember { mutableStateListOf(PesanChat(false, "Halo Rafly! Ada yang bisa dibantu terkait kuliah KMP?")) }

    Scaffold { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Pertemuan 9 · Integrasi AI API", style = MaterialTheme.typography.titleLarge, color = KyotoColors.WarmPeach)
            Text("Muhammad Rafly Yahya Ramadhan · 123140148", style = MaterialTheme.typography.labelMedium, color = KyotoColors.MistySlate)

            LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(chat) { pesan ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (pesan.dariUser) KyotoColors.SunsetOrange else MaterialTheme.colorScheme.surface
                    ) {
                        Text(pesan.teks, modifier = Modifier.padding(12.dp))
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = input, onValueChange = { input = it }, modifier = Modifier.weight(1f), placeholder = { Text("Tanya AI...") })
                Button(onClick = {
                    if (input.isNotBlank()) {
                        val q = input.trim()
                        input = ""
                        chat.add(PesanChat(true, q))
                        scope.launch {
                            val jawab = repo.tanya(PromptBuilder.formatKampusPrompt(q)).getOrElse { "Gagal" }
                            chat.add(PesanChat(false, jawab))
                        }
                    }
                }) { Text("Kirim") }
            }
        }
    }
}
