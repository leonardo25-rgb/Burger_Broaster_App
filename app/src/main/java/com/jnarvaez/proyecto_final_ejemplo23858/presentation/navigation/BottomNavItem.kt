package com.jnarvaez.proyecto_final_ejemplo23858.presentation.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.PersonOutline
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class BottomNavItem(val ruta: String, val titulo: String, val icono: ImageVector) {
    object Menu : BottomNavItem(RutasNav.MENU, "Menú", Icons.Default.RestaurantMenu)
    object Favoritos : BottomNavItem(RutasNav.FAVORITOS, "Favoritos", Icons.Default.FavoriteBorder)
    object Pedidos : BottomNavItem(RutasNav.PEDIDOS, "Pedidos", Icons.Default.ReceiptLong)
    object Perfil : BottomNavItem(RutasNav.PERFIL, "Perfil", Icons.Default.PersonOutline)

    object AdminPedidos : BottomNavItem(RutasNav.ADMIN_PEDIDOS, "Pedidos", Icons.Default.ReceiptLong)
    object AdminCarta : BottomNavItem(RutasNav.ADMIN_CARTA, "Menú", Icons.Default.RestaurantMenu)
    object AdminReportes : BottomNavItem(RutasNav.ADMIN_REPORTES, "Reportes", Icons.Default.BarChart)
    object AdminAjustes : BottomNavItem(RutasNav.ADMIN_AJUSTES, "Ajustes", Icons.Default.Settings)

    object Personalizar : BottomNavItem(RutasNav.PERSONALIZAR, "Personalizar", Icons.Default.RestaurantMenu) {
        fun passId(id: String): String = "personalizar/$id"
    }

    object AdminFormProducto : BottomNavItem(RutasNav.ADMIN_FORM_PRODUCTO, "Formulario", Icons.Default.RestaurantMenu) {
        fun passId(id: String? = null): String = if (id != null) "admin_form_producto?id=$id" else "admin_form_producto"
    }
}