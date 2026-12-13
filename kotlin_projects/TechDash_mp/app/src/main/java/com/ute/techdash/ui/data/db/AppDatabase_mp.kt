package com.ute.techdash.ui.data.db

// 📁 Nuevo archivo → data/db/AppDatabase_mp.kt
// ──────────────────────────────────────────────────────────────────
// Punto de entrada único a la base de datos SQLite via Room.
// Singleton con @Volatile para seguridad en hilos concurrentes.
// fallbackToDestructiveMigration() → durante desarrollo borra y recrea la BD.
// ──────────────────────────────────────────────────────────────────

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities  = [TareaEntity_mp::class, EtiquetaEntity_mp::class],
    version   = 1,
    exportSchema = false
)
abstract class AppDatabase_mp : RoomDatabase() {
    abstract fun tareasDao(): TareasDao_mp

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase_mp? = null

        fun getInstance(context: Context): AppDatabase_mp {
            return INSTANCE ?: synchronized(this) {
                val db = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase_mp::class.java,
                    "app_database"
                )
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            // Datos iniciales (seed)
                        }
                    })
                    // Manejo de migraciones
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
                db
            }
        }
    }
}