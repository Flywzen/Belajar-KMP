package id.ac.itera.pam.rafly.p6

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import id.ac.itera.pam.rafly.p6.theme.KyotoColors
import id.ac.itera.pam.rafly.p6.theme.KyotoDuskTheme
import kotlinx.coroutines.launch

@Composable
fun App() = KyotoDuskTheme {
    val repo = remember { UserRepository(UserRepository.buatClient()) }
    val scope = rememberCoroutineScope()
    var uiState by remember { mutableStateOf<UsersUiState>(UsersUiState.Loading) }

    fun muat() {
        scope.launch {
            uiState = UsersUiState.Loading
            uiState = repo.ambilUsers().fold(
                onSuccess = { UsersUiState.Success(it) },
                onFailure = { UsersUiState.Error(pesanUntuk(it)) }
            )
        }
    }

    LaunchedEffect(Unit) { muat() }

    Scaffold { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("Pertemuan 6 · Ktor REST API", style = MaterialTheme.typography.titleLarge, color = KyotoColors.WarmPeach)
                    Text("Muhammad Rafly Yahya Ramadhan · 123140148", style = MaterialTheme.typography.labelMedium, color = KyotoColors.MistySlate)
                }
                Button(onClick = ::muat) { Text("Muat Ulang") }
            }
            when (val state = uiState) {
                is UsersUiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
                is UsersUiState.Error -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Error: ${state.pesan}", color = MaterialTheme.colorScheme.error)
                    OutlinedButton(onClick = ::muat) { Text("Coba Lagi") }
                }
                is UsersUiState.Success -> LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(state.users, key = { it.id }) { u ->
                        Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) {
                            Column(Modifier.padding(14.dp)) {
                                Text(u.name, style = MaterialTheme.typography.titleMedium)
                                Text("@${u.username} · ${u.email}", color = KyotoColors.MistySlate)
                            }
                        }
                    }
                }
            }
        }
    }
}
