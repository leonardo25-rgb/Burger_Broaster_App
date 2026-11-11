package com.example.burgerbroasterapp.data.repository

import com.example.burgerbroasterapp.R
import com.example.burgerbroasterapp.domain.model.AdicionalState
import com.example.burgerbroasterapp.domain.model.OpcionState
import com.example.burgerbroasterapp.domain.model.ProductoConfig

fun obtenerConfiguracionProducto(productoId: String): ProductoConfig {
    return when (productoId) {
        "2" -> ProductoConfig(
            nombre = "Salchipapa Salvaje Mixta",
            tag = "• Incluye 3 cremas",
            precioBase = 19.00,
            tiempo = "12-15 min",
            badge = "Contundente",
            descripcion = "Papas nativas fritas crujientes, hot dog ahumado en rodajas, chorizo parrillero asado y huevo montado al gustoso secreto.",
            imagenResId = R.drawable.salchipapa_salvaje_mixta,
            tituloGrupoUnico = "🍳 Término del Huevo Montado",
            subtituloGrupoUnico = "¿Cómo prefieres la yema de tu huevo?",
            opcionUnicaDefecto = "Yema Blanda / Montado",
            opcionesUnicas = listOf(
                OpcionState("h1", "🍳", "Yema Blanda / Montado", "Ideal para remojar las papas", false, esRedonda = true),
                OpcionState("h2", "🥚", "Huevo Bien Cocido", "Yema dura y bien frita", false, esRedonda = true)
            ),
            ingredientes = listOf(
                OpcionState("sb1", "🌭", "Hot Dog ahumado", "Frankfurter premium en rodajas", true),
                OpcionState("sb2", "🥩", "Chorizo parrillero", "Chorizo artesanal asado", true),
                OpcionState("sb3", "🍟", "Papas nativas crujientes", "Papas amarillas con piel", true)
            ),
            adicionales = listOf(
                AdicionalState("sa1", "🍟", "Porción extra de papas", "+S/ 5.00", 5.00, 0),
                AdicionalState("sa2", "🌭", "Chorizo parrillero extra", "+S/ 4.50", 4.50, 0),
                AdicionalState("sa3", "🍳", "Huevo frito adicional", "+S/ 2.50", 2.50, 0)
            )
        )
        "3" -> ProductoConfig(
            nombre = "Combo 1/4 Pollo Broaster Crujiente",
            tag = "• Elige tu presa",
            precioBase = 18.50,
            tiempo = "15 min",
            badge = "Súper Crocante",
            descripcion = "Pierna o encuentro con rebozado secreto ultra crocante, generosa porción de papas fritas y ensalada fresca clásica.",
            imagenResId = R.drawable.combo_pollo_broaster_crujiente,
            tituloGrupoUnico = "🍗 Selecciona tu presa de pollo",
            subtituloGrupoUnico = "Escoge tu pieza favorita de broaster",
            opcionUnicaDefecto = "Encuentro broaster",
            opcionesUnicas = listOf(
                OpcionState("pr1", "🍗", "Encuentro broaster", "Jugoso y con rebozado crocante", false, esRedonda = true),
                OpcionState("pr2", "🍗", "Pierna broaster", "Presa clásica bien dorada", false, esRedonda = true)
            ),
            ingredientes = listOf(
                OpcionState("bb1", "🍟", "Papas fritas amarillas", "Generosa porción crujiente", true),
                OpcionState("bb2", "🥗", "Ensalada fresca clásica", "Lechuga, tomate y aliño", true)
            ),
            adicionales = listOf(
                AdicionalState("ba1", "🍗", "Presa broaster extra", "+S/ 8.50", 8.50, 0),
                AdicionalState("ba2", "🍚", "Arroz chaufa personal", "+S/ 6.00", 6.00, 0),
                AdicionalState("ba3", "🥗", "Ensalada coleslaw", "+S/ 4.00", 4.00, 0)
            )
        )
        "4" -> ProductoConfig(
            nombre = "Hamburguesa Doble Smash con Tocino",
            tag = "• Smash 2x100g",
            precioBase = 22.00,
            tiempo = "10-12 min",
            badge = "Top Smash",
            descripcion = "Doble carne smash caramelizada en plancha de hierro, doble cheddar fundido, tocino crocante y salsa ahumada secreta.",
            imagenResId = R.drawable.hamburguesa_doble_smash_con_tocino,
            tituloGrupoUnico = "🍞 Tipo de Pan Artesanal",
            subtituloGrupoUnico = "Elige la base de tu hamburguesa",
            opcionUnicaDefecto = "Pan Brioche",
            opcionesUnicas = listOf(
                OpcionState("sm1", "🍞", "Pan Brioche", "Suave y tostado con mantequilla", false, esRedonda = true),
                OpcionState("sm2", "🥯", "Pan Sésamo Tradicional", "Con semillas de ajonjolí", false, esRedonda = true)
            ),
            ingredientes = listOf(
                OpcionState("smb1", "🥩", "Doble carne smash (200g)", "Bordes ultra crujientes", true),
                OpcionState("smb2", "🧀", "Doble queso cheddar fundido", "Láminas de queso derretido", true),
                OpcionState("smb3", "🥓", "Tocino ahumado crujiente", "Tiras de tocino frito", true)
            ),
            adicionales = listOf(
                AdicionalState("sma1", "🥩", "Tercera carne Smash 100g", "+S/ 6.00", 6.00, 0),
                AdicionalState("sma2", "🧅", "Aros de cebolla empanizados", "+S/ 5.00", 5.00, 0)
            )
        )
        "5" -> ProductoConfig(
            nombre = "Salchipapa Clásica Porteña",
            tag = "• Clásico de barrio",
            precioBase = 13.00,
            tiempo = "8-10 min",
            badge = "Económica",
            descripcion = "Papas amarillas crocantes cortadas a mano, doble porción de hot dog vienesa y tu selección de cremas artesanales.",
            imagenResId = R.drawable.salchipapa_clasica_portena,
            ingredientes = listOf(
                OpcionState("sp1", "🌭", "Hot Dog Vienesa", "Rodajas de hot dog frito", true),
                OpcionState("sp2", "🍟", "Papas amarillas crocantes", "Papas cortadas a mano", true)
            ),
            adicionales = listOf(
                AdicionalState("spa1", "🍟", "Porción extra de papas", "+S/ 4.00", 4.00, 0),
                AdicionalState("spa2", "🍳", "Huevo frito adicional", "+S/ 2.50", 2.50, 0)
            )
        )
        else -> ProductoConfig(
            nombre = "Hamburguesa Royal Clásica",
            tag = "Receta Insignia · Carne 150g",
            precioBase = 16.50,
            tiempo = "10-12 min",
            badge = null,
            descripcion = "Carne artesanal 150g al carbón, huevo de corral frito, queso fundido, lechuga fresca y tomate con mayonesa casera.",
            imagenResId = R.drawable.hamburguesa_royal_clasica,
            tituloGrupoUnico = "🥩 Punto de la carne",
            subtituloGrupoUnico = "¿Cómo te gusta tu carne al carbón?",
            opcionUnicaDefecto = "Tres cuartos",
            opcionesUnicas = listOf(
                OpcionState("1", "🥩", "Término medio", "Jugosa, centro ligeramente rosado", false, esRedonda = true),
                OpcionState("2", "🍖", "Tres cuartos", "Bien dorada con un toque de jugo", false, esRedonda = true),
                OpcionState("3", "🔥", "Bien cocida", "Sin rastro de rosado, bien al carbón", false, esRedonda = true)
            ),
            ingredientes = listOf(
                OpcionState("i1", "🥬", "Lechuga fresca", "Hojas crocantes del día", true),
                OpcionState("i2", "🍅", "Tomate en rodajas", "Tomate maduro fresco", true),
                OpcionState("i3", "🍳", "Huevo de corral frito", "Yema suave y bordes dorados", true),
                OpcionState("i4", "🧀", "Queso fundido", "Lámina de queso derretido", true)
            ),
            adicionales = listOf(
                AdicionalState("a1", "🥩", "Doble carne 150g", "+S/ 7.00", 7.00, 0),
                AdicionalState("a2", "🧀", "Queso cheddar extra", "+S/ 3.00", 3.00, 1),
                AdicionalState("a3", "🥓", "Tocino extra crocante", "+S/ 4.00", 4.00, 1),
                AdicionalState("a4", "🍳", "Huevo frito extra", "+S/ 2.50", 2.50, 0),
                AdicionalState("a5", "🧅", "Aros de cebolla", "+S/ 5.00", 5.00, 0)
            )
        )
    }
}

fun obtenerCremasBase() = listOf(
    OpcionState("c1", "🥄", "Mayonesa casera", "Emulsión tradicional y pimienta negra", true),
    OpcionState("c2", "🍅", "Kétchup clásico", "Tomates maduros agridulces", true),
    OpcionState("c3", "🌶", "Ají pollero tradicional", "Con huacatay y galleta secreta", false, esPicante = true),
    OpcionState("c4", "♨", "Mostaza clásica", "Sabor intenso tradicional", false),
    OpcionState("c5", "🍶", "Salsa Golf", "Clásica mezcla cremosa balanceada", false)
)
