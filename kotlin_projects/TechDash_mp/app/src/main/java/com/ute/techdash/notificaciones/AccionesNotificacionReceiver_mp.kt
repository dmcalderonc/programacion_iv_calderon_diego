package com.ute.techdash.notificaciones

// 📁 Nuevo archivo → notificaciones/AccionesNotificacionReceiver_mp.kt
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

// Recibe las acciones de los botones de notificación
class AccionesNotificacionReceiver_mp : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val tareaId = intent.getIntExtra("tarea_id", -1)
        val notifId = intent.getIntExtra("notif_id", -1)

        when (intent.action) {
            "COMPLETAR_TAREA" -> {
                // Aquí actualizarías la BD con Room
                println("Venta $tareaId marcada como completada desde notificación")
                NotificacionesHelper_mp.cancelar(context, notifId)
            }
            "ELIMINAR_TAREA"  -> {
                println("Venta $tareaId eliminada desde notificación")
                NotificacionesHelper_mp.cancelar(context, notifId)
            }
        }
    }
}