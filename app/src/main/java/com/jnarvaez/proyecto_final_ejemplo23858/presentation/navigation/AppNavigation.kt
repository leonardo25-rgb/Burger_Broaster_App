package com.jnarvaez.proyecto_final_ejemplo23858.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_ajustes.AjustesLocalScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_carta.FormProductoScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_carta.GestionCartaScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_pedidos.PedidosAdminScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_reportes.CierreVentasScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.auth.LoginScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.auth.RegistroScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.checkout.CheckoutScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.favoritos.FavoritosScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.menu.MenuScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.pedidos.PedidosScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.perfil.PerfilScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.personalizar.PersonalizarScreen

@Composable
fun AppNavigation(navHostController: NavHostController) {
    NavHost(
        navController = navHostController,
        startDestination = RutasNav.LOGIN
    ) {
        composable(RutasNav.LOGIN) {
            LoginScreen(
                onLoginClienteSuccess = {
                    navHostController.navigate(RutasNav.MENU) {
                        popUpTo(RutasNav.LOGIN) { inclusive = true }
                    }
                },
                onLoginAdminSuccess = {
                    navHostController.navigate(RutasNav.ADMIN_PEDIDOS) {
                        popUpTo(RutasNav.LOGIN) { inclusive = true }
                    }
                },
                onIrRegistro = {
                    navHostController.navigate(RutasNav.REGISTRO)
                }
            )
        }

        composable(RutasNav.REGISTRO) {
            RegistroScreen(
                onRegistroSuccess = {
                    navHostController.navigate(RutasNav.MENU) {
                        popUpTo(RutasNav.LOGIN) { inclusive = true }
                    }
                },
                onIrLogin = {
                    navHostController.popBackStack()
                }
            )
        }

        composable(RutasNav.MENU) {
            MenuScreen(
                onPersonalizarClick = { id ->
                    navHostController.navigate(BottomNavItem.Personalizar.passId(id))
                },
                onVerBandejaClick = {
                    navHostController.navigate(RutasNav.CHECKOUT)
                }
            )
        }

        composable(
            route = RutasNav.PERSONALIZAR,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) {
            PersonalizarScreen(
                onAgregadoSuccess = {
                    navHostController.popBackStack()
                }
            )
        }

        composable(RutasNav.FAVORITOS) {
            FavoritosScreen(
                onPersonalizarClick = { id ->
                    navHostController.navigate(BottomNavItem.Personalizar.passId(id))
                },
                onExplorarMenuClick = {
                    navHostController.navigate(RutasNav.MENU)
                }
            )
        }

        composable(RutasNav.CHECKOUT) {
            CheckoutScreen(
                onPedidoConfirmado = {
                    navHostController.navigate(RutasNav.PEDIDOS) {
                        popUpTo(RutasNav.MENU)
                    }
                }
            )
        }

        composable(RutasNav.PEDIDOS) {
            PedidosScreen(
                onRepetirPedido = {
                    navHostController.navigate(RutasNav.CHECKOUT)
                }
            )
        }

        composable(RutasNav.PERFIL) {
            PerfilScreen(
                onIrFavoritos = {
                    navHostController.navigate(RutasNav.FAVORITOS)
                },
                onCerrarSesion = {
                    navHostController.navigate(RutasNav.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(RutasNav.ADMIN_PEDIDOS) {
            PedidosAdminScreen()
        }

        composable(RutasNav.ADMIN_CARTA) {
            GestionCartaScreen(
                onNuevoProducto = {
                    navHostController.navigate(BottomNavItem.AdminFormProducto.passId())
                },
                onEditarProducto = { id ->
                    navHostController.navigate(BottomNavItem.AdminFormProducto.passId(id))
                }
            )
        }

        composable(
            route = RutasNav.ADMIN_FORM_PRODUCTO,
            arguments = listOf(navArgument("id") {
                type = NavType.StringType
                nullable = true
                defaultValue = null
            })
        ) {
            FormProductoScreen(
                onSuccess = { navHostController.popBackStack() }
            )
        }

        composable(RutasNav.ADMIN_REPORTES) {
            CierreVentasScreen()
        }

        composable(RutasNav.ADMIN_AJUSTES) {
            AjustesLocalScreen(
                onCerrarSesionAdmin = {
                    navHostController.navigate(RutasNav.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}