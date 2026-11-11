package com.example.burgerbroasterapp.presentation.screens.personalizar

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.R
import com.example.burgerbroasterapp.domain.model.AdicionalState
import com.example.burgerbroasterapp.domain.model.OpcionState
import com.example.burgerbroasterapp.domain.model.ProductoConfig
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SecondaryRed

private val CardDark = Color(0xFF242321)
private val ItemDark = Color(0xFF302F2D)
private val MutedText = Color(0xFFAAA7A0)
private val CreamColor = Color(0xFFFFDCA0)

@Composable
fun PersonalizarScreen(
    productoId: String = "1",
    onBack: () -> Unit = {},
    onAgregarAlPedido: () -> Unit = {}
) {
    val config = remember(productoId) { obtenerConfiguracionProducto(productoId) }

    var cantidadProducto by remember { mutableIntStateOf(1) }
    var textoInstrucciones by remember { mutableStateOf("") }
    var opcionUnicaSeleccionada by remember(productoId) { mutableStateOf(config.opcionUnicaDefecto) }
    var ingredientesState by remember(productoId) { mutableStateOf(config.ingredientes) }
    var cremasState by remember(productoId) { mutableStateOf(obtenerCremasBase()) }
    var adicionalesState by remember(productoId) { mutableStateOf(config.adicionales) }

    val precioTotalCalculado by remember(cantidadProducto, adicionalesState) {
        derivedStateOf {
            val totalExtras = adicionalesState.sumOf { it.precioNumerico * it.cantidad }
            (config.precioBase + totalExtras) * cantidadProducto
        }
    }

    val cremasContadas by remember(cremasState) {
        derivedStateOf { cremasState.count { it.seleccionada } }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DarkBackground,
        bottomBar = {
            BarraInferiorPersonalizar(
                cantidad = cantidadProducto,
                precioTotalTexto = String.format("S/ %.2f", precioTotalCalculado),
                onSumar = { cantidadProducto++ },
                onRestar = { if (cantidadProducto > 1) cantidadProducto-- },
                onAgregarClick = onAgregarAlPedido
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Regresar",
                    tint = Color.White,
                    modifier = Modifier
                        .size(25.dp)
                        .clickable { onBack() }
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "Personalizar Producto",
                    color = Color.White,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(PrimaryYellow),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Usuario",
                        tint = Color.Black,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .padding(horizontal = 10.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(ItemDark),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = config.nombre,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    EtiquetaProducto("ESPECIAL", PrimaryYellow, Color.Black)
                    config.badge?.let { badge ->
                        EtiquetaProducto(badge, SecondaryRed, Color.White)
                    }
                }
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.Black.copy(alpha = 0.75f))
                        .padding(horizontal = 9.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.AccessTime,
                        contentDescription = null,
                        tint = CreamColor,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(config.tiempo, color = Color.White, fontSize = 10.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardDark)
                    .padding(14.dp)
            ) {
                Row(verticalAlignment = Alignment.Top) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = config.nombre,
                            color = Color.White,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = config.tag,
                            color = PrimaryYellow,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("BASE", color = MutedText, fontSize = 9.sp)
                        Text(
                            text = String.format("S/ %.2f", config.precioBase),
                            color = PrimaryYellow,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = config.descripcion,
                    color = Color.LightGray,
                    fontSize = 11.sp,
                    lineHeight = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (config.opcionesUnicas.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(CardDark)
                        .padding(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = config.tituloGrupoUnico,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            modifier = Modifier.weight(1f)
                        )
                        EtiquetaProducto("ELIGE 1", Color(0xFF57401B), CreamColor)
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.Default.ExpandLess, contentDescription = null, tint = Color.White, modifier = Modifier.size(19.dp))
                    }
                    Text(text = config.subtituloGrupoUnico, color = MutedText, fontSize = 10.sp)
                    Spacer(modifier = Modifier.height(10.dp))

                    config.opcionesUnicas.forEach { opcion ->
                        key(opcion.id) {
                            OpcionSeleccion(
                                emoji = opcion.emoji,
                                nombre = opcion.nombre,
                                descripcion = opcion.descripcion,
                                seleccionada = (opcionUnicaSeleccionada == opcion.nombre),
                                redonda = true,
                                onClick = { opcionUnicaSeleccionada = opcion.nombre }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (ingredientesState.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(CardDark)
                        .padding(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "🥬 Ingredientes del producto",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(Icons.Default.ExpandLess, contentDescription = null, tint = Color.White, modifier = Modifier.size(19.dp))
                    }
                    Text("Desmarca lo que no quieras en tu bandeja", color = MutedText, fontSize = 10.sp)
                    Spacer(modifier = Modifier.height(10.dp))

                    ingredientesState.forEach { item ->
                        key(item.id) {
                            OpcionSeleccion(
                                emoji = item.emoji,
                                nombre = item.nombre,
                                descripcion = item.descripcion,
                                seleccionada = item.seleccionada,
                                redonda = false,
                                onClick = {
                                    ingredientesState = ingredientesState.map {
                                        if (it.id == item.id) it.copy(seleccionada = !it.seleccionada) else it
                                    }
                                }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (cremasState.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(CardDark)
                        .padding(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "♨ Elige tus cremas",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            modifier = Modifier.weight(1f)
                        )
                        EtiquetaProducto("GRATIS", PrimaryYellow, Color.Black)
                        Spacer(modifier = Modifier.width(6.dp))
                        EtiquetaProducto("$cremasContadas seleccionadas", Color(0xFF57401B), CreamColor)
                        Icon(Icons.Default.ExpandLess, contentDescription = null, tint = Color.White, modifier = Modifier.size(19.dp))
                    }
                    Text("Salsas artesanales para tu pedido", color = MutedText, fontSize = 10.sp)
                    Spacer(modifier = Modifier.height(10.dp))

                    cremasState.forEach { crema ->
                        key(crema.id) {
                            OpcionSeleccion(
                                emoji = crema.emoji,
                                nombre = crema.nombre,
                                descripcion = crema.descripcion,
                                seleccionada = crema.seleccionada,
                                picante = crema.esPicante,
                                redonda = false,
                                onClick = {
                                    cremasState = cremasState.map {
                                        if (it.id == crema.id) it.copy(seleccionada = !it.seleccionada) else it
                                    }
                                }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (adicionalesState.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(CardDark)
                        .padding(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "✣ ¿Deseas agregar algo más?",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(Icons.Default.ExpandLess, contentDescription = null, tint = Color.White, modifier = Modifier.size(19.dp))
                    }
                    Text("Arma tu pedido a tu gusto", color = MutedText, fontSize = 10.sp)
                    Spacer(modifier = Modifier.height(10.dp))

                    adicionalesState.forEach { extra ->
                        key(extra.id) {
                            OpcionAdicional(
                                emoji = extra.emoji,
                                nombre = extra.nombre,
                                precio = extra.precioTexto,
                                cantidad = extra.cantidad.toString(),
                                onSumar = {
                                    adicionalesState = adicionalesState.map {
                                        if (it.id == extra.id) it.copy(cantidad = it.cantidad + 1) else it
                                    }
                                },
                                onRestar = {
                                    adicionalesState = adicionalesState.map {
                                        if (it.id == extra.id && it.cantidad > 0) it.copy(cantidad = it.cantidad - 1) else it
                                    }
                                }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
            }

            Column(modifier = Modifier.padding(horizontal = 14.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = PrimaryYellow, modifier = Modifier.size(17.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Instrucciones especiales", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(80.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(CardDark)
                        .border(1.dp, Color(0xFF3B3936), RoundedCornerShape(10.dp))
                        .padding(12.dp)
                ) {
                    if (textoInstrucciones.isEmpty()) {
                        Text(
                            text = "Ej. sin cebolla, pan bien tostado, salsas aparte en potecitos...",
                            color = MutedText,
                            fontSize = 11.sp,
                            lineHeight = 16.sp
                        )
                    }
                    BasicTextField(
                        value = textoInstrucciones,
                        onValueChange = { textoInstrucciones = it },
                        textStyle = TextStyle(color = Color.White, fontSize = 11.sp),
                        modifier = Modifier.fillMaxSize()
                    )
                    Text(
                        text = "Opcional",
                        color = CreamColor,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.align(Alignment.BottomEnd)
                    )
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

private fun obtenerConfiguracionProducto(productoId: String): ProductoConfig {
    return when (productoId) {
        "2" -> ProductoConfig(
            nombre = "Salchipapa Salvaje Mixta",
            tag = "• Incluye 3 cremas",
            precioBase = 19.00,
            tiempo = "12-15 min",
            badge = "Contundente",
            descripcion = "Papas nativas fritas crujientes, hot dog ahumado en rodajas, chorizo parrillero asado y huevo montado al gustoso secreto.",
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
        else -> ProductoConfig(
            nombre = "Hamburguesa Royal Clásica",
            tag = "Receta Insignia · Carne 150g",
            precioBase = 16.50,
            tiempo = "10-12 min",
            badge = null,
            descripcion = "Carne artesanal 150g al carbón, huevo de corral frito, queso fundido, lechuga fresca y tomate con mayonesa casera.",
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

private fun obtenerCremasBase() = listOf(
    OpcionState("c1", "🥄", "Mayonesa casera", "Emulsión tradicional y pimienta negra", true),
    OpcionState("c2", "🍅", "Kétchup clásico", "Tomates maduros agridulces", true),
    OpcionState("c3", "🌶", "Ají pollero tradicional", "Con huacatay y galleta secreta", false, esPicante = true),
    OpcionState("c4", "♨", "Mostaza clásica", "Sabor intenso tradicional", false),
    OpcionState("c5", "🍶", "Salsa Golf", "Clásica mezcla cremosa balanceada", false)
)

@Composable
private fun EtiquetaProducto(texto: String, fondo: Color, textoColor: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(fondo)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(text = texto, color = textoColor, fontSize = 8.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
private fun OpcionSeleccion(
    emoji: String,
    nombre: String,
    descripcion: String,
    seleccionada: Boolean,
    picante: Boolean = false,
    redonda: Boolean = false,
    onClick: () -> Unit = {}
) {
    val forma = if (redonda) CircleShape else RoundedCornerShape(5.dp)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 6.dp)
            .clip(RoundedCornerShape(9.dp))
            .background(ItemDark)
            .clickable { onClick() }
            .padding(horizontal = 9.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF1D1C1A)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = emoji, fontSize = 17.sp)
        }
        Spacer(modifier = Modifier.width(9.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = nombre,
                    color = CreamColor,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (picante) {
                    Spacer(modifier = Modifier.width(5.dp))
                    EtiquetaProducto("PICANTE", SecondaryRed, Color.White)
                }
            }
            Text(text = descripcion, color = MutedText, fontSize = 9.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Box(
            modifier = Modifier
                .size(18.dp)
                .clip(forma)
                .background(if (seleccionada) CreamColor else Color.Transparent)
                .border(1.dp, if (seleccionada) CreamColor else Color.Gray, forma)
        )
    }
}

@Composable
private fun OpcionAdicional(
    emoji: String,
    nombre: String,
    precio: String,
    cantidad: String,
    onSumar: () -> Unit = {},
    onRestar: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 7.dp)
            .clip(RoundedCornerShape(9.dp))
            .background(ItemDark)
            .padding(horizontal = 9.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF1D1C1A)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = emoji, fontSize = 17.sp)
        }
        Spacer(modifier = Modifier.width(9.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = nombre,
                color = CreamColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(text = precio, color = PrimaryYellow, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(7.dp))
                .background(Color(0xFF1C1B19))
                .padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.Remove,
                contentDescription = "Restar",
                tint = MutedText,
                modifier = Modifier
                    .size(17.dp)
                    .clickable { onRestar() }
            )
            Text(
                text = cantidad,
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 9.dp)
            )
            Icon(
                Icons.Default.Add,
                contentDescription = "Sumar",
                tint = CreamColor,
                modifier = Modifier
                    .size(17.dp)
                    .clickable { onSumar() }
            )
        }
    }
}

@Composable
private fun BarraInferiorPersonalizar(
    cantidad: Int,
    precioTotalTexto: String,
    onSumar: () -> Unit,
    onRestar: () -> Unit,
    onAgregarClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFF1B1A18),
        shadowElevation = 12.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 12.dp, vertical = 9.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(9.dp))
                    .background(CardDark)
                    .padding(horizontal = 8.dp, vertical = 9.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Remove,
                    contentDescription = "Restar",
                    tint = MutedText,
                    modifier = Modifier
                        .size(17.dp)
                        .clickable { onRestar() }
                )
                Text(
                    text = "$cantidad",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp)
                )
                Icon(
                    Icons.Default.Add,
                    contentDescription = "Sumar",
                    tint = Color.White,
                    modifier = Modifier
                        .size(17.dp)
                        .clickable { onSumar() }
                )
            }

            Spacer(modifier = Modifier.width(9.dp))

            Row(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(PrimaryYellow)
                    .clickable { onAgregarClick() }
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ShoppingBag, contentDescription = null, tint = Color.Black, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(7.dp))
                    Text("Agregar al pedido", color = Color.Black, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                }
                Text(text = precioTotalTexto, color = Color.Black, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}