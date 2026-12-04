package id.ac.itera.pam.rafly.p7

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import id.ac.itera.pam.rafly.p7.db.CatatanDb
import id.ac.itera.pam.rafly.p7.theme.KyotoColors
import id.ac.itera.pam.rafly.p7.theme.KyotoDuskTheme
import kotlinx.coroutines.Dispatchers

@Composable
fun App() = KyotoDuskTheme {
    val db = remember { CatatanDb(DriverFactory().createDriver()) }
    val catatanList by db.catatanQueries.semua().asFlow().mapToList(Dispatchers.Default).collectAsState(emptyList())
    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Scaffold { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Pertemuan 7 · SQLDelight Offline Notes", style = MaterialTheme.typography.titleLarge, color = KyotoColors.WarmPeach)
            Text("Muhammad Rafly Yahya Ramadhan · 123140148", style = MaterialTheme.typography.labelMedium, color = KyotoColors.MistySlate)
            OutlinedTextField(value = judul, onValueChange = { judul = it }, label = { Text("Judul Catatan") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = isi, onValueChange = { isi = it }, label = { Text("Isi Catatan") }, modifier = Modifier.fillMaxWidth())
            Button(
                onClick = {
                    if (judul.isNotBlank()) {
                        db.catatanQueries.tambah(judul.trim(), isi.trim())
                        judul = ""; isi = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Simpan ke SQLite") }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(catatanList, key = { it.id }) { item ->
                    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.fillMaxWidth().padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column(Modifier.weight(1f)) {
                                Text(item.judul, style = MaterialTheme.typography.titleMedium)
                                Text(item.isi, color = KyotoColors.MistySlate)
                            }
                            TextButton(onClick = { db.catatanQueries.hapus(item.id) }) { Text("Hapus") }
                        }
                    }
                }
            }
        }
    }
}
