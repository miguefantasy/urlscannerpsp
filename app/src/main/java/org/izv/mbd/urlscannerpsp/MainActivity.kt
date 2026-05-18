package org.izv.aa.urlscanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.izv.mbd.urlscannerpsp.ui.compose.HomeScreen
import org.izv.mbd.urlscannerpsp.ui.theme.UrlScanerPSPTheme
import org.izv.mbd.urlscannerpsp.ui.viewmodel.MostrarUrl

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UrlScanerPSPTheme {
                HomeScreen(viewModel = MostrarUrl())
            }
        }
    }
}