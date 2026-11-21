package com.example.burgerbroasterapp.presentation.screens.personalizar

import com.example.burgerbroasterapp.domain.model.PersonalizacionProducto
import java.util.Locale

data class PersonalizarUiState(
    val isLoading: Boolean = true,
    val producto: PersonalizacionProducto? = null,
    val cantidad: Int = 1,
    val instruccionesEspeciales: String = "",
    val error: String? = null
) {
    val cremasSeleccionadasCount: Int
        get() = producto?.cremas?.count { it.seleccionado } ?: 0

    val totalExtrasUnitario: Double
        get() = producto?.extras?.sumOf { it.precio * it.cantidad } ?: 0.0

    val precioBaseFormateado: String
        get() = String.format(Locale.US, "S/ %.2f", producto?.precioBase ?: 0.0)

    val precioTotalFormateado: String
        get() {
            val base = producto?.precioBase ?: 0.0
            val total = (base + totalExtrasUnitario) * cantidad
            return String.format(Locale.US, "S/ %.2f", total)
        }
}