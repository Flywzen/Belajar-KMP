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
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.PenyimpanDraf
import id.ac.itera.laporkampus.di.dataModule
import id.ac.itera.laporkampus.di.uiModule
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
import org.koin.compose.KoinApplication
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun App(
    driverFactory: DriverFactory,
    slotFoto: @Composable () -> Unit = {},
    kunciGemini: String = ""
) {
    KoinApplication(application = {
        modules(dataModule(driverFactory, kunciGemini), uiModule)
    }) {
        val profilVm: ProfilViewModel = koinViewModel()
        val profilState by profilVm.uiState.collectAsState()

        KyotoDuskTheme(darkTheme = profilState.darkMode) {
            LaporKampusApp(
                profilVm = profilVm,
                slotFoto = slotFoto
            )
        }
    }
}

@Composable
fun LaporKampusApp(
    profilVm: ProfilViewModel,
    slotFoto: @Composable () -> Unit = {}
) {
    val penyimpanDraf: PenyimpanDraf = koinInject()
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
                    vm = koinViewModel<DaftarViewModel>()
                )
            }
            composable<RuteDetail> { entry ->
                val id = entry.toRoute<RuteDetail>().id
                val vm = koinViewModel<DetailViewModel>(
                    key = "detail-$id",
                    parameters = { parametersOf(id) }
                )
                val state by vm.uiState.collectAsState()
                LayarDetail(state = state, kembali = { nav.popBackStack() })
            }
            composable<RuteForm> {
                FormLaporanScreen(
                    selesai = { nav.popBackStack() },
                    vm = koinViewModel<FormLaporanViewModel>(),
                    slotFoto = slotFoto
                )
            }
            composable<RuteAsisten> {
                LayarAsisten(
                    vm = koinViewModel<AsistenViewModel>(),
                    onPakai = { saran ->
                        val lokasi = if (saran.gedung == "Tidak disebut") "" else saran.gedung
                        val judul = saran.judulRingkas.ifBlank { "${saran.kategori} (${saran.urgensi})" }
                        penyimpanDraf.simpan(judul, lokasi, saran.kategori)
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
