package id.ac.itera.laporkampus.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.ac.itera.laporkampus.ui.theme.KyotoDuskPalette

private val KATEGORI_LAPORAN = listOf("Fasilitas", "Listrik & AC", "Sanitasi", "Jaringan", "Kebersihan")

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun FormLaporanScreen(
    selesai: () -> Unit,
    vm: FormLaporanViewModel,
    slotFoto: @Composable () -> Unit = {}
) {
    val state by vm.uiState.collectAsState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("Buat Laporan Baru") },
                navigationIcon = {
                    IconButton(onClick = selesai) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (state.adaDraf) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = KyotoDuskPalette.WarmPeach.copy(alpha = 0.18f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Draf sebelumnya dipulihkan otomatis dari penyimpanan lokal.",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            Text(
                text = "Kategori",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                KATEGORI_LAPORAN.forEach { kat ->
                    FilterChip(
                        selected = state.kategori == kat,
                        onClick = { vm.pilihKategori(kat) },
                        label = { Text(kat) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = KyotoDuskPalette.SunsetOrange,
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            OutlinedTextField(
                value = state.judul,
                onValueChange = vm::ubahJudul,
                label = { Text("Judul Laporan") },
                placeholder = { Text("Contoh: Proyektor ruang 201 tidak menyala") },
                isError = state.errorJudul != null,
                supportingText = state.errorJudul?.let { err -> { Text(err) } },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.lokasi,
                onValueChange = vm::ubahLokasi,
                label = { Text("Lokasi / Gedung") },
                placeholder = { Text("Contoh: GKU 1 Lantai 2 R201") },
                isError = state.errorLokasi != null,
                supportingText = state.errorLokasi?.let { err -> { Text(err) } },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.deskripsi,
                onValueChange = vm::ubahDeskripsi,
                label = { Text("Deskripsi Tambahan (Opsional)") },
                placeholder = { Text("Jelaskan detail kerusakan atau kondisi...") },
                minLines = 3,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            slotFoto()

            Button(
                onClick = { vm.kirim(onSukses = selesai) },
                enabled = state.bisaKirim,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = KyotoDuskPalette.SunsetOrange,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = if (state.sedangKirim) "Mengirim..." else "Kirim Laporan",
                    modifier = Modifier.padding(vertical = 6.dp),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
