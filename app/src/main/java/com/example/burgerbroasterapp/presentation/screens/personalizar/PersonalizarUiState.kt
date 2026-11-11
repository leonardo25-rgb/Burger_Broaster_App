package com.example.burgerbroasterapp.presentation.screens.personalizar

import androidx.compose.runtime.Immutable
import com.example.burgerbroasterapp.domain.model.AdicionalState
import com.example.burgerbroasterapp.domain.model.OpcionState
import com.example.burgerbroasterapp.domain.model.ProductoConfig

@Immutable
data class PersonalizarUiState(
    val config: ProductoConfig? = null,
    val cantidadProducto: Int = 1,
    val textoInstrucciones: String = "",
    val opcionUnicaSeleccionada: String = "",
    val ingredientesState: List<OpcionState> = emptyList(),
    val cremasState: List<OpcionState> = emptyList(),
    val adicionalesState: List<AdicionalState> = emptyList(),
    val isLoading: Boolean = true
) {
    val precioTotalCalculado: Double
        get() {
            if (config == null) return 0.0
            val totalExtras = adicionalesState.sumOf { it.precioNumerico * it.cantidad }
            return (config.precioBase + totalExtras) * cantidadProducto
        }

    val cremasContadas: Int
        get() = cremasState.count { it.seleccionada }
}