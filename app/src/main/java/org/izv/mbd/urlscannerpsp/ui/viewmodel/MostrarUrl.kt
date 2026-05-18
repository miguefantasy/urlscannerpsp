package org.izv.mbd.urlscannerpsp.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.izv.mbd.urlscannerpsp.ui.repository.Repository

class MostrarUrl : ViewModel() {
    private val repositorio = Repository()

    var urlContenidoDelEnlace by mutableStateOf("")
        private set
    var cargandoContenido by mutableStateOf(false)
        private set

    fun cargarPaginaWeb(url: String) {
        cargandoContenido = true
        viewModelScope.launch(context = Dispatchers.IO) {
            try {
                val resultado = repositorio.httpGet(url)
                withContext(Dispatchers.Main) {
                    urlContenidoDelEnlace = resultado
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    urlContenidoDelEnlace = "No se ha podido ver el contenido del enlace"
                }
            }
        }
    }
}