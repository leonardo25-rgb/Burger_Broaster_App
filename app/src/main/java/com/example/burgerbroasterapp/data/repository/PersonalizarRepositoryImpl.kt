package com.example.burgerbroasterapp.data.repository

import com.example.burgerbroasterapp.R
import com.example.burgerbroasterapp.domain.model.ExtraItem
import com.example.burgerbroasterapp.domain.model.OpcionItem
import com.example.burgerbroasterapp.domain.model.PersonalizacionProducto
import com.example.burgerbroasterapp.domain.repository.PersonalizarRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class PersonalizarRepositoryImpl @Inject constructor() : PersonalizarRepository {

    override fun getPersonalizacionProducto(productoId: String): Flow<PersonalizacionProducto> = flow {
        val producto = PersonalizacionProducto(
            id = productoId,
            nombre = "Hamburguesa Royal Clásica",
            subtitulo = "Receta Insignia · Carne 150g",
            descripcion = "Carne artesanal 150g al carbón, huevo de corral frito, queso fundido, lechuga fresca y tomate con mayonesa casera.",
            precioBase = 16.50,
            tiempoPreparacion = "10-12 min",
            imagenResId = R.drawable.logo,
            puntosCarne = listOf(
                OpcionItem("pc_1", "🥩", "Término medio", "Jugosa, centro ligeramente rosado", seleccionado = false),
                OpcionItem("pc_2", "🍖", "Tres cuartos", "Bien dorada con un toque de jugo", seleccionado = true),
                OpcionItem("pc_3", "🔥", "Bien cocida", "Sin rastro de rosado, bien al carbón", seleccionado = false)
            ),
            ingredientes = listOf(
                OpcionItem("ing_1", "🥬", "Lechuga fresca", "Hojas crocantes del día", seleccionado = true),
                OpcionItem("ing_2", "🍅", "Tomate en rodajas", "Tomate maduro fresco", seleccionado = true),
                OpcionItem("ing_3", "🍳", "Huevo de corral frito", "Yema suave y bordes dorados", seleccionado = true),
                OpcionItem("ing_4", "🧀", "Queso fundido", "Lámina de queso derretido", seleccionado = true)
            ),
            cremas = listOf(
                OpcionItem("cr_1", "🥄", "Mayonesa casera", "Emulsión tradicional y pimienta negra", seleccionado = true),
                OpcionItem("cr_2", "🍅", "Kétchup clásico", "Tomates maduros agridulces", seleccionado = true),
                OpcionItem("cr_3", "🌶", "Ají pollero tradicional", "Con huacatay y galleta secreta", seleccionado = false, picante = true),
                OpcionItem("cr_4", "♨", "Mostaza clásica", "Sabor intenso tradicional", seleccionado = false),
                OpcionItem("cr_5", "🍶", "Salsa Golf", "Clásica mezcla cremosa balanceada", seleccionado = false)
            ),
            extras = listOf(
                ExtraItem("ex_1", "🥩", "Doble carne 150g", 7.00, cantidad = 0),
                ExtraItem("ex_2", "🧀", "Queso cheddar extra", 3.00, cantidad = 1),
                ExtraItem("ex_3", "🥓", "Tocino extra crocante", 4.00, cantidad = 1),
                ExtraItem("ex_4", "🍳", "Huevo frito extra", 2.50, cantidad = 0),
                ExtraItem("ex_5", "🧅", "Aros de cebolla", 5.00, cantidad = 0)
            )
        )
        emit(producto)
    }
}