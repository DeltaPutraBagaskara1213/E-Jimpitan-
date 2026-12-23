package com.delta_putra.e_jimpitan

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.firestore.FirebaseFirestore
import java.text.NumberFormat
import java.util.Locale

private val icons: Any
private val icons: Any

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AplikasiEJimpitan()
            }
        }
    }
}

@Composable
fun AplikasiEJimpitan() {
    var tabTerpilih by remember { mutableIntStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.Home, contentDescription = "Beranda") },
                    label = { Text("Beranda") },
                    selected = tabTerpilih == 0,
                    onClick = { tabTerpilih = 0 }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.QrCodeScanner, contentDescription = "Pindai QR") },
                    label = { Text("Pindai QR") },
                    selected = tabTerpilih == 1,
                    onClick = { tabTerpilih = 1 }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Filled.List, contentDescription = "Riwayat") },
                    label = { Text("Riwayat") },
                    selected = tabTerpilih == 2,
                    onClick = { tabTerpilih = 2 }
                )
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (tabTerpilih) {
                0 -> LayarBeranda()
                1 -> LayarPindai()
                2 -> LayarRiwayat()
            }
        }
    }
}

@Composable
fun LayarBeranda() {
    var totalKas by remember { mutableIntStateOf(0) }
    val db = FirebaseFirestore.getInstance()

    // Fungsi ini akan terus memantau database Firestore secara Real-Time
    LaunchedEffect(Unit) {
        db.collection("kas_rt").document("total")
            .addSnapshotListener { snapshot, _ ->
                if (snapshot != null && snapshot.exists()) {
                    totalKas = snapshot.getLong("jumlah")?.toInt() ?: 0
                } else {
                    // Jika belum ada data di database, buat data awal 0
                    db.collection("kas_rt").document("total").set(mapOf("jumlah" to 0))
                }
            }
    }

    // Mengubah format angka menjadi Rupiah (contoh: 2000 jadi Rp 2.000)
    val formatRupiah = NumberFormat.getCurrencyInstance(Locale("id", "ID")).apply {
        maximumFractionDigits = 0
    }.format(totalKas)

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Total Kas Jimpitan RT", fontSize = 20.sp)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = formatRupiah,
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF4CAF50)
        )
    }
}

@Composable
fun LayarPindai() {
    val db = FirebaseFirestore.getInstance()
    var statusLoading by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Nantinya Kamera QR akan muncul di sini", fontSize = 16.sp)
            Spacer(modifier = Modifier.height(16.dp))

            // Tombol untuk menyimulasikan jimpitan masuk
            Button(
                onClick = {
                    statusLoading = true
                    // Ambil saldo terakhir, lalu tambah 2.000
                    db.collection("kas_rt").document("total").get().addOnSuccessListener { doc ->
                        val saldoSekarang = doc.getLong("jumlah") ?: 0
                        db.collection("kas_rt").document("total")
                            .update("jumlah", saldoSekarang + 2000)
                            .addOnCompleteListener { statusLoading = false }
                    }
                },
                enabled = !statusLoading
            ) {
                Text(if (statusLoading) "Menyimpan..." else "Simulasi: Tambah Rp 2.000")
            }
        }
    }
}

@Composable
fun LayarRiwayat() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("Daftar Riwayat Kas akan muncul di sini", fontSize = 18.sp)
    }
}