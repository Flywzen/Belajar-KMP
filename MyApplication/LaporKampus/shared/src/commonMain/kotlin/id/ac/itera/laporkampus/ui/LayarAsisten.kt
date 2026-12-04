package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.ai.SaranLaporan
import id.ac.itera.laporkampus.ui.theme.KyotoDuskPalette

private val CONTOH_KELUHAN = listOf(
    "AC di GKU 2 ruang 305 bocor dan tidak dingin",
    "WiFi eduroam di Gedung E putus terus saat praktikum",
    "Keran toilet lantai 1 perpustakaan patah dan air meluber"
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LayarAsisten(
    vm: AsistenViewModel,
    onPakai: (SaranLaporan) -> Unit
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
                .background(
                    Brush.linearGradient(
                        listOf(KyotoDuskPalette.MidnightNavy, KyotoDuskPalette.RoyalDuskBlue)
                    )
                )
                .padding(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "Asisten AI LaporKampus",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
                Text(
                    text = "Ceritakan masalah fasilitas kampus, AI akan merapikan kategori, lokasi, dan tingkat urgensinya.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = KyotoDuskPalette.WarmPeach
                )
            }
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Contoh cepat:",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                CONTOH_KELUHAN.forEach { contoh ->
                    AssistChip(
                        onClick = { vm.ubahIsi(contoh) },
                        label = { Text(contoh, maxLines = 1) }
                    )
                }
            }

            OutlinedTextField(
                value = state.isi,
                onValueChange = vm::ubahIsi,
                label = { Text("Tulis keluhan fasilitas") },
                placeholder = { Text("Contoh: Proyektor di GKU 1 R201 mati total...") },
                minLines = 3,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = vm::analisis,
                enabled = !state.sedangLoading,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = KyotoDuskPalette.SunsetOrange,
                    contentColor = Color.White
                )
            ) {
                if (state.sedangLoading) {
                    CircularProgressIndicator(
                        color = Color.White,
                        strokeWidth = 2.dp,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                } else {
                    Text(
                        text = "Analisis Keluhan",
                        modifier = Modifier.padding(vertical = 6.dp),
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            state.error?.let { err ->
                Text(err, color = MaterialTheme.colorScheme.error)
            }

            state.saran?.let { saran ->
                KartuSaran(saran = saran, onPakai = { onPakai(saran) })
            }
        }
    }
}

@Composable
fun KartuSaran(
    saran: SaranLaporan,
    onPakai: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Hasil Analisis AI",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = KyotoDuskPalette.WarmPeach
            )
            if (saran.judulRingkas.isNotBlank()) {
                InfoBaris("Judul Ringkas", saran.judulRingkas)
            }
            InfoBaris("Kategori", saran.kategori)
            InfoBaris("Lokasi / Gedung", saran.gedung)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Tingkat Urgensi", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = KyotoDuskPalette.SunsetOrange.copy(alpha = 0.18f)
                ) {
                    Text(
                        text = saran.urgensi,
                        style = MaterialTheme.typography.labelMedium,
                        color = KyotoDuskPalette.SunsetOrange,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }
            }

            Button(
                onClick = onPakai,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            ) {
                Text("Gunakan ke Form Laporan")
            }
        }
    }
}

@Composable
private fun InfoBaris(label: String, nilai: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(nilai, fontWeight = FontWeight.SemiBold)
    }
}
