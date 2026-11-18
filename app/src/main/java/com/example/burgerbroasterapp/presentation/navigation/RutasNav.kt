package com.example.burgerbroasterapp.presentation.navigation

object RutasNav {
    const val SPLASH = "splash"
    const val MENU = "menu"
    const val ESTADO = "estado"
    const val PERSONALIZAR = "personalizar"
    const val CONFIRMAR_PAGO = "confirmar_pago"
    const val PERFIL = "perfil"
    const val METODOS_PAGO = "metodos_pago"
    const val ACCESO_PERSONAL = "acceso_personal"
    const val PANEL_ADMIN = "panel_admin"
    const val DATOS_PERSONALES = "datos_personales"
    const val DIRECCION = "direccion"

    fun getTitulo(ruta: String?): String {
        return when {
            ruta == MENU -> "Menu"
            ruta == ESTADO -> "Mis Pedidos / Estado"
            ruta == PERSONALIZAR -> "Personalizar Producto"
            ruta == CONFIRMAR_PAGO -> "Detalle Del Pedido"
            ruta == PERFIL -> "Mi Perfil"
            ruta == DATOS_PERSONALES -> "Datos Personales"
            ruta == DIRECCION -> "Mi Dirección"
            ruta == METODOS_PAGO -> "Métodos de Pago"
            ruta == ACCESO_PERSONAL -> "Acceso del Personal"
            ruta == PANEL_ADMIN -> "Panel Administrativo"
            else -> "Burger Broaster"
        }
    }
}