package id.ac.itera.laporkampus.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.itera.laporkampus.data.PenyimpanDraf
import id.ac.itera.laporkampus.data.SumberLaporan
import id.ac.itera.laporkampus.platform.Pemberitahu
import id.ac.itera.laporkampus.platform.PemberitahuKonsol
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FormLaporanUiState(
    val judul: String = "",
    val lokasi: String = "",
    val kategori: String = "Fasilitas",
    val deskripsi: String = "",
    val errorJudul: String? = null,
    val errorLokasi: String? = null,
    val errorKirim: String? = null,
    val sedangKirim: Boolean = false,
    val sudahTerkirim: Boolean = false,
    val adaDraf: Boolean = false
) {
    val bisaKirim: Boolean
        get() = judul.isNotBlank() && lokasi.isNotBlank() && !sedangKirim
}

class FormLaporanViewModel(
    private val draf: PenyimpanDraf? = null,
    private val sumber: SumberLaporan? = null,
    private val pemberitahu: Pemberitahu = PemberitahuKonsol()
) : ViewModel() {

    private val _uiState = MutableStateFlow(FormLaporanUiState())
    val uiState: StateFlow<FormLaporanUiState> = _uiState.asStateFlow()

    init {
        draf?.ambil()?.let { tersimpan ->
            _uiState.update {
                it.copy(
                    judul = tersimpan.judul,
                    lokasi = tersimpan.lokasi,
                    kategori = tersimpan.kategori,
                    adaDraf = tersimpan.judul.isNotBlank() || tersimpan.lokasi.isNotBlank()
                )
            }
        }
    }

    fun ubahJudul(nilai: String) {
        _uiState.update {
            it.copy(
                judul = nilai,
                errorJudul = if (nilai.isBlank()) "Judul laporan tidak boleh kosong" else null
            )
        }
        simpanDrafSementara()
    }

    fun ubahLokasi(nilai: String) {
        _uiState.update {
            it.copy(
                lokasi = nilai,
                errorLokasi = if (nilai.isBlank()) "Lokasi gedung/ruangan wajib diisi" else null
            )
        }
        simpanDrafSementara()
    }

    fun pilihKategori(kategori: String) {
        _uiState.update { it.copy(kategori = kategori) }
        simpanDrafSementara()
    }

    fun ubahDeskripsi(nilai: String) {
        _uiState.update { it.copy(deskripsi = nilai) }
    }

    private fun simpanDrafSementara() {
        val st = _uiState.value
        draf?.simpan(st.judul, st.lokasi, st.kategori)
    }

    fun kosongkan() {
        draf?.hapus()
        _uiState.value = FormLaporanUiState()
    }

    fun kirim(onSukses: () -> Unit = {}) {
        val st = _uiState.value
        val errJudul = if (st.judul.isBlank()) "Judul laporan tidak boleh kosong" else null
        val errLokasi = if (st.lokasi.isBlank()) "Lokasi gedung/ruangan wajib diisi" else null
        if (errJudul != null || errLokasi != null) {
            _uiState.update { it.copy(errorJudul = errJudul, errorLokasi = errLokasi) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(sedangKirim = true, errorKirim = null) }
            try {
                sumber?.tambah(st.judul, st.lokasi, st.kategori, st.deskripsi)
                draf?.hapus()
                pemberitahu.beriTahu("Laporan '${st.judul}' berhasil dikirim")
                _uiState.update {
                    it.copy(sedangKirim = false, sudahTerkirim = true, adaDraf = false)
                }
                onSukses()
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        sedangKirim = false,
                        errorKirim = e.message ?: "Gagal mengirim laporan"
                    )
                }
            }
        }
    }
}
