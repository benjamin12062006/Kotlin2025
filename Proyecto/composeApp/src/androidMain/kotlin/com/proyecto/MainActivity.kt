package com.proyecto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        // Hacer que el contenido se extienda detrás de las barras del sistema
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            val configDevice = createCrossConfigDevice()
            App(configDevice)
        }
    }
}

@Composable
fun createCrossConfigDevice(): CrossConfigDevice {
    val context = LocalContext.current
    return CrossConfigDevice(context)
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}
