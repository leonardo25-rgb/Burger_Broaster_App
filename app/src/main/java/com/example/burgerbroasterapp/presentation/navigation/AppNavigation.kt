package com.example.burgerbroasterapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import com.example.burgerbroasterapp.presentation.screens.estado.EstadoPedidoScreen
import com.example.burgerbroasterapp.presentation.screens.menu.MenuScreen
import com.example.burgerbroasterapp.presentation.screens.pago.ConfirmarPagoScreen
import com.example.burgerbroasterapp.presentation.screens.personalizar.PersonalizarScreen

import com.example.burgerbroasterapp.presentation.screens.perfil.principal.PerfilScreen
import com.example.burgerbroasterapp.presentation.screens.perfil.DatosPersonalesScreen
import com.example.burgerbroasterapp.presentation.screens.perfil.metodospago.MetodosPagoScreen
import com.example.burgerbroasterapp.presentation.screens.perfil.admin.PanelAdminScreen

@Composable
fun AppNavigation(navHostController: NavHostController) {

    var nombreCliente by rememberSaveable {
        mutableStateOf("Ramón Castilla")
    }

    NavHost(
        navController = navHostController,
        startDestination = RutasNav.MENU
    ) {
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
                onNavigateToPanelAdmin = {
                    navHostController.navigate(RutasNav.PANEL_ADMIN)
                },
                onNavigateToDatosPersonales = {
                    navHostController.navigate(RutasNav.DATOS_PERSONALES)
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

        composable(RutasNav.METODOS_PAGO) {
            MetodosPagoScreen()
        }

        composable(RutasNav.PANEL_ADMIN) {
            PanelAdminScreen()
        }
    }
}
