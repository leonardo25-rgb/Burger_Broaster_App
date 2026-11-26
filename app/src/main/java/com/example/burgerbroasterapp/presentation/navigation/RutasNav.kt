package com.example.burgerbroasterapp.presentation.navigation

object RutasNav {
    const val SPLASH = "splash"
    const val MENU = "menu"
    const val ESTADO = "estado"
    const val PERSONALIZAR = "personalizar/{productoId}"
    const val CONFIRMAR_PAGO = "confirmar_pago"
    const val PERFIL = "perfil"
    const val METODOS_PAGO = "metodos_pago"

    fun personalizarRuta(productoId: String): String {
        return "personalizar/$productoId"
    }

    fun getTitulo(ruta: String?): String {
        return when {
            ruta == MENU -> "Menu"
            ruta == ESTADO -> "Mis Pedidos / Estado"
            ruta?.startsWith("personalizar") == true -> "Personalizar Producto"
            ruta == CONFIRMAR_PAGO -> "Detalle Del Pedido"
            ruta == PERFIL -> "Mi Perfil"
            ruta == METODOS_PAGO -> "Métodos de Pago"
            else -> "Burger Broaster"
        }
    }
}