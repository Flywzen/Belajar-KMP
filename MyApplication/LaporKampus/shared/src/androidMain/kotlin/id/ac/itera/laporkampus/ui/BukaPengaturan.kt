package id.ac.itera.laporkampus.ui

import android.content.Intent
import android.net.Uri
import android.provider.Settings
import androidx.compose.material3.TextButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

@Composable
fun BukaPengaturan() {
    val context = LocalContext.current
    TextButton(onClick = {
        val intent = Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.fromParts("package", context.packageName, null)
        )
        context.startActivity(intent)
    }) {
        Text("Buka Pengaturan")
    }
}
