package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.SumberLaporan
import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed class DetailUiState {
    data object Loading : DetailUiState()
    data class Ditemukan(val laporan: Laporan) : DetailUiState()
    data object TidakAda : DetailUiState()
}

class DetailViewModel(id: Int, sumber: SumberLaporan) : ViewModel() {
    val uiState: StateFlow<DetailUiState> = sumber.byId(id)
        .map { if (it != null) DetailUiState.Ditemukan(it) else DetailUiState.TidakAda }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DetailUiState.Loading)
}
