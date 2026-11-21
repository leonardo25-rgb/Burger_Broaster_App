package com.example.burgerbroasterapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.burgerbroasterapp.presentation.screens.estado.EstadoPedidoScreen
import com.example.burgerbroasterapp.presentation.screens.menu.MenuScreen
import com.example.burgerbroasterapp.presentation.screens.pago.ConfirmarPagoScreen
import com.example.burgerbroasterapp.presentation.screens.perfil.metodospago.MetodosPagoScreen
import com.example.burgerbroasterapp.presentation.screens.perfil.principal.PerfilScreen
import com.example.burgerbroasterapp.presentation.screens.personalizar.PersonalizarScreen
import com.example.burgerbroasterapp.presentation.screens.splash.SplashScreen

@Composable
fun AppNavigation(navHostController: NavHostController) {
    NavHost(
        navController = navHostController,
        startDestination = RutasNav.SPLASH
    ) {
        composable(RutasNav.SPLASH) {
            SplashScreen(
                onNavigateToMenu = {
                    navHostController.navigate(RutasNav.MENU) {
                       popUpTo(RutasNav.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(RutasNav.MENU) {
            MenuScreen(
                onNavigateToPersonalizar = {
                    navHostController.navigate(RutasNav.PERSONALIZAR)
                },
                onVerBandejaClick = {
                    navHostController.navigate(RutasNav.CONFIRMAR_PAGO)
                }
            )
        }
        composable(RutasNav.PERSONALIZAR) {
            PersonalizarScreen(
                onNavigateBack = { navHostController.popBackStack() }
            )
        }
        composable(RutasNav.ESTADO) {
            EstadoPedidoScreen()
        }

        composable(RutasNav.PERSONALIZAR) {
            PersonalizarScreen()
        }

        composable(RutasNav.CONFIRMAR_PAGO) {
            ConfirmarPagoScreen()
        }

        composable(RutasNav.PERFIL) {
            PerfilScreen(
                onNavigateToPago = {
                    // Esto se ejecuta cuando el usuario hace clic en "Métodos de Pago"
                    navHostController.navigate(RutasNav.METODOS_PAGO)
                }
            )
        }

    // Pantalla Independiente de Métodos de Pago (la que maneja tarjetas, Yape y Plin)
        composable(route = RutasNav.METODOS_PAGO) {
            MetodosPagoScreen() // <-- Sin parámetros, ya que el TopBar global maneja el retroceso
        }
    }
}