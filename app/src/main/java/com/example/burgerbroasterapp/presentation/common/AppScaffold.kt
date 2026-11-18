package com.example.burgerbroasterapp.presentation.common

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.burgerbroasterapp.presentation.navigation.RutasNav
import com.example.burgerbroasterapp.ui.theme.DarkBackground

@Composable
fun AppScaffold(
    navHostController: NavHostController,
    content: @Composable (PaddingValues) -> Unit
) {
    val navBackStackEntry by navHostController.currentBackStackEntryAsState()
    val rutaActual = navBackStackEntry?.destination?.route

    // Ocultar BottomBar en Login, Personalizar y Pago
    val mostrarBottomBar = rutaActual != null &&
            rutaActual != RutasNav.LOGIN &&
            rutaActual != RutasNav.PERSONALIZAR &&
            rutaActual != RutasNav.CONFIRMAR_PAGO &&
            rutaActual != RutasNav.PERFIL &&
            rutaActual != RutasNav.METODOS_PAGO

    val mostrarTopBar = rutaActual != null && rutaActual != RutasNav.LOGIN

    Scaffold(
        containerColor = DarkBackground,
        topBar = {
            if (mostrarTopBar) {
                AppTopBar(navController = navHostController)
            }
        },
        bottomBar = {
            if (mostrarBottomBar) {
                AppBottomBar(navHostController = navHostController)
            }
        }
    ) { paddingValues ->
        content(paddingValues)
    }
}