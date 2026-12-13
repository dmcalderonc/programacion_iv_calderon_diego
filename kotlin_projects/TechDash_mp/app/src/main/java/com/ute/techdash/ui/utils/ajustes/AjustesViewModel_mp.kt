package com.ute.techdash.ui.utils.ajustes

// 📁 Nuevo archivo → ui/ajustes/AjustesViewModel_mp.kt
// ──────────────────────────────────────────────────────────────────
// ViewModel de la pantalla de Ajustes.
// Expone los Flows del repositorio y lanza coroutines para las escrituras.
// La factory recibe Context para construir PreferenciasRepository_mp.
// ──────────────────────────────────────────────────────────────────


import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.ute.techdash.ui.utils.PreferenciasRepository_mp
import kotlinx.coroutines.launch

class AjustesViewModel_mp(
    private val repositorio: PreferenciasRepository_mp
) : ViewModel() {

    val modoOscuro    by lazy { repositorio.modoOscuro }
    val nombreUsuario by lazy { repositorio.nombreUsuario }
    val tamanioFuente by lazy { repositorio.tamanioFuente }

    fun toggleModoOscuro(activo: Boolean) {
        viewModelScope.launch { repositorio.setModoOscuro(activo) }
    }

    fun actualizarNombre(nombre: String) {
        viewModelScope.launch { repositorio.setNombreUsuario(nombre) }
    }

    fun actualizarFuente(tamano: Int) {
        viewModelScope.launch { repositorio.setTamanioFuente(tamano) }
    }

    fun cerrarSesion() {
        viewModelScope.launch { repositorio.cerrarSesion() }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T =
                AjustesViewModel_mp(PreferenciasRepository_mp(context)) as T
        }
    }
}