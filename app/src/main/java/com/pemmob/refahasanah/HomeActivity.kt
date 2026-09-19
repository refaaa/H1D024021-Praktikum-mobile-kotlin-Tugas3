package com.pemmob.refahasanah

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pemmob.refahasanah.ui.screen.DaftarProductScreen
import com.pemmob.refahasanah.ui.theme.JualanTheme

class HomeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            JualanTheme {
                DaftarProductScreen()
            }
        }
    }
}