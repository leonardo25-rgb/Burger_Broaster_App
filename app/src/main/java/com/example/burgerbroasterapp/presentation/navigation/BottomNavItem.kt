package com.example.burgerbroasterapp.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.outlined.Receipt

sealed class BottomNavItem(
    val title: String,
    val icon: ImageVector,
    val route: String
) {
    object Inicio : BottomNavItem("Inicio", Icons.Outlined.Home, RutasNav.Menu.ruta)
    object Buscar : BottomNavItem("Buscar", Icons.Outlined.Search, RutasNav.Personalizar.ruta)
    object Perfil : BottomNavItem("Perfil", Icons.Outlined.Person, RutasNav.Pago.ruta)

    object Estado : BottomNavItem("Pedidos", Icons.Outlined.Receipt, RutasNav.Estado.ruta)
}