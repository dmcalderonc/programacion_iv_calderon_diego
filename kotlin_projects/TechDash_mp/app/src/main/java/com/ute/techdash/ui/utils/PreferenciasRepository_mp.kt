package com.ute.techdash.ui.utils

// 📁 Nuevo archivo → utils/PreferenciasRepository_mp.kt
// ──────────────────────────────────────────────────────────────────
// Capa de acceso a DataStore Preferences.
// Cada preferencia (modoOscuro, nombre, fuente) se expone como Flow<T>
// para que la UI reaccione automáticamente a los cambios.
// Las escrituras usan dataStore_mp.edit { } — son suspend y transaccionales.
// ──────────────────────────────────────────────────────────────────


import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map

// Extensión de Context — crea una sola instancia del DataStore
val Context.dataStore_mp: DataStore<Preferences> by preferencesDataStore(name = "preferencias_app")

// Claves tipadas para cada preferencia
object PreferenciasKeys_mp {
    val MODO_OSCURO      = booleanPreferencesKey("modo_oscuro")
    val NOMBRE_USUARIO   = stringPreferencesKey("nombre_usuario")
    val TAMANO_FUENTE    = intPreferencesKey("tamano_fuente")
    val PRIMERA_VEZ      = booleanPreferencesKey("primera_vez")
    val TOKEN_SESION     = stringPreferencesKey("token_sesion")
    val ULTIMA_BUSQUEDA  = stringPreferencesKey("ultima_busqueda")
}

class PreferenciasRepository_mp(private val context: Context) {

    // ── Lectura ──────────────────────────────────────────────────────

    val modoOscuro: Flow<Boolean> = context.dataStore_mp.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[PreferenciasKeys_mp.MODO_OSCURO] ?: false }

    val nombreUsuario: Flow<String> = context.dataStore_mp.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[PreferenciasKeys_mp.NOMBRE_USUARIO] ?: "" }

    val tamanioFuente: Flow<Int> = context.dataStore_mp.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[PreferenciasKeys_mp.TAMANO_FUENTE] ?: 16 }

    val esPrimeraVez: Flow<Boolean> = context.dataStore_mp.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[PreferenciasKeys_mp.PRIMERA_VEZ] ?: true }

    val tokenSesion: Flow<String?> = context.dataStore_mp.data
        .catch { emit(emptyPreferences()) }
        .map { prefs -> prefs[PreferenciasKeys_mp.TOKEN_SESION] }

    // ── Escritura ────────────────────────────────────────────────────

    suspend fun setModoOscuro(activo: Boolean) {
        context.dataStore_mp.edit { prefs ->
            prefs[PreferenciasKeys_mp.MODO_OSCURO] = activo
        }
    }

    suspend fun setNombreUsuario(nombre: String) {
        context.dataStore_mp.edit { prefs ->
            prefs[PreferenciasKeys_mp.NOMBRE_USUARIO] = nombre
        }
    }

    suspend fun setTamanioFuente(tamano: Int) {
        context.dataStore_mp.edit { prefs ->
            prefs[PreferenciasKeys_mp.TAMANO_FUENTE] = tamano.coerceIn(12, 24)
        }
    }

    suspend fun marcarPrimeraVezCompletada() {
        context.dataStore_mp.edit { prefs ->
            prefs[PreferenciasKeys_mp.PRIMERA_VEZ] = false
        }
    }

    suspend fun guardarToken(token: String) {
        context.dataStore_mp.edit { prefs ->
            prefs[PreferenciasKeys_mp.TOKEN_SESION] = token
        }
    }

    suspend fun cerrarSesion() {
        context.dataStore_mp.edit { prefs ->
            prefs.remove(PreferenciasKeys_mp.TOKEN_SESION)
            prefs.remove(PreferenciasKeys_mp.NOMBRE_USUARIO)
        }
    }

    // Limpiar todas las preferencias
    suspend fun limpiarTodo() {
        context.dataStore_mp.edit { it.clear() }
    }
}