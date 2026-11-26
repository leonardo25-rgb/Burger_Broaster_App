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
        val producto = when (productoId) {
            "2" -> PersonalizacionProducto(
                id = "2",
                nombre = "Salchipapa Salvaje Mixta",
                subtitulo = "Contundente · Incluye 3 cremas",
                descripcion = "Papas nativas fritas crujientes, hot dog ahumado en rodajas, chorizo parrillero asado y huevo montado al punto.",
                precioBase = 19.00,
                tiempoPreparacion = "12-15 min",
                imagenResId = R.drawable.logo,
                etiquetaUno = "CONTUNDENTE",
                etiquetaDos = "INCLUYE 3 CREMAS",
                tituloSeccionPrincipal = "Punto de las papas",
                subtituloSeccionPrincipal = "¿Cómo prefieres tus papas nativas?",
                puntosCarne = listOf(
                    OpcionItem("pc_1", "Crocantes", "Bien doradas y crujientes", seleccionado = true),
                    OpcionItem("pc_2", "Suaves", "Dorado ligero tradicional", seleccionado = false)
                ),
                ingredientes = listOf(
                    OpcionItem("ing_1", "Hot dog ahumado", "En rodajas doradas", seleccionado = true),
                    OpcionItem("ing_2", "Chorizo parrillero", "Asado a la parrilla", seleccionado = true),
                    OpcionItem("ing_3", "Huevo montado", "Frito al punto encima", seleccionado = true)
                ),
                cremas = listOf(
                    OpcionItem("cr_1", "Mayonesa casera", "Receta tradicional", seleccionado = true),
                    OpcionItem("cr_2", "Kétchup clásico", "Tomates maduros", seleccionado = true),
                    OpcionItem("cr_3", "Ají pollero", "Con toque de huacatay", seleccionado = true, picante = true),
                    OpcionItem("cr_4", "Mostaza clásica", "Sabor tradicional", seleccionado = false)
                ),
                extras = listOf(
                    ExtraItem("ex_1", "Huevo frito extra", 2.50, cantidad = 0),
                    ExtraItem("ex_2", "Queso cheddar fundido", 4.00, cantidad = 0)
                )
            )

            "3" -> PersonalizacionProducto(
                id = "3",
                nombre = "Combo 1/4 Pollo Broaster Crujiente",
                subtitulo = "Súper Crocante · Elige tu presa",
                descripcion = "Pierna o encuentro con rebozado secreto ultra crocante, generosa porción de papas fritas y ensalada fresca clásica.",
                precioBase = 18.50,
                tiempoPreparacion = "15 min",
                imagenResId = R.drawable.logo,
                etiquetaUno = "SÚPER CROCANTE",
                etiquetaDos = "1/4 POLLO",
                tituloSeccionPrincipal = "Elige tu presa",
                subtituloSeccionPrincipal = "Selecciona la pieza de tu combo",
                puntosCarne = listOf(
                    OpcionItem("pc_1", "Pierna", "Jugosa y súper crocante", seleccionado = true),
                    OpcionItem("pc_2", "Encuentro", "Carne tierna con máximo sabor", seleccionado = false)
                ),
                ingredientes = listOf(
                    OpcionItem("ing_1", "Papas fritas", "Porción generosa clásica", seleccionado = true),
                    OpcionItem("ing_2", "Ensalada fresca clásica", "Con aliño de la casa", seleccionado = true)
                ),
                cremas = listOf(
                    OpcionItem("cr_1", "Mayonesa casera", "Receta tradicional", seleccionado = true),
                    OpcionItem("cr_2", "Ají pollero", "Con toque de huacatay", seleccionado = true, picante = true),
                    OpcionItem("cr_3", "Kétchup clásico", "Tomates maduros", seleccionado = false)
                ),
                extras = listOf(
                    ExtraItem("ex_1", "Porción de papas extra", 5.00, cantidad = 0),
                    ExtraItem("ex_2", "Ensalada clásica extra", 3.50, cantidad = 0)
                )
            )

            "4" -> PersonalizacionProducto(
                id = "4",
                nombre = "Hamburguesa Doble Smash con Tocino",
                subtitulo = "Top Smash · Smash 2x100g",
                descripcion = "Doble carne smash caramelizada en plancha de hierro, doble cheddar fundido, tocino crocante y salsa ahumada.",
                precioBase = 22.00,
                tiempoPreparacion = "10-12 min",
                imagenResId = R.drawable.logo,
                etiquetaUno = "TOP SMASH",
                etiquetaDos = "SMASH 2X100G",
                tituloSeccionPrincipal = "Punto de sellado",
                subtituloSeccionPrincipal = "Elige el acabado de la carne",
                puntosCarne = listOf(
                    OpcionItem("pc_1", "Jugosa", "Sellado crocante y centro jugoso", seleccionado = true),
                    OpcionItem("pc_2", "Bien dorada", "Caramelizada al máximo en plancha", seleccionado = false)
                ),
                ingredientes = listOf(
                    OpcionItem("ing_1", "Doble queso cheddar", "Láminas fundidas entre carnes", seleccionado = true),
                    OpcionItem("ing_2", "Tocino crocante", "Tiras doradas al punto", seleccionado = true),
                    OpcionItem("ing_3", "Salsa ahumada", "Salsa especial de la casa", seleccionado = true)
                ),
                cremas = listOf(
                    OpcionItem("cr_1", "Mayonesa casera", "Receta tradicional", seleccionado = true),
                    OpcionItem("cr_2", "Kétchup clásico", "Tomates maduros", seleccionado = false),
                    OpcionItem("cr_3", "Ají pollero", "Con toque de huacatay", seleccionado = false, picante = true)
                ),
                extras = listOf(
                    ExtraItem("ex_1", "Queso cheddar extra", 3.00, cantidad = 0),
                    ExtraItem("ex_2", "Tocino extra crocante", 4.00, cantidad = 0)
                )
            )

            else -> PersonalizacionProducto(
                id = "1",
                nombre = "Hamburguesa Royal Clásica",
                subtitulo = "Receta Insignia · Carne 150g",
                descripcion = "Carne artesanal 150g al carbón, huevo de corral frito, queso fundido, lechuga fresca y tomate con mayonesa casera.",
                precioBase = 16.50,
                tiempoPreparacion = "10-12 min",
                imagenResId = R.drawable.logo,
                etiquetaUno = "CLÁSICA",
                etiquetaDos = "AL CARBÓN",
                tituloSeccionPrincipal = "Punto de la carne",
                subtituloSeccionPrincipal = "¿Cómo te gusta tu carne al carbón?",
                puntosCarne = listOf(
                    OpcionItem("pc_1", "Término medio", "Jugosa, centro ligeramente rosado", seleccionado = false),
                    OpcionItem("pc_2", "Tres cuartos", "Bien dorada con un toque de jugo", seleccionado = true),
                    OpcionItem("pc_3", "Bien cocida", "Sin rastro de rosado, bien al carbón", seleccionado = false)
                ),
                ingredientes = listOf(
                    OpcionItem("ing_1", "Lechuga fresca", "Hojas crocantes del día", seleccionado = true),
                    OpcionItem("ing_2", "Tomate en rodajas", "Tomate maduro fresco", seleccionado = true),
                    OpcionItem("ing_3", "Huevo de corral frito", "Yema suave y bordes dorados", seleccionado = true),
                    OpcionItem("ing_4", "Queso fundido", "Lámina de queso derretido", seleccionado = true)
                ),
                cremas = listOf(
                    OpcionItem("cr_1", "Mayonesa casera", "Emulsión tradicional y pimienta negra", seleccionado = true),
                    OpcionItem("cr_2", "Kétchup clásico", "Tomates maduros agridulces", seleccionado = true),
                    OpcionItem("cr_3", "Ají pollero", "Con huacatay y galleta secreta", seleccionado = false, picante = true)
                ),
                extras = listOf(
                    ExtraItem("ex_1", "Queso cheddar extra", 3.00, cantidad = 0),
                    ExtraItem("ex_2", "Tocino extra crocante", 4.00, cantidad = 0)
                )
            )
        }
        emit(producto)
    }
}