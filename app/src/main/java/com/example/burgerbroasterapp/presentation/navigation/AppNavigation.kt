package com.example.burgerbroasterapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.burgerbroasterapp.presentation.screens.estado.EstadoPedidoScreen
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

        // 2. Pantalla Menú (Inicio)
        composable(RutasNav.Menu.ruta) {
            MenuScreen(
                onNavigateToPersonalizar = {
                    navController.navigate(RutasNav.Personalizar.ruta)
                },
                onNavigateToRoute = { ruta ->
                    navController.navigate(ruta) {
                        launchSingleTop = true
                    }
                }
            )
        }

        // 3. Pantalla Personalizar (Lupa)
        composable(RutasNav.Personalizar.ruta) {
            PersonalizarScreen()
        }

        // 4. Pantalla Perfil / Pago (Usuario)
        composable(RutasNav.Pago.ruta) {
            ConfirmarPagoScreen()
        }

        // 5. Pantalla Estado del pedido
        composable(RutasNav.Estado.ruta) {
            EstadoPedidoScreen(
                currentRoute = RutasNav.Estado.ruta,
                onNavigateToRoute = { ruta ->
                    navController.navigate(ruta) {
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}