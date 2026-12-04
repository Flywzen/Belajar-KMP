package id.ac.itera.laporkampus

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.ai.buatClientGemini
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.PenyimpanDrafDb
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.nav.RuteAsisten
import id.ac.itera.laporkampus.nav.RuteBeranda
import id.ac.itera.laporkampus.nav.RuteDetail
import id.ac.itera.laporkampus.nav.RuteForm
import id.ac.itera.laporkampus.nav.RuteProfil
import id.ac.itera.laporkampus.nav.TAB
import id.ac.itera.laporkampus.nav.pindahTab
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanScreen
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.ui.LayarAsisten
import id.ac.itera.laporkampus.ui.LayarDaftar
import id.ac.itera.laporkampus.ui.LayarDetail
import id.ac.itera.laporkampus.ui.LayarProfil
import id.ac.itera.laporkampus.ui.ProfilViewModel
import id.ac.itera.laporkampus.ui.theme.KyotoDuskPalette
import id.ac.itera.laporkampus.ui.theme.KyotoDuskTheme

@Composable
fun App(
    driverFactory: DriverFactory,
    slotFoto: @Composable () -> Unit = {},
    kunciGemini: String = ""
) {
    val profilVm = viewModel { ProfilViewModel() }
    val profilState by profilVm.uiState.collectAsState()

    KyotoDuskTheme(darkTheme = profilState.darkMode) {
        LaporKampusApp(
            driverFactory = driverFactory,
            profilVm = profilVm,
            slotFoto = slotFoto,
            kunciGemini = kunciGemini
        )
    }
}

@Composable
fun LaporKampusApp(
    driverFactory: DriverFactory,
    profilVm: ProfilViewModel,
    slotFoto: @Composable () -> Unit = {},
    kunciGemini: String = ""
) {
    val db = remember { LaporKampusDb(driverFactory.createDriver()) }
    val sumber = remember { SumberLaporanOffline(db) }
    val nav = rememberNavController()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                val entry by nav.currentBackStackEntryAsState()
                TAB.forEach { tab ->
                    NavigationBarItem(
                        selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                        onClick = { pindahTab(nav, tab.rute) },
                        icon = { Icon(tab.ikon, contentDescription = tab.label) },
                        label = { Text(tab.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = KyotoDuskPalette.SunsetOrange,
                            selectedTextColor = KyotoDuskPalette.SunsetOrange,
                            indicatorColor = KyotoDuskPalette.SunsetOrange.copy(alpha = 0.16f)
                        )
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = RuteBeranda,
            modifier = Modifier.padding(padding).consumeWindowInsets(padding)
        ) {
            composable<RuteBeranda> {
                LayarDaftar(
                    bukaDetail = { id -> nav.navigate(RuteDetail(id)) },
                    bukaForm = { nav.navigate(RuteForm) },
                    vm = viewModel { DaftarViewModel(sumber) }
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = viewModel(key = "detail-$id") { DetailViewModel(id, sumber) }
                val state by vm.uiState.collectAsState()
                LayarDetail(state = state, kembali = { nav.popBackStack() })
            }
            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = { nav.popBackStack() },
                    vm = viewModel {
                        FormLaporanViewModel(
                            draf = PenyimpanDrafDb(db.drafQueries),
                            sumber = sumber
                        )
                    },
                    slotFoto = slotFoto
                )
            }
            composable<RuteAsisten> {
                LayarAsisten(
                    vm = viewModel { AsistenViewModel(AsistenGemini(buatClientGemini(), kunciGemini)) },
                    onPakai = { saran ->
                        val lokasi = if (saran.gedung == "Tidak disebut") "" else saran.gedung
                        val judul = saran.judulRingkas.ifBlank { "${saran.kategori} (${saran.urgensi})" }
                        db.drafQueries.simpanDraf(judul, lokasi, saran.kategori)
                        nav.navigate(RuteForm)
                    }
                )
            }
            composable<RuteProfil> {
                LayarProfil(vm = profilVm)
            }
        }
    }
}
