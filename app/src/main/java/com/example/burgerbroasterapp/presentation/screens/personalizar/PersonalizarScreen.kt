package com.example.burgerbroasterapp.presentation.screens.personalizar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.burgerbroasterapp.presentation.common.CargandoScreen
import com.example.burgerbroasterapp.presentation.common.EtiquetaProducto
import com.example.burgerbroasterapp.presentation.common.OpcionAdicional
import com.example.burgerbroasterapp.presentation.common.OpcionSeleccion
import com.example.burgerbroasterapp.presentation.event.UiEvent
import com.example.burgerbroasterapp.ui.theme.CardDark
import com.example.burgerbroasterapp.ui.theme.CreamSand
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.MutedText
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SecondaryRed
import java.util.Locale

@Composable
fun PersonalizarScreen(
    viewModel: PersonalizarViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit = {}
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val producto = state.producto

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is UiEvent.ShowSnackbar -> snackbarHostState.showSnackbar(event.message)
                is UiEvent.NavigateBack -> onNavigateBack()
            }
        }
    }

    if (state.isLoading || producto == null) {
        CargandoScreen()
        return
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(top = 12.dp, bottom = 95.dp)
        ) {
            // 1. IMAGEN DEL PRODUCTO
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .padding(horizontal = 10.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFF51402C),
                                Color(0xFF211D19),
                                Color(0xFF171614)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "🍔 🧀 🥓",
                    fontSize = 64.sp
                )

                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    EtiquetaProducto("CLÁSICA", PrimaryYellow, Color.Black)
                    EtiquetaProducto("AL CARBÓN", SecondaryRed, Color.White)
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
                        tint = CreamSand,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = producto.tiempoPreparacion,
                        color = Color.White,
                        fontSize = 10.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 2. INFORMACIÓN DEL PRODUCTO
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
                            text = producto.nombre,
                            color = Color.White,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = producto.subtitulo,
                            color = PrimaryYellow,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "BASE",
                            color = MutedText,
                            fontSize = 9.sp
                        )
                        Text(
                            text = state.precioBaseFormateado,
                            color = PrimaryYellow,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = producto.descripcion,
                    color = Color.LightGray,
                    fontSize = 11.sp,
                    lineHeight = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 3. PUNTO DE LA CARNE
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
                        text = "🥩 Punto de la carne",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        modifier = Modifier.weight(1f)
                    )
                    EtiquetaProducto("ELIGE 1", Color(0xFF57401B), CreamSand)
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        Icons.Default.ExpandLess,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(19.dp)
                    )
                }

                Text(
                    text = "¿Cómo te gusta tu carne al carbón?",
                    color = MutedText,
                    fontSize = 10.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                producto.puntosCarne.forEach { opcion ->
                    OpcionSeleccion(
                        emoji = opcion.emoji,
                        nombre = opcion.nombre,
                        descripcion = opcion.descripcion,
                        seleccionada = opcion.seleccionado,
                        redonda = true,
                        onClick = { viewModel.seleccionarPuntoCarne(opcion.id) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4. INGREDIENTES DE LA HAMBURGUESA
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
                        text = "🥬 Ingredientes de tu hamburguesa",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        Icons.Default.ExpandLess,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(19.dp)
                    )
                }

                Text(
                    text = "Desmarca lo que no quieras en tu bandeja",
                    color = MutedText,
                    fontSize = 10.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                producto.ingredientes.forEach { ingrediente ->
                    OpcionSeleccion(
                        emoji = ingrediente.emoji,
                        nombre = ingrediente.nombre,
                        descripcion = ingrediente.descripcion,
                        seleccionada = ingrediente.seleccionado,
                        onClick = { viewModel.alternarIngrediente(ingrediente.id) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 5. SALSAS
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
                    EtiquetaProducto("${state.cremasSeleccionadasCount} seleccionadas", Color(0xFF57401B), CreamSand)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        Icons.Default.ExpandLess,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(19.dp)
                    )
                }

                Text(
                    text = "Salsas artesanales para tu hamburguesa",
                    color = MutedText,
                    fontSize = 10.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                producto.cremas.forEach { crema ->
                    OpcionSeleccion(
                        emoji = crema.emoji,
                        nombre = crema.nombre,
                        descripcion = crema.descripcion,
                        seleccionada = crema.seleccionado,
                        picante = crema.picante,
                        onClick = { viewModel.alternarCrema(crema.id) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 6. EXTRAS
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
                    Icon(
                        Icons.Default.ExpandLess,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(19.dp)
                    )
                }

                Text(
                    text = "Arma tu hamburguesa a tu gusto",
                    color = MutedText,
                    fontSize = 10.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                producto.extras.forEach { extra ->
                    OpcionAdicional(
                        emoji = extra.emoji,
                        nombre = extra.nombre,
                        precio = String.format(Locale.US, "+S/ %.2f", extra.precio),
                        cantidad = extra.cantidad.toString(),
                        onDisminuir = { viewModel.disminuirExtra(extra.id) },
                        onAumentar = { viewModel.aumentarExtra(extra.id) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 7. INSTRUCCIONES ESPECIALES
            Column(modifier = Modifier.padding(horizontal = 14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Info,
                            contentDescription = null,
                            tint = PrimaryYellow,
                            modifier = Modifier.size(17.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "Instrucciones especiales",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = "Opcional",
                        color = CreamSand,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = state.instruccionesEspeciales,
                    onValueChange = { viewModel.actualizarInstrucciones(it) },
                    placeholder = {
                        Text(
                            text = "Ej. sin cebolla, pan bien tostado, salsas aparte en potecitos...",
                            color = MutedText,
                            fontSize = 11.sp,
                            lineHeight = 16.sp
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(85.dp),
                    shape = RoundedCornerShape(10.dp),
                    textStyle = LocalTextStyle.current.copy(color = Color.White, fontSize = 12.sp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = CardDark,
                        unfocusedContainerColor = CardDark,
                        focusedBorderColor = PrimaryYellow,
                        unfocusedBorderColor = Color(0xFF3B3936),
                        cursorColor = PrimaryYellow
                    )
                )
            }
        }

        // === BARRA INFERIOR FIJA ===
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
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
                        contentDescription = null,
                        tint = MutedText,
                        modifier = Modifier
                            .size(18.dp)
                            .clickable { viewModel.disminuirCantidad() }
                    )
                    Text(
                        text = state.cantidad.toString(),
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp)
                    )
                    Icon(
                        Icons.Default.Add,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier
                            .size(18.dp)
                            .clickable { viewModel.aumentarCantidad() }
                    )
                }

                Spacer(modifier = Modifier.width(9.dp))

                Row(
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(PrimaryYellow)
                        .clickable { viewModel.agregarAlPedido() }
                        .padding(horizontal = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.ShoppingBag,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(7.dp))
                        Text(
                            text = "Agregar al pedido",
                            color = Color.Black,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    Text(
                        text = state.precioTotalFormateado,
                        color = Color.Black,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 76.dp)
        )
    }
}