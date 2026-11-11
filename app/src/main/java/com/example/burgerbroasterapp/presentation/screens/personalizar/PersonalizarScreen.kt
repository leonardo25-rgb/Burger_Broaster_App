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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.burgerbroasterapp.presentation.common.EtiquetaProducto
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SecondaryRed
import com.example.burgerbroasterapp.ui.theme.SurfaceDark

private val ItemDark = Color(0xFF282624)
private val MutedText = Color(0xFFAAA7A0)
private val CreamColor = Color(0xFFFFECCC)
private val DarkCreamText = Color(0xFF5A3800)

@Composable
fun PersonalizarScreen(
    productoId: String = "1",
    onBack: () -> Unit = {},
    onAgregarAlPedido: () -> Unit = {},
    viewModel: PersonalizarViewModel = viewModel()
) {
    LaunchedEffect(productoId) {
        viewModel.cargarProducto(productoId)
    }

    val uiState by viewModel.uiState.collectAsState()
    val config = uiState.config ?: return

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DarkBackground,
        bottomBar = {
            BarraInferiorPersonalizar(
                cantidad = uiState.cantidadProducto,
                precioTotalTexto = String.format("S/ %.2f", uiState.precioTotalCalculado),
                onSumar = { viewModel.incrementarCantidad() },
                onRestar = { viewModel.decrementarCantidad() },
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
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.weight(1f)
                )
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(CreamColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Usuario",
                        tint = Color(0xFF1E1E1E),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        brush = Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xFF9E0D12),
                                Color(0xFF241F1C)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = config.imagenResId),
                    contentDescription = config.nombre,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    EtiquetaProducto("ESPECIAL", CreamColor, DarkCreamText)
                    config.badge?.let { badge ->
                        EtiquetaProducto(badge, Color(0xFFE53935), Color.White)
                    }
                }
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(12.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.Black.copy(alpha = 0.75f))
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.AccessTime,
                        contentDescription = null,
                        tint = PrimaryYellow,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(config.tiempo, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(SurfaceDark)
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
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text("BASE", color = Color.White.copy(alpha = 0.6f), fontSize = 9.sp)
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
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 11.sp,
                    lineHeight = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (config.opcionesUnicas.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceDark)
                        .padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = config.tituloGrupoUnico,
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            modifier = Modifier.weight(1f)
                        )
                        EtiquetaProducto("ELIGE 1", CreamColor, DarkCreamText)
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
                                seleccionada = (uiState.opcionUnicaSeleccionada == opcion.nombre),
                                redonda = true,
                                onClick = { viewModel.seleccionarOpcionUnica(opcion.nombre) }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (uiState.ingredientesState.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceDark)
                        .padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "🥬 Ingredientes del producto",
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(Icons.Default.ExpandLess, contentDescription = null, tint = Color.White, modifier = Modifier.size(19.dp))
                    }
                    Text("Desmarca lo que no quieras en tu bandeja", color = MutedText, fontSize = 10.sp)
                    Spacer(modifier = Modifier.height(10.dp))

                    uiState.ingredientesState.forEach { item ->
                        key(item.id) {
                            OpcionSeleccion(
                                emoji = item.emoji,
                                nombre = item.nombre,
                                descripcion = item.descripcion,
                                seleccionada = item.seleccionada,
                                redonda = false,
                                onClick = { viewModel.toggleIngrediente(item.id) }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (uiState.cremasState.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceDark)
                        .padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "♨ Elige tus cremas",
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            modifier = Modifier.weight(1f)
                        )
                        EtiquetaProducto("GRATIS", PrimaryYellow, Color.Black)
                        Spacer(modifier = Modifier.width(6.dp))
                        EtiquetaProducto("${uiState.cremasContadas} seleccionadas", CreamColor, DarkCreamText)
                        Icon(Icons.Default.ExpandLess, contentDescription = null, tint = Color.White, modifier = Modifier.size(19.dp))
                    }
                    Text("Salsas artesanales para tu pedido", color = MutedText, fontSize = 10.sp)
                    Spacer(modifier = Modifier.height(10.dp))

                    uiState.cremasState.forEach { crema ->
                        key(crema.id) {
                            OpcionSeleccion(
                                emoji = crema.emoji,
                                nombre = crema.nombre,
                                descripcion = crema.descripcion,
                                seleccionada = crema.seleccionada,
                                picante = crema.esPicante,
                                redonda = false,
                                onClick = { viewModel.toggleCrema(crema.id) }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }

            if (uiState.adicionalesState.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(SurfaceDark)
                        .padding(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "✣ ¿Deseas agregar algo más?",
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(Icons.Default.ExpandLess, contentDescription = null, tint = Color.White, modifier = Modifier.size(19.dp))
                    }
                    Text("Arma tu pedido a tu gusto", color = MutedText, fontSize = 10.sp)
                    Spacer(modifier = Modifier.height(10.dp))

                    uiState.adicionalesState.forEach { extra ->
                        key(extra.id) {
                            OpcionAdicional(
                                emoji = extra.emoji,
                                nombre = extra.nombre,
                                precio = extra.precioTexto,
                                cantidad = extra.cantidad.toString(),
                                onSumar = { viewModel.incrementarAdicional(extra.id) },
                                onRestar = { viewModel.decrementarAdicional(extra.id) }
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
            }

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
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
                        .clip(RoundedCornerShape(12.dp))
                        .background(SurfaceDark)
                        .border(1.dp, Color(0xFF3B3936), RoundedCornerShape(12.dp))
                        .padding(12.dp)
                ) {
                    if (uiState.textoInstrucciones.isEmpty()) {
                        Text(
                            text = "Ej. sin cebolla, pan bien tostado, salsas aparte en potecitos...",
                            color = MutedText,
                            fontSize = 11.sp,
                            lineHeight = 16.sp
                        )
                    }
                    BasicTextField(
                        value = uiState.textoInstrucciones,
                        onValueChange = { viewModel.actualizarInstrucciones(it) },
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
                .background(Color(0xFF1E1E1E)),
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
                .background(if (seleccionada) PrimaryYellow else Color.Transparent)
                .border(1.dp, if (seleccionada) PrimaryYellow else Color.Gray, forma)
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
                .background(Color(0xFF1E1E1E)),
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
                .background(Color(0xFF1E1E1E))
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
                tint = PrimaryYellow,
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
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(SurfaceDark)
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

            Spacer(modifier = Modifier.width(10.dp))

            Card(
                colors = CardDefaults.cardColors(containerColor = PrimaryYellow),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clickable { onAgregarClick() }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .background(Color(0xFF1E1E1E), RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Default.ShoppingBag,
                                contentDescription = null,
                                tint = PrimaryYellow,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Agregar al pedido",
                            color = Color.Black,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    Text(
                        text = precioTotalTexto,
                        color = Color.Black,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }
    }
}