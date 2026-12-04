package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ProfilUiState(
    val nama: String = "Muhammad Rafly Yahya Ramadhan",
    val nim: String = "123140148",
    val prodi: String = "Teknik Informatika · ITERA",
    val email: String = "muhammad.123140148@student.itera.ac.id",
    val darkMode: Boolean = true
)

class ProfilViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProfilUiState())
    val uiState: StateFlow<ProfilUiState> = _uiState.asStateFlow()

    fun toggleDarkMode(aktif: Boolean) {
        _uiState.update { it.copy(darkMode = aktif) }
    }
}
