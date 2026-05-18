package org.izv.mbd.urlscannerpsp.ui.compose

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.izv.mbd.urlscannerpsp.ui.viewmodel.MostrarUrl

@Composable
fun HomeScreen(viewModel: MostrarUrl) {
    var url by remember { mutableStateOf("") }
    val contenidoUrl = viewModel.urlContenidoDelEnlace
    val cargarContenidoUrl = viewModel.cargandoContenido

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            text = "Introduce la url",
            style = MaterialTheme.typography.headlineMedium
        )
        OutlinedTextField(
            value = url,
            onValueChange = { url = it },
            label = { Text("url") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                if (url.isNotBlank()) {
                    viewModel.cargarPaginaWeb(url)
                }
            }
        ) {
            if (cargarContenidoUrl) {
                Text("Cargando contenido...")
            } else {
                Text("Pulsa para descargar el código fuente")
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        if (contenidoUrl.isNotEmpty()) {
            Text(contenidoUrl)
        }
    }
}