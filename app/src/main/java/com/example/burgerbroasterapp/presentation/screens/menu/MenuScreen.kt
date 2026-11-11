package com.example.burgerbroasterapp.presentation.screens.menu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.R
import com.example.burgerbroasterapp.domain.model.Producto
import com.example.burgerbroasterapp.presentation.common.AppBottomBar
import com.example.burgerbroasterapp.presentation.common.ProductCard
import com.example.burgerbroasterapp.presentation.navigation.RutasNav
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SecondaryRed
import com.example.burgerbroasterapp.ui.theme.SurfaceDark


@Composable
fun MenuScreen(
    onNavigateToPersonalizar: (String) -> Unit = {},
    onNavigateToRoute: (String) -> Unit = {}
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

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DarkBackground,
        bottomBar = {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Carrito flotante VER BANDEJA
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    color = PrimaryYellow,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Badge(containerColor = Color.Black) {
                                Text("2", color = Color.White, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "VER BANDEJA",
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                                Text(
                                    text = "2 ítems listos para recojo",
                                    color = Color.Black.copy(alpha = 0.7f),
                                    fontSize = 10.sp
                                )
                            }
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "S/ 35.50",
                                color = Color.Black,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                Icons.Default.ArrowForward,
                                contentDescription = null,
                                tint = Color.Black
                            )
                        }
                    }
                }

                // Barra de navegación inferior
                AppBottomBar(
                    currentRoute = RutasNav.Menu.ruta,
                    onItemSelected = { item ->
                        onNavigateToRoute(item.route)
                    }
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp)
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
                        onPersonalizarClick = { onNavigateToPersonalizar(producto.id) }
                    )
                }
            }
        }
    }
}