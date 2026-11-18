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
import com.example.burgerbroasterapp.presentation.screens.perfil.admin.AccesoPersonalScreen
import com.example.burgerbroasterapp.presentation.screens.perfil.admin.PanelAdminScreen
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.burgerbroasterapp.presentation.screens.perfil.DatosPersonalesScreen
import com.example.burgerbroasterapp.presentation.screens.perfil.DireccionScreen

@Composable
fun AppNavigation(navHostController: NavHostController) {
    var nombreCliente by rememberSaveable {
        mutableStateOf("Ramón Castilla")
    }

    var direccionCliente by rememberSaveable {
        mutableStateOf("")
    }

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
                nombreCliente = nombreCliente,
                onNavigateToPago = {
                    navHostController.navigate(RutasNav.METODOS_PAGO)
                },
                onNavigateToAccesoPersonal = {
                    navHostController.navigate(RutasNav.ACCESO_PERSONAL)
                },
                onNavigateToDatosPersonales = {
                    navHostController.navigate(RutasNav.DATOS_PERSONALES)
                },
                onNavigateToDireccion = {
                    navHostController.navigate(RutasNav.DIRECCION)
                }
            )
        }
        composable(RutasNav.DATOS_PERSONALES) {
            DatosPersonalesScreen(
                nombreActual = nombreCliente,
                onGuardar = { nuevoNombre ->
                    nombreCliente = nuevoNombre
                    navHostController.popBackStack()
                }
            )
        }

        composable(RutasNav.DIRECCION) {
            DireccionScreen(
                direccionActual = direccionCliente,
                onGuardar = { nuevaDireccion ->
                    direccionCliente = nuevaDireccion
                    navHostController.popBackStack()
                }
            )
        }

       // Pantalla Independiente de Métodos de Pago (la que maneja tarjetas, Yape y Plin)
        composable(route = RutasNav.METODOS_PAGO) {
            MetodosPagoScreen()
        }
        composable(RutasNav.ACCESO_PERSONAL) {
            AccesoPersonalScreen(
                onLogin = { usuario, password ->
                    val correcto =
                        usuario == "admin" &&
                                password == "Adm@n2026"

                    if (correcto) {
                        navHostController.navigate(RutasNav.PANEL_ADMIN)
                    }

                    correcto
                }
            )
        }

        composable(RutasNav.PANEL_ADMIN) {
            PanelAdminScreen()
        }
    }
}