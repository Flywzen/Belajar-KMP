package id.ac.itera.pam.rafly.p5

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import id.ac.itera.pam.rafly.p5.theme.KyotoColors
import id.ac.itera.pam.rafly.p5.theme.KyotoDuskTheme
import kotlinx.serialization.Serializable

@Serializable data object RouteHome
@Serializable data object RouteExplore
@Serializable data object RouteProfile
@Serializable data class RouteDetail(val itemId: Int, val judul: String)

data class MateriKmp(val id: Int, val judul: String, val ringkasan: String)

private val daftarMateri = listOf(
    MateriKmp(1, "NavHost & NavController", "Mengelola perpindahan layar deklaratif di Compose Multiplatform."),
    MateriKmp(2, "Type-Safe Route Arguments", "Mengirim parameter antar layar menggunakan @Serializable data class."),
    MateriKmp(3, "Bottom Navigation State", "Mempertahankan state tiap tab memakai popUpTo(saveState = true) dan restoreState = true.")
)

@Composable
fun App() = KyotoDuskTheme {
    val nav = rememberNavController()
    val tabs = listOf(
        Triple(RouteHome, "Beranda", Icons.Default.Home),
        Triple(RouteExplore, "Eksplorasi", Icons.Default.Search),
        Triple(RouteProfile, "Profil", Icons.Default.Person)
    )

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                val entry by nav.currentBackStackEntryAsState()
                tabs.forEach { (rute, label, ikon) ->
                    NavigationBarItem(
                        selected = entry?.destination?.hasRoute(rute::class) == true,
                        onClick = {
                            nav.navigate(rute) {
                                popUpTo(nav.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(ikon, contentDescription = label) },
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { padding ->
        NavHost(navController = nav, startDestination = RouteHome, modifier = Modifier.padding(padding)) {
            composable<RouteHome> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Text("Pertemuan 5 · Navigasi Antar Layar", style = MaterialTheme.typography.titleLarge, color = KyotoColors.WarmPeach)
                        Text("Muhammad Rafly Yahya Ramadhan (123140148)", style = MaterialTheme.typography.bodySmall, color = KyotoColors.MistySlate)
                    }
                    items(daftarMateri) { item ->
                        Card(
                            modifier = Modifier.fillMaxWidth().clickable {
                                nav.navigate(RouteDetail(item.id, item.judul))
                            },
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(item.judul, style = MaterialTheme.typography.titleMedium)
                                Text(item.ringkasan, style = MaterialTheme.typography.bodyMedium, color = KyotoColors.MistySlate)
                            }
                        }
                    }
                }
            }
            composable<RouteExplore> {
                var query by remember { mutableStateOf("") }
                Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Eksplorasi Topik", style = MaterialTheme.typography.titleLarge)
                    OutlinedTextField(value = query, onValueChange = { query = it }, label = { Text("Cari topik navigasi") }, modifier = Modifier.fillMaxWidth())
                    daftarMateri.filter { it.judul.contains(query, ignoreCase = true) }.forEach { item ->
                        ListItem(
                            headlineContent = { Text(item.judul) },
                            supportingContent = { Text(item.ringkasan) },
                            modifier = Modifier.clickable { nav.navigate(RouteDetail(item.id, item.judul)) }
                        )
                    }
                }
            }
            composable<RouteProfile> {
                Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Profil Mahasiswa", style = MaterialTheme.typography.titleLarge, color = KyotoColors.WarmPeach)
                    Text("Nama: Muhammad Rafly Yahya Ramadhan")
                    Text("NIM: 123140148")
                    Text("Prodi: Teknik Informatika ITERA")
                }
            }
            composable<RouteDetail> { entry ->
                val args = entry.toRoute<RouteDetail>()
                val materi = daftarMateri.find { it.id == args.itemId }
                Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                    Text("Detail Materi #${args.itemId}", color = KyotoColors.SunsetOrange)
                    Text(args.judul, style = MaterialTheme.typography.headlineSmall)
                    Text(materi?.ringkasan ?: "", style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}
