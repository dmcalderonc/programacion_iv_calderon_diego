package com.ute.techdash.notificaciones

// 📁 Nuevo archivo → notificaciones/CanalNotificacion_mp.kt
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build

// Identificadores de canales — constantes en un objeto
object CanalNotificacion_mp {
    const val GENERAL       = "canal_general"
    const val RECORDATORIOS = "canal_recordatorios"
    const val DESCARGAS     = "canal_descargas"
    const val ALERTAS       = "canal_alertas"
}

fun crearCanalesNotificacion_mp(context: Context) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

    val manager = context.getSystemService(
        Context.NOTIFICATION_SERVICE
    ) as NotificationManager

    val canales = listOf(
        NotificationChannel(
            CanalNotificacion_mp.GENERAL,
            "General",
            NotificationManager.IMPORTANCE_DEFAULT
        ).apply {
            description = "Notificaciones generales de TechDash Motos"
        },

        NotificationChannel(
            CanalNotificacion_mp.RECORDATORIOS,
            "Recordatorios",
            NotificationManager.IMPORTANCE_HIGH   // ← cabecera + sonido
        ).apply {
            description    = "Recordatorios de ventas pendientes"
            enableVibration(true)
        },

        NotificationChannel(
            CanalNotificacion_mp.DESCARGAS,
            "Descargas",
            NotificationManager.IMPORTANCE_LOW    // ← sin sonido
        ).apply {
            description = "Progreso de descargas"
        },

        NotificationChannel(
            CanalNotificacion_mp.ALERTAS,
            "Alertas urgentes",
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description    = "Alertas críticas del sistema"
            enableLights(true)
            lightColor     = android.graphics.Color.RED
            enableVibration(true)
        }
    )

    canales.forEach { manager.createNotificationChannel(it) }
}

// Llamar en Application.onCreate() o en MainActivity_mp.onCreate()
class MiApp_mp : android.app.Application() {
    override fun onCreate() {
        super.onCreate()
        crearCanalesNotificacion_mp(this)
    }
}