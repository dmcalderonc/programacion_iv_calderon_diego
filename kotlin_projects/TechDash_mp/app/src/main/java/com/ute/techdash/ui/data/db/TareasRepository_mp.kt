package com.ute.techdash.ui.data.db

// 📁 Nuevo archivo → data/db/TareasRepository_mp.kt
// ──────────────────────────────────────────────────────────────────
// Capa intermedia entre el DAO y el ViewModel.
// Abstrae el origen de los datos — el ViewModel no conoce Room directamente.
// Expone Flows públicos y operaciones suspend para la UI.
// ──────────────────────────────────────────────────────────────────

import kotlinx.coroutines.flow.Flow

class TareasRepository_mp(private val dao: TareasDao_mp) {

    // Flows públicos
    val todasLasTareas: Flow<List<TareaEntity_mp>>  = dao.obtenerTodas()
    val tareasPendientes: Flow<List<TareaEntity_mp>> = dao.obtenerPorEstado(false)
    val contadorPendientes: Flow<Int>             = dao.contarPendientes()

    fun buscar(query: String): Flow<List<TareaEntity_mp>> = dao.buscar(query)

    // Operaciones suspendidas
    suspend fun agregar(titulo: String, descripcion: String = "", prioridad: Int = 1): Long =
        dao.insertar(TareaEntity_mp(titulo = titulo, descripcion = descripcion, prioridad = prioridad))

    suspend fun toggleCompletada(tarea: TareaEntity_mp) =
        dao.toggleCompletada(tarea.id, !tarea.completada)

    suspend fun actualizar(tarea: TareaEntity_mp) = dao.actualizar(tarea)

    suspend fun eliminar(tarea: TareaEntity_mp) = dao.eliminar(tarea)

    suspend fun eliminarCompletadas() = dao.eliminarCompletadas()
}