package com.example.burgerbroasterapp.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val ruta: String, val titulo: String, val icono: ImageVector) {
    object HacerPedido : BottomNavItem(RutasNav.MENU, "Hacer Pedido", Icons.Default.RestaurantMenu)
    object EstadoPedido : BottomNavItem(RutasNav.ESTADO, "Mis Pedidos / Estado", Icons.Default.ReceiptLong)
}