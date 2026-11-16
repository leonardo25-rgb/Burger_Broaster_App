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
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.R
import com.example.burgerbroasterapp.domain.model.Producto
import com.example.burgerbroasterapp.presentation.common.ProductCard
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SecondaryRed
import com.example.burgerbroasterapp.ui.theme.SurfaceDark

private data class CategoriaItem(
    val nombre: String,
    val iconRes: Int
)

@Composable
fun MenuScreen(
    onNavigateToPersonalizar: () -> Unit = {},
    onVerBandejaClick: () -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var categoriaSeleccionada by remember { mutableStateOf("Todos") }

    val listaProductos = remember {
        listOf(
            Producto(
                id = "1",
                nombre = "Hamburguesa Royal Clásica",
                descripcion = "Carne artesanal 150g al carbón, huevo de corral frito, queso fundido, lechuga fresca y tomate con mayonesa casera.",
                precio = "S/ 16.50",
                tiempoPreparacion = "10-12 min",
                tagDetalle = "• Carne 150g",
                badgeEtiqueta = "La Favorita",
                imagenResId = R.drawable.hamburguesa_royal_clasica
            ),
            Producto(
                id = "2",
                nombre = "Salchipapa Salvaje Mixta",
                descripcion = "Papas nativas fritas crujientes, hot dog ahumado en rodajas, chorizo parrillero asado y huevo montado al...",
                precio = "S/ 19.00",
                tiempoPreparacion = "12-15 min",
                tagDetalle = "• Incluye 3 cremas",
                badgeEtiqueta = "Contundente",
                imagenResId = R.drawable.salchipapa_salvaje_mixta
            ),
            Producto(
                id = "3",
                nombre = "Combo 1/4 Pollo Broaster Crujiente",
                descripcion = "Pierna o encuentro con rebozado secreto ultra crocante, generosa porción de papas fritas y ensalada fresca clásica.",
                precio = "S/ 18.50",
                tiempoPreparacion = "15 min",
                tagDetalle = "• Elige tu presa",
                badgeEtiqueta = "Súper Crocante",
                imagenResId = R.drawable.combo_pollo_broaster_crujiente
            ),
            Producto(
                id = "4",
                nombre = "Hamburguesa Doble Smash con Tocino",
                descripcion = "Doble carne smash caramelizada en plancha de hierro, doble cheddar fundido, tocino crocante y salsa ahumada...",
                precio = "S/ 22.00",
                tiempoPreparacion = "10-12 min",
                tagDetalle = "• Smash 2x100g",
                badgeEtiqueta = "Top Smash",
                imagenResId = R.drawable.hamburguesa_doble_smash_con_tocino
            ),
            Producto(
                id = "5",
                nombre = "Salchipapa Clásica Porteña",
                descripcion = "Papas amarillas crocantes cortadas a mano, doble porción de hot dog vienesa y tu selección de cremas artesanales.",
                precio = "S/ 13.00",
                tiempoPreparacion = "8-10 min",
                tagDetalle = "• Clásico de barrio",
                badgeEtiqueta = "Económica",
                imagenResId = R.drawable.salchipapa_clasica_portena
            )
        )
    }

    // Lista filtrada en vivo por categoría y texto de búsqueda
    val productosFiltrados = remember(searchQuery, categoriaSeleccionada) {
        val queryLimpio = searchQuery.trim()
        listaProductos.filter { producto ->
            val coincideCategoria = when (categoriaSeleccionada) {
                "Todos" -> true
                "Hamburguesas" -> producto.nombre.contains("Hamburguesa", ignoreCase = true)
                "Salchipapas" -> producto.nombre.contains("Salchipapa", ignoreCase = true)
                else -> true
            }

            val coincideBusqueda = queryLimpio.isEmpty() ||
                    producto.nombre.contains(queryLimpio, ignoreCase = true) ||
                    producto.descripcion.contains(queryLimpio, ignoreCase = true)

            coincideCategoria && coincideBusqueda
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 100.dp)
        ) {
            // 1. Banner Promocional
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFF9E0D12),
                                    Color(0xFF241F1C)
                                )
                            )
                        )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(52.dp)
                                .background(PrimaryYellow, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_store),
                                contentDescription = "Tienda",
                                tint = Color(0xFF1E1E1E),
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .background(Color(0xFFFFECCC), RoundedCornerShape(6.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "EXPRESS",
                                        color = Color(0xFF5A3800),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "¡Pide y recoge sin colas!",
                                    color = Color(0xFFFDBA74),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Exclusivo para recojo en tienda",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Tu pedido listo y calientito directo al mostrador",
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            // 3. Barra de búsqueda funcional
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    singleLine = true,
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
                            contentDescription = "Buscar",
                            tint = Color.Gray
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Limpiar búsqueda",
                                    tint = Color.Gray
                                )
                            }
                        }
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

            // 4. Categorías deslizables funcionales
            item {
                val categorias = listOf(
                    CategoriaItem("Todos", R.drawable.ic_restaurant),
                    CategoriaItem("Hamburguesas", R.drawable.ic_burger),
                    CategoriaItem("Salchipapas", R.drawable.ic_fries)
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(categorias) { cat ->
                        val esSeleccionado = cat.nombre == categoriaSeleccionada
                        FilterChip(
                            selected = esSeleccionado,
                            onClick = { categoriaSeleccionada = cat.nombre },
                            label = { Text(cat.nombre, fontWeight = FontWeight.Bold) },
                            leadingIcon = {
                                Icon(
                                    painter = painterResource(id = cat.iconRes),
                                    contentDescription = cat.nombre,
                                    modifier = Modifier.size(18.dp)
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PrimaryYellow,
                                selectedLabelColor = Color.Black,
                                selectedLeadingIconColor = Color.Black,
                                containerColor = SurfaceDark,
                                labelColor = Color.White,
                                iconColor = Color.White
                            )
                        )
                    }
                }
            }

            // 5. Lista de productos filtrados o mensaje si no hay coincidencias
            if (productosFiltrados.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 40.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "No encontramos platos para \"$searchQuery\"",
                            color = Color.White,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Prueba buscando otra palabra o cambia la categoría.",
                            color = Color.Gray,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                items(
                    items = productosFiltrados,
                    key = { it.id }
                ) { producto ->
                    ProductCard(
                        producto = producto,
                        onPersonalizarClick = onNavigateToPersonalizar
                    )
                }
            }
        }

        // Botón flotante "VER BANDEJA"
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(modifier = Modifier.size(44.dp)) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .align(Alignment.BottomStart)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(id = R.drawable.ic_shopping_bag),
                                contentDescription = null,
                                modifier = Modifier.size(22.dp),
                                tint = PrimaryYellow
                            )
                        }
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

                    Column(verticalArrangement = Arrangement.Center) {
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