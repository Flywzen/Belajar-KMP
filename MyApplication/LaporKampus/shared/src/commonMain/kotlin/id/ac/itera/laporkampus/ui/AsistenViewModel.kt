package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.ai.SaranLaporan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AsistenUiState(
    val isi: String = "",
    val sedangLoading: Boolean = false,
    val saran: SaranLaporan? = null,
    val error: String? = null
)

class AsistenViewModel(
    private val asisten: AsistenLaporan
) : ViewModel() {
    private val _uiState = MutableStateFlow(AsistenUiState())
    val uiState: StateFlow<AsistenUiState> = _uiState.asStateFlow()

    fun ubahIsi(teks: String) {
        _uiState.update { it.copy(isi = teks, error = null) }
    }

    fun analisis() {
        val teks = _uiState.value.isi.trim()
        if (teks.isBlank()) {
            _uiState.update { it.copy(error = "Tuliskan keluhan fasilitas terlebih dahulu") }
            return
        }
        viewModelScope.launch {
            _uiState.update { it.copy(sedangLoading = true, error = null) }
            asisten.sarankan(teks).fold(
                onSuccess = { hasil ->
                    _uiState.update { it.copy(sedangLoading = false, saran = hasil) }
                },
                onFailure = { e ->
                    _uiState.update {
                        it.copy(
                            sedangLoading = false,
                            error = e.message ?: "Gagal menganalisis keluhan"
                        )
                    }
                }
            )
        }
    }
}
