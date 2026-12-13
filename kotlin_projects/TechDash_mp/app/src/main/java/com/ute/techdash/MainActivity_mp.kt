package com.ute.techdash

import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ute.techdash.notificaciones.SolicitarPermisoNotificaciones_mp
import com.ute.techdash.ui.TechDashNavGraph_mp
import com.ute.techdash.ui.hardware.DashboardHardware_mp
import com.ute.techdash.ui.hardware.PantallaMenu_mp
import com.ute.techdash.ui.hardware.gps.PantallaGPS_mp
import com.ute.techdash.ui.hardware.sensores.PantallaSensores_mp
import com.ute.techdash.ui.multimedia.PantallaCamara_mp
import com.ute.techdash.ui.multimedia.PantallaMultimedia_mp
import com.ute.techdash.ui.multimedia.SelectorGaleria_mp
import com.ute.techdash.ui.multimedia.VisorImagen_mp
import com.ute.techdash.ui.permisos.PantallaConPermiso_mp
import com.ute.techdash.ui.permisos.PantallaPermisos_mp
import com.ute.techdash.ui.permisos.SolicitarPermisosMultiples_mp
import com.ute.techdash.ui.theme.TechDashTheme_mp

class MainActivity_mp : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechDashTheme_mp {
                //PantallaConPermiso_mp()
                //SolicitarPermisosMultiples_mp()
                /*PantallaPermisos_mp(
                  onTodosConcedidos = { /* en páginas siguientes aquí irá navController.navigate("dashboard") */ }
                )*/

                /*PantallaCamara_mp(
                    onFotoTomada = { uri -> Log.d("TechDashMotos", "Foto guardada: $uri") },
                    onCerrar     = {}
                )*/

                /*var uriActual by remember { mutableStateOf<Uri?>(null) }
                Column {
                    SelectorGaleria_mp(onImagenSeleccionada = { uriActual = it })
                    uriActual?.let { VisorImagen_mp(uri = it) }
                }*/
                //PantallaMultimedia_mp()
                //PantallaGPS_mp()
                //PantallaSensores_mp()
                /*val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "menu") {
                    composable("menu")      { PantallaMenu_mp(navController) }
                    composable("gps")       { PantallaGPS_mp() }
                    composable("sensores")  { PantallaSensores_mp() }
                    composable("dashboard") { DashboardHardware_mp() }}*/
                TechDashNavGraph_mp()
                /*SolicitarPermisoNotificaciones_mp(
                    onResultado = { /* opcional: manejar si concedió o denegó POST_NOTIFICATIONS */ }
                )*/
            }
        }
    }
}