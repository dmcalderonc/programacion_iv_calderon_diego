package com.ute.techdash.ui.data.db

// 📁 Nuevo archivo → data/db/TareasDao_mp.kt
// ──────────────────────────────────────────────────────────────────
// Interfaz DAO con todas las consultas SQL de la tabla "tareas".
// Las funciones que retornan Flow se actualizan solas al cambiar los datos.
// Las funciones suspend son operaciones puntuales (insertar, actualizar, etc.).
// ──────────────────────────────────────────────────────────────────

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TareasDao_mp {

    // Flow — la UI se actualiza sola cuando cambian los datos
    @Query("SELECT * FROM tareas ORDER BY prioridad DESC, creadaEn DESC")
    fun obtenerTodas(): Flow<List<TareaEntity_mp>>

    @Query("SELECT * FROM tareas WHERE completada = :completada ORDER BY prioridad DESC")
    fun obtenerPorEstado(completada: Boolean): Flow<List<TareaEntity_mp>>

    @Query("SELECT * FROM tareas WHERE titulo LIKE '%' || :busqueda || '%'")
    fun buscar(busqueda: String): Flow<List<TareaEntity_mp>>

    @Query("SELECT COUNT(*) FROM tareas WHERE completada = 0")
    fun contarPendientes(): Flow<Int>

    // Suspend — operación puntual
    @Query("SELECT * FROM tareas WHERE id = :id")
    suspend fun obtenerPorId(id: Int): TareaEntity_mp?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertar(tarea: TareaEntity_mp): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodas(tareas: List<TareaEntity_mp>)

    @Update
    suspend fun actualizar(tarea: TareaEntity_mp)

    @Query("UPDATE tareas SET completada = :completada WHERE id = :id")
    suspend fun toggleCompletada(id: Int, completada: Boolean)

    @Delete
    suspend fun eliminar(tarea: TareaEntity_mp)

    @Query("DELETE FROM tareas WHERE completada = 1")
    suspend fun eliminarCompletadas()

    @Query("DELETE FROM tareas")
    suspend fun eliminarTodas()
}