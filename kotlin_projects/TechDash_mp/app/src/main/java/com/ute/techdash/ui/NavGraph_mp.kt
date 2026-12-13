package com.ute.techdash.ui



import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ute.techdash.ui.utils.ajustes.PantallaAjustes_mp
import com.ute.techdash.ui.hardware.DashboardHardware_mp
import com.ute.techdash.ui.hardware.gps.PantallaGPS_mp
import com.ute.techdash.ui.hardware.sensores.PantallaSensores_mp
import com.ute.techdash.ui.media.PantallaStreaming_mp
import com.ute.techdash.ui.tareas.PantallaTareas_mp
import com.ute.techdash.ui.notificaciones.PantallaConfigFCM_mp
import com.ute.techdash.ui.notificaciones.PantallaNotificacionesLocales_mp

@Composable
fun TechDashNavGraph_mp() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "dashboard") {
        composable("dashboard") { PantallaDashboard_mp(navController) }
        composable("gps")       { PantallaGPS_mp() }
        composable("sensores")  { PantallaSensores_mp() }
        composable("hardware")  { DashboardHardware_mp() }
        composable("ajustes")   { PantallaAjustes_mp() }
        composable("tareas")    { PantallaTareas_mp() }    // ← nuevo (p19)
        composable("notificaciones") { PantallaNotificacionesLocales_mp() }
        composable("config_fcm")     { PantallaConfigFCM_mp() }
        composable("streaming") { PantallaStreaming_mp() }
    }
}