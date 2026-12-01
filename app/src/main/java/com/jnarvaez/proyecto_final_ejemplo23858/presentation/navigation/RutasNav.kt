package com.jnarvaez.proyecto_final_ejemplo23858.presentation.navigation

object RutasNav {
    const val LOGIN = "login"
    const val REGISTRO = "registro"
    const val MENU = "menu"
    const val PERSONALIZAR = "personalizar/{id}"
    const val FAVORITOS = "favoritos"
    const val CHECKOUT = "checkout"
    const val PEDIDOS = "pedidos"
    const val PERFIL = "perfil"
    const val ADMIN_PEDIDOS = "admin_pedidos"
    const val ADMIN_CARTA = "admin_carta"
    const val ADMIN_FORM_PRODUCTO = "admin_form_producto?id={id}"
    const val ADMIN_REPORTES = "admin_reportes"
    const val ADMIN_AJUSTES = "admin_ajustes"

    fun getTitulo(ruta: String?): String {
        return when {
            ruta == LOGIN -> "Iniciar Sesión"
            ruta == REGISTRO -> "Crear Cuenta"
            ruta == MENU -> "Menu"
            ruta?.startsWith("personalizar") == true -> "Personalizar Producto"
            ruta == FAVORITOS -> "Mis Favoritos"
            ruta == CHECKOUT -> "Detalle Del Pedido"
            ruta == PEDIDOS -> "Pedidos"
            ruta == PERFIL -> "Mi Perfil"
            ruta == ADMIN_PEDIDOS -> "Pedidos en Vivo"
            ruta == ADMIN_CARTA -> "Gestión de Carta"
            ruta?.startsWith("admin_form_producto") == true -> "Producto de Carta"
            ruta == ADMIN_REPORTES -> "Cierre & Ventas"
            ruta == ADMIN_AJUSTES -> "Ajustes del Local"
            else -> "Burger & Broaster"
        }
    }
}