package com.jnarvaez.proyecto_final_ejemplo23858.presentation.common

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.navigation.BottomNavItem
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.navigation.RutasNav
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextSecondary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowPrimary

@Composable
fun AppBottomBar(navHostController: NavHostController) {
    val navBackStackEntry by navHostController.currentBackStackEntryAsState()
    val rutaActual = navBackStackEntry?.destination?.route

    if (rutaActual == RutasNav.LOGIN || rutaActual == RutasNav.REGISTRO || rutaActual == null) {
        return
    }

    val esAdmin = rutaActual.startsWith("admin")
    val opciones = if (esAdmin) {
        listOf(
            BottomNavItem.AdminPedidos,
            BottomNavItem.AdminCarta,
            BottomNavItem.AdminReportes,
            BottomNavItem.AdminAjustes
        )
    } else {
        listOf(
            BottomNavItem.Menu,
            BottomNavItem.Favoritos,
            BottomNavItem.Pedidos,
            BottomNavItem.Perfil
        )
    }

    NavigationBar(
        containerColor = BgDark,
        contentColor = TextSecondary
    ) {
        opciones.forEach { item ->
            val seleccionado = rutaActual.startsWith(item.ruta.split("?")[0])
            NavigationBarItem(
                icon = { Icon(item.icono, contentDescription = item.titulo) },
                label = {
                    Text(
                        text = item.titulo,
                        fontSize = 11.sp,
                        fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Normal
                    )
                },
                selected = seleccionado,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = YellowPrimary,
                    selectedTextColor = YellowPrimary,
                    indicatorColor = Color.Transparent,
                    unselectedIconColor = TextSecondary,
                    unselectedTextColor = TextSecondary
                ),
                onClick = {
                    navHostController.navigate(item.ruta) {
                        popUpTo(navHostController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}