package com.itera.pam.p3.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SapaanPelapor(nama: String) {
    Text(
        text = "Halo, $nama!",
        color = Color(0xFF1E88E5),
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun TombolAksi(
    onKirim: () -> Unit,
    onSimpanDraf: () -> Unit,
    onBatal: () -> Unit
) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = onKirim) {
            Text("Kirim")
        }
        OutlinedButton(onClick = onSimpanDraf) {
            Text("Draf")
        }
        TextButton(onClick = onBatal) {
            Text("Batal")
        }
    }
}

@Composable
fun LayarDaftar(daftar: List<String> = listOf("Laporan 1", "Laporan 2", "Laporan 3")) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        daftar.forEach { item ->
            Text(text = item)
        }
    }
}

@Composable
fun KartuLaporan(ringkas: String, onKlik: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onKlik() }
    ) {
        Text(
            text = ringkas,
            modifier = Modifier.padding(16.dp)
        )
    }
}
