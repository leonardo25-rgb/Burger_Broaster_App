package com.example.burgerbroasterapp.presentation.screens.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.R
import com.example.burgerbroasterapp.domain.model.Producto
import com.example.burgerbroasterapp.presentation.common.ProductCard
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SecondaryRed
import com.example.burgerbroasterapp.ui.theme.SurfaceDark

@Composable
fun MenuScreen(
    onNavigateToPersonalizar: () -> Unit = {},
    onVerBandejaClick: () -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var categoriaSeleccionada by remember { mutableStateOf("Todos") }

    val listaProductos = listOf(
        Producto(
            id = "1",
            nombre = "Hamburguesa Royal Clásica",
            descripcion = "Carne artesanal 150g al carbón, huevo de corral frito, queso fundido, lechuga fresca y tomate con mayonesa casera.",
            precio = "S/ 16.50",
            tiempoPreparacion = "10-12 min",
            tagDetalle = "• Carne 150g",
            badgeEtiqueta = null,
            imagenResId = R.drawable.logo
        ),
        Producto(
            id = "2",
            nombre = "Salchipapa Salvaje Mixta",
            descripcion = "Papas nativas fritas crujientes, hot dog ahumado en rodajas, chorizo parrillero asado y huevo montado al...",
            precio = "S/ 19.00",
            tiempoPreparacion = "12-15 min",
            tagDetalle = "• Incluye 3 cremas",
            badgeEtiqueta = "Contundente",
            imagenResId = R.drawable.logo
        ),
        Producto(
            id = "3",
            nombre = "Combo 1/4 Pollo Broaster Crujiente",
            descripcion = "Pierna o encuentro con rebozado secreto ultra crocante, generosa porción de papas fritas y ensalada fresca clásica.",
            precio = "S/ 18.50",
            tiempoPreparacion = "15 min",
            tagDetalle = "• Elige tu presa",
            badgeEtiqueta = "Súper Crocante",
            imagenResId = R.drawable.logo
        ),
        Producto(
            id = "4",
            nombre = "Hamburguesa Doble Smash con Tocino",
            descripcion = "Doble carne smash caramelizada en plancha de hierro, doble cheddar fundido, tocino crocante y salsa ahumada...",
            precio = "S/ 22.00",
            tiempoPreparacion = "10-12 min",
            tagDetalle = "• Smash 2x100g",
            badgeEtiqueta = "Top Smash",
            imagenResId = R.drawable.logo
        )
    )

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // Contenido principal con scroll
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 100.dp) // Espacio para que el botón flotante no tape el último producto
        ) {
            // 1. Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Menu",
                            color = Color.White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(
                                color = PrimaryYellow,
                                shape = RoundedCornerShape(50),
                                modifier = Modifier.size(8.dp)
                            ) {}
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Recojo en Local - Mostrador Central",
                                color = Color.Gray,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            // 2. Banner Promocional
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = SecondaryRed),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.ShoppingBag,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Exclusivo para recojo en tienda",
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Text(
                                text = "Tu pedido listo y calentito directo al mostrador",
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }

            // 3. Barra de búsqueda
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            "¿Qué se te antoja hoy? (ej. Tocino, Broaster...)",
                            color = Color.Gray,
                            fontSize = 12.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = Color.Gray
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = SurfaceDark,
                        unfocusedContainerColor = SurfaceDark,
                        focusedBorderColor = PrimaryYellow,
                        unfocusedBorderColor = Color.Transparent,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    )
                )
            }

            // 4. Categorías deslizables
            item {
                val categorias = listOf("🍔 Todos", "🍔 Hamburguesas", "🍟 Salchipapas")
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categorias) { cat ->
                        val esSeleccionado = cat.contains(categoriaSeleccionada) || (cat.contains("Todos") && categoriaSeleccionada == "Todos")
                        FilterChip(
                            selected = esSeleccionado,
                            onClick = { categoriaSeleccionada = cat },
                            label = { Text(cat, fontWeight = FontWeight.Bold) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PrimaryYellow,
                                selectedLabelColor = Color.Black,
                                containerColor = SurfaceDark,
                                labelColor = Color.White
                            )
                        )
                    }
                }
            }

            // 5. Lista de productos
            items(listaProductos) { producto ->
                ProductCard(
                    producto = producto,
                    onPersonalizarClick = onNavigateToPersonalizar
                )
            }
        }

        // Botón flotante "VER BANDEJA" estilo Stitch
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .clickable { onVerBandejaClick() },
            color = PrimaryYellow,
            shape = RoundedCornerShape(16.dp),
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Lado izquierdo: Icono de bolsa oscuro con badge de notificación rojo
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier.size(44.dp)
                    ) {
                        // Cuadrado negro redondeado con icono de bolsa
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .align(Alignment.BottomStart)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShoppingBag,
                                contentDescription = null,
                                tint = PrimaryYellow,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        // Badge rojo con el número "2" arriba a la derecha del cuadradito
                        Surface(
                            modifier = Modifier.align(Alignment.TopEnd),
                            color = SecondaryRed,
                            shape = CircleShape
                        ) {
                            Text(
                                text = "2",
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                            )
                        }
                    }

                    // Textos centrales: Título y descripción
                    Column(
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "VER BANDEJA",
                            color = Color.Black,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 13.sp,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "2 ítems listos para recojo",
                            color = Color.Black.copy(alpha = 0.75f),
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                // Lado derecho: Etiqueta "Total" pequeña, precio y botón circular con flecha
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.End,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Total",
                            color = Color.Black.copy(alpha = 0.7f),
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = "S/ 35.50",
                            color = Color.Black,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            lineHeight = 16.sp
                        )
                    }

                    // Botón circular negro con flecha amarilla
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color.Black),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowForward,
                            contentDescription = null,
                            tint = PrimaryYellow,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}