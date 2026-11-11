package com.example.burgerbroasterapp.presentation.screens.menu

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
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

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DarkBackground,
        bottomBar = {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Carrito flotante VER BANDEJA
                Card(
                    colors = CardDefaults.cardColors(containerColor = PrimaryYellow),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            // BOX de la bolsa negra y badge rojo
                            Box(modifier = Modifier.size(48.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(42.dp)
                                        .align(Alignment.BottomStart)
                                        .background(Color(0xFF1E1E1E), RoundedCornerShape(10.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        painter = painterResource(id = R.drawable.ic_shopping_bag),
                                        contentDescription = "Bolsa",
                                        tint = PrimaryYellow,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .size(20.dp)
                                        .align(Alignment.TopEnd)
                                        .background(Color(0xFFE53935), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "2",
                                        color = Color.White,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(10.dp))

                            // Textos de la bandeja
                            Column {
                                Text(
                                    text = "VER BANDEJA",
                                    color = Color.Black,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 13.sp
                                )
                                Text(
                                    text = "2 ítems listos para recojo",
                                    color = Color.Black.copy(alpha = 0.7f),
                                    fontSize = 10.sp,
                                    maxLines = 1
                                )
                            }
                        }
                        // SECCIÓN DERECHA: Precio + Flecha
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "Total",
                                    color = Color.Black.copy(alpha = 0.7f),
                                    fontSize = 10.sp
                                )
                                Text(
                                    text = "S/ 35.50",
                                    color = Color.Black,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontSize = 15.sp
                                )
                            }

                            Spacer(modifier = Modifier.width(10.dp))

                            // Círculo negro con la flecha
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(Color(0xFF1E1E1E), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ArrowForward,
                                    contentDescription = "Ir al carrito",
                                    tint = PrimaryYellow,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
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
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        // SECCIÓN IZQUIERDA: Logo + Textos
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            // Logo del negocio
                            Image(
                                painter = painterResource(id = R.drawable.logo),
                                contentDescription = "Logo",
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.width(12.dp))

                            // Textos
                            Column {
                                Text(
                                    text = "Menu",
                                    color = Color.White,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )

                                Spacer(modifier = Modifier.height(2.dp))

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    // Puntito amarillo
                                    Box(
                                        modifier = Modifier
                                            .size(8.dp)
                                            .background(Color(0xFFFACC15), CircleShape) // PrimaryYellow
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "Recojo en Local - Mostrador Central (15-20 min)",
                                        color = Color.White.copy(alpha = 0.7f),
                                        fontSize = 12.sp,
                                        maxLines = 1 // Mantiene el texto en una sola línea como en el diseño
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        // SECCIÓN DERECHA: Icono de Perfil
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .background(Color(0xFFFFECCC), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Person,
                                contentDescription = "Perfil de usuario",
                                tint = Color(0xFF1E1E1E),
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }

                // 2. Banner Promocional
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .clip(RoundedCornerShape(16.dp)) // Esto le da los bordes redondeados
                            .background(
                                brush = Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xFF9E0D12), // Rojo fuerte izquierdo
                                        Color(0xFF241F1C)  // Oscuro derecho
                                    )
                                )
                            )
                            .padding(16.dp) // Espaciado interno para el contenido
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Círculo amarillo con el icono de la tienda
                            Box(
                                modifier = Modifier
                                    .size(52.dp)
                                    .background(Color(0xFFFACC15), CircleShape),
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

                            // Textos del banner
                            Column {
                                // Fila superior: Etiqueta EXPRESS + Texto naranja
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

                                // Título Principal
                                Text(
                                    text = "Exclusivo para recojo en tienda",
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )

                                Spacer(modifier = Modifier.height(2.dp))

                                // Subtítulo
                                Text(
                                    text = "Tu pedido listo y calientito directo al mostrador",
                                    color = Color.White.copy(alpha = 0.8f),
                                    fontSize = 12.sp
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
                    data class CategoriaItem(val nombre: String, val iconRes: Int)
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