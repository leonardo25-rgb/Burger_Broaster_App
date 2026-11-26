package com.example.burgerbroasterapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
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
                onNavigateToPersonalizar = { productoId ->
                    navHostController.navigate(RutasNav.personalizarRuta(productoId))
                },
                onVerBandejaClick = {
                    navHostController.navigate(RutasNav.CONFIRMAR_PAGO)
                }
            )
        }

        composable(
            route = RutasNav.PERSONALIZAR,
            arguments = listOf(
                navArgument("productoId") {
                    type = NavType.StringType
                    defaultValue = "1"
                }
            )
        ) {
            PersonalizarScreen(
                onNavigateBack = { navHostController.popBackStack() }
            )
        }

        composable(RutasNav.ESTADO) {
            EstadoPedidoScreen()
        }

        composable(RutasNav.CONFIRMAR_PAGO) {
            ConfirmarPagoScreen()
        }

        composable(RutasNav.PERFIL) {
            PerfilScreen(
                onNavigateToPago = {
                    navHostController.navigate(RutasNav.METODOS_PAGO)
                }
            )
        }

        composable(route = RutasNav.METODOS_PAGO) {
            MetodosPagoScreen()
        }
    }
}