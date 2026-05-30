package com.example.agua.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.agua.presentation.Screens.ActividadFisicaScreen
import com.example.agua.presentation.Screens.AutosDeportivosScreen
import com.example.agua.presentation.Screens.ConsumoAguaScreen
import com.example.agua.presentation.menu.MenuScreen

@Composable

fun AppNavGraph(){
    //Crear un objeto para el control de navegación
    val navController = rememberNavController()

    //Contenedor encargado del cambio de pantallas
    NavHost(navController = navController,
        startDestination = "menu"){
        composable("agua"){ ConsumoAguaScreen(navController) }
        composable("actividad"){ ActividadFisicaScreen( navController) }
        composable("autos"){ AutosDeportivosScreen(navController) }
        composable("menu"){
            DrawerScaffold(navController) {
                MenuScreen(navController)
            }
        }
        composable("permissions"){
            DrawerScaffold(navController) {
                //GalleryPermissionsScreen()
            }
        }
    }

}
