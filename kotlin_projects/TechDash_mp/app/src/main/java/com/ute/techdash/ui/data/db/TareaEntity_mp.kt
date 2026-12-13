package com.ute.techdash.ui.data.db

// 📁 Nuevo archivo → data/db/TareaEntity_mp.kt
// ──────────────────────────────────────────────────────────────────
// Define las tablas de la base de datos Room.
// @Entity "tareas" con prioridad (1=baja, 2=media, 3=alta) y etiqueta.
// TareaConEtiqueta_mp es una proyección de JOIN — no es una tabla.
// ──────────────────────────────────────────────────────────────────

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Relation

// Tabla: tareas
@Entity(tableName = "tareas")
data class TareaEntity_mp(
    @PrimaryKey(autoGenerate = true)
    val id:          Int     = 0,
    val titulo:      String,
    val descripcion: String  = "",
    val completada:  Boolean = false,
    val prioridad:   Int     = 1,        // 1=baja, 2=media, 3=alta
    val creadaEn:    Long    = System.currentTimeMillis(),
    val etiqueta:    String  = ""
)

// Tabla: etiquetas
@Entity(tableName = "etiquetas")
data class EtiquetaEntity_mp(
    @PrimaryKey(autoGenerate = true)
    val id:     Int    = 0,
    val nombre: String,
    val color:  String = "#1976D2"
)

// Relación: tarea con su etiqueta (join)
data class TareaConEtiqueta_mp(
    @Embedded val tarea:     TareaEntity_mp,
    @Relation(
        parentColumn = "etiqueta",
        entityColumn = "nombre"
    )
    val etiquetaObj: EtiquetaEntity_mp?
)