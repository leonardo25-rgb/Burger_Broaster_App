package com.example.burgerbroasterapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.burgerbroasterapp.presentation.screens.splash.SplashScreen
import com.example.burgerbroasterapp.presentation.screens.menu.MenuScreen
import com.example.burgerbroasterapp.presentation.screens.personalizar.PersonalizarScreen
import com.example.burgerbroasterapp.presentation.screens.pago.ConfirmarPagoScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = RutasNav.Splash.ruta
    ) {
        // 1. Pantalla Splash
        composable(RutasNav.Splash.ruta) {
            SplashScreen(
                onNavigateToMenu = {
                    navController.navigate(RutasNav.Menu.ruta) {
                        popUpTo(RutasNav.Splash.ruta) { inclusive = true }
                    }
                }
            )
        }

        // 2. Pantalla Menú (Inicio) - AQUÍ CAMBIA: recibe el productoId
        composable(RutasNav.Menu.ruta) {
            MenuScreen(
                onNavigateToPersonalizar = { productoId ->
                    navController.navigate("personalizar_screen/$productoId")
                },
                onNavigateToRoute = { ruta ->
                    navController.navigate(ruta) {
                        launchSingleTop = true
                    }
                }
            )
        }

        // 3. Pantalla Personalizar -
        composable(
            route = "personalizar_screen/{productoId}",
            arguments = listOf(
                navArgument("productoId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val productoId = backStackEntry.arguments?.getString("productoId") ?: "1"
            PersonalizarScreen(
                productoId = productoId,
                onBack = { navController.popBackStack() },
                onAgregarAlPedido = { navController.popBackStack() }
            )
        }

        // 4. Pantalla Perfil / Pago
        composable(RutasNav.Pago.ruta) {
            ConfirmarPagoScreen()
        }
    }
}