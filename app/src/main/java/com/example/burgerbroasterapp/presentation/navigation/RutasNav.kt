package com.example.burgerbroasterapp.presentation.navigation

sealed class RutasNav(val ruta: String) {
    object Splash : RutasNav("splash")
    object Menu : RutasNav("menu")
    object Personalizar : RutasNav("personalizar")
    object Pago : RutasNav("pago")
    object Estado : RutasNav("estado")
}