package com.ute.techdash.ui.tareas

// 📁 Nuevo archivo → ui/tareas/TareasViewModel_mp.kt  (incluye TareasUiState_mp, FiltroTareas_mp y TareasViewModel_mp)
// ──────────────────────────────────────────────────────────────────
// ViewModel de la lista de tareas. Combina filtro + búsqueda + contador
// en un único StateFlow<TareasUiState_mp> usando combine + flatMapLatest.
// La factory construye TareasRepository_mp a partir de AppDatabase_mp.
// ──────────────────────────────────────────────────────────────────


import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.ute.techdash.ui.data.db.AppDatabase_mp
import com.ute.techdash.ui.data.db.TareaEntity_mp
import com.ute.techdash.ui.data.db.TareasRepository_mp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class TareasUiState_mp(
    val tareas:     List<TareaEntity_mp> = emptyList(),
    val pendientes: Int               = 0,
    val busqueda:   String            = "",
    val filtro:     FiltroTareas_mp      = FiltroTareas_mp.TODAS
)

enum class FiltroTareas_mp { TODAS, PENDIENTES, COMPLETADAS }

class TareasViewModel_mp(
    private val repositorio: TareasRepository_mp
) : ViewModel() {

    private val _filtro   = MutableStateFlow(FiltroTareas_mp.TODAS)
    private val _busqueda = MutableStateFlow("")

    // Combinar filtro + búsqueda en un solo Flow de estado
    val uiState: StateFlow<TareasUiState_mp> = combine(
        _filtro,
        _busqueda,
        repositorio.contadorPendientes
    ) { filtro, busqueda, pendientes ->
        Triple(filtro, busqueda, pendientes)
    }.flatMapLatest { (filtro, busqueda, pendientes) ->
        val flujoDatos = when {
            busqueda.isNotBlank() -> repositorio.buscar(busqueda)
            filtro == FiltroTareas_mp.PENDIENTES  ->
                repositorio.tareasPendientes
            filtro == FiltroTareas_mp.COMPLETADAS ->
                repositorio.todasLasTareas.map { it.filter { t -> t.completada } }
            else -> repositorio.todasLasTareas
        }
        flujoDatos.map { tareas ->
            TareasUiState_mp(
                tareas     = tareas,
                pendientes = pendientes,
                busqueda   = busqueda,
                filtro     = filtro
            )
        }
    }.stateIn(
        scope            = viewModelScope,
        started          = SharingStarted.WhileSubscribed(5_000),
        initialValue     = TareasUiState_mp()
    )

    fun setBusqueda(q: String)       { _busqueda.value = q }
    fun setFiltro(f: FiltroTareas_mp)   { _filtro.value   = f }

    fun agregar(titulo: String, descripcion: String = "", prioridad: Int = 1) {
        if (titulo.isBlank()) return
        viewModelScope.launch { repositorio.agregar(titulo, descripcion, prioridad) }
    }

    fun toggleCompletada(tarea: TareaEntity_mp) {
        viewModelScope.launch { repositorio.toggleCompletada(tarea) }
    }

    fun eliminar(tarea: TareaEntity_mp) {
        viewModelScope.launch { repositorio.eliminar(tarea) }
    }

    fun eliminarCompletadas() {
        viewModelScope.launch { repositorio.eliminarCompletadas() }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val db = AppDatabase_mp.getInstance(context)
                return TareasViewModel_mp(TareasRepository_mp(db.tareasDao())) as T
            }
        }
    }
}