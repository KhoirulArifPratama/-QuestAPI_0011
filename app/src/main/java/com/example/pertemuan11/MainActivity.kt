package com.example.pertemuan11

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.content.ContextCompat
import com.example.pertemuan11.ui.theme.MyDataSiswaTheme
import com.example.pertemuan11.uicontroller.route.DataSiswaApp

class MainActivity : ComponentActivity() {

    private val mintaIzinJaringanLokal = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {
        // Setelah izin diberikan/ditolak, HomeScreen akan memuat ulang saat activity resume.
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mintaIzinJaringanLokalJikaPerlu()
        enableEdgeToEdge()
        setContent {
            MyDataSiswaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    DataSiswaApp()
                }
            }
        }
    }

    /**
     * Android 16 (API 36) ke atas memblokir akses aplikasi ke alamat jaringan lokal
     * (termasuk 10.0.2.2) sampai izin ACCESS_LOCAL_NETWORK diberikan.
     */
    private fun mintaIzinJaringanLokalJikaPerlu() {
        if (Build.VERSION.SDK_INT >= 36 &&
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_LOCAL_NETWORK
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            mintaIzinJaringanLokal.launch(Manifest.permission.ACCESS_LOCAL_NETWORK)
        }
    }
}
