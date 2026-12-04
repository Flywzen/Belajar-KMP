package id.ac.itera.laporkampus.di

import id.ac.itera.laporkampus.ai.AsistenGemini
import id.ac.itera.laporkampus.ai.AsistenLaporan
import id.ac.itera.laporkampus.ai.buatClientGemini
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.PenyimpanDraf
import id.ac.itera.laporkampus.data.PenyimpanDrafDb
import id.ac.itera.laporkampus.data.SumberLaporan
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.platform.Pemberitahu
import id.ac.itera.laporkampus.platform.PemberitahuKonsol
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import id.ac.itera.laporkampus.ui.ProfilViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

fun dataModule(
    driverFactory: DriverFactory,
    kunciGemini: String = ""
): Module = module {
    single { LaporKampusDb(driverFactory.createDriver()) }
    single<SumberLaporan> { SumberLaporanOffline(get()) }
    single<PenyimpanDraf> { PenyimpanDrafDb(get<LaporKampusDb>().drafQueries) }
    single<Pemberitahu> { PemberitahuKonsol() }
    single<AsistenLaporan> { AsistenGemini(buatClientGemini(), kunciGemini) }
}

val uiModule: Module = module {
    viewModel { DaftarViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id, get()) }
    viewModel { FormLaporanViewModel(draf = get(), sumber = get(), pemberitahu = get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { ProfilViewModel() }
}
