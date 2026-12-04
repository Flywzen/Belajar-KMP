package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.Status
import id.ac.itera.laporkampus.data.SumberLaporan
import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

enum class FilterStatus(val label: String) {
    SEMUA("Semua"),
    BARU("Menunggu"),
    DIPROSES("Diproses"),
    SELESAI("Selesai")
}

data class DaftarUiState(
    val status: Status<List<Laporan>> = Status.Loading,
    val kataKunci: String = "",
    val filter: FilterStatus = FilterStatus.SEMUA,
    val totalSemua: Int = 0,
    val totalBaru: Int = 0,
    val totalDiproses: Int = 0,
    val totalSelesai: Int = 0
)

class DaftarViewModel(sumber: SumberLaporan) : ViewModel() {
    private val kataKunciFlow = MutableStateFlow("")
    private val filterFlow = MutableStateFlow(FilterStatus.SEMUA)

    val uiState: StateFlow<DaftarUiState> = combine(
        sumber.semua(),
        kataKunciFlow,
        filterFlow
    ) { daftar, query, filter ->
        val tersaring = daftar.filter { item ->
            val cocokQuery = query.isBlank() ||
                item.judul.contains(query, ignoreCase = true) ||
                item.lokasi.contains(query, ignoreCase = true) ||
                item.kategori.contains(query, ignoreCase = true)
            val cocokFilter = when (filter) {
                FilterStatus.SEMUA -> true
                FilterStatus.BARU -> item.status is StatusLaporan.Baru
                FilterStatus.DIPROSES -> item.status is StatusLaporan.Diproses
                FilterStatus.SELESAI -> item.status is StatusLaporan.Selesai
            }
            cocokQuery && cocokFilter
        }
        DaftarUiState(
            status = Status.Success(tersaring),
            kataKunci = query,
            filter = filter,
            totalSemua = daftar.size,
            totalBaru = daftar.count { it.status is StatusLaporan.Baru },
            totalDiproses = daftar.count { it.status is StatusLaporan.Diproses },
            totalSelesai = daftar.count { it.status is StatusLaporan.Selesai }
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DaftarUiState())

    fun ubahKataKunci(baru: String) {
        kataKunciFlow.value = baru
    }

    fun pilihFilter(filter: FilterStatus) {
        filterFlow.value = filter
    }
}
