package com.example.burgerbroasterapp.presentation.screens.personalizar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SecondaryRed
import com.example.burgerbroasterapp.ui.theme.SurfaceDark

private val CardDark = Color(0xFF242321)
private val ItemDark = Color(0xFF302F2D)
private val MutedText = Color(0xFFAAA7A0)
private val CreamColor = Color(0xFFFFDCA0)

@Composable
fun PersonalizarScreen() {

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DarkBackground,
        bottomBar = {
            BarraInferiorPersonalizar()
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {

            // 1. ENCABEZADO
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Regresar",
                    tint = Color.White,
                    modifier = Modifier.size(25.dp)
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

            // 2. IMAGEN DEL PRODUCTO
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .padding(horizontal = 10.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        brush = androidx.compose.ui.graphics.Brush.verticalGradient(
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
                    text = "🍟 🍗 🍳",
                    fontSize = 64.sp
                )

                Row(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    EtiquetaProducto("MÁS PEDIDO", PrimaryYellow, Color.Black)
                    EtiquetaProducto("EXTRA CROCANTE", SecondaryRed, Color.White)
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

                    Text(
                        "12-15 min",
                        color = Color.White,
                        fontSize = 10.sp
                    )
                }
            }

            // 3. INFORMACIÓN DEL PRODUCTO
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardDark)
                    .padding(14.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.Top
                ) {

                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "Salchipapa Salvaje",
                            color = Color.White,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.ExtraBold
                        )

                        Text(
                            text = "Receta Insignia · Porción Generosa",
                            color = PrimaryYellow,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Column(
                        horizontalAlignment = Alignment.End
                    ) {
                        Text(
                            text = "BASE",
                            color = MutedText,
                            fontSize = 9.sp
                        )

                        Text(
                            text = "S/ 19.00",
                            color = PrimaryYellow,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Cama colosal de papas nativas fritas en doble cocción, hot dog ahumado tipo frankfurter en rodajas doradas al wok, y jugosos trozos de pollo broaster mega crocante desmenuzado a mano.",
                    color = Color.LightGray,
                    fontSize = 11.sp,
                    lineHeight = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 4. SECCIÓN DE SALSAS
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardDark)
                    .padding(10.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "♨ Elige tus cremas",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp,
                        modifier = Modifier.weight(1f)
                    )

                    EtiquetaProducto("GRATIS", PrimaryYellow, Color.Black)

                    Spacer(modifier = Modifier.width(6.dp))

                    EtiquetaProducto("3 seleccionadas", Color(0xFF57401B), CreamColor)

                    Icon(
                        Icons.Default.ExpandLess,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(19.dp)
                    )
                }

                Text(
                    text = "Salsas artesanales para acompañar",
                    color = MutedText,
                    fontSize = 10.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                OpcionSalsa("🥄", "Mayonesa casera", "Emulsión tradicional y pimienta negra", true)
                OpcionSalsa("🍅", "Kétchup clásico", "Tomates maduros agridulces", true)
                OpcionSalsa("🌶", "Ají pollero tradicional", "Con huacatay y galleta secreta", true, true)
                OpcionSalsa("♨", "Mostaza clásica", "Sabor intenso tradicional", false)
                OpcionSalsa("🌿", "Crema de aceituna", "Aceituna botija peruana licuada", false)
                OpcionSalsa("🌱", "Tártara con finas hierbas", "Cebollita china, perejil y huevo picado", false)
                OpcionSalsa("🍶", "Salsa Golf", "Clásica mezcla cremosa balanceada", false)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 5. INGREDIENTES ADICIONALES
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardDark)
                    .padding(10.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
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
                    text = "Eleva el nivel de tu bandeja",
                    color = MutedText,
                    fontSize = 10.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                OpcionAdicional("🍳", "Huevo frito montado", "+S/ 2.50", "1")
                OpcionAdicional("🧀", "Queso cheddar fundido", "+S/ 3.00", "0")
                OpcionAdicional("🥓", "Tocino extra crocante", "+S/ 4.00", "1")
                OpcionAdicional("🍌", "Plátano maduro frito", "+S/ 2.50", "1")
                OpcionAdicional("🍟", "Extra papas fritas", "+S/ 5.00", "0")
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 6. INSTRUCCIONES ESPECIALES
            Column(
                modifier = Modifier.padding(horizontal = 14.dp)
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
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

                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(75.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(CardDark)
                        .border(
                            width = 1.dp,
                            color = Color(0xFF3B3936),
                            shape = RoundedCornerShape(10.dp)
                        )
                        .padding(12.dp)
                ) {
                    Text(
                        text = "Ej. papas bien doradas, todas las salsas servidas aparte en potecitos...",
                        color = MutedText,
                        fontSize = 11.sp,
                        lineHeight = 16.sp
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

// --------------------------------------------------
// COMPONENTE: ETIQUETAS
// --------------------------------------------------

@Composable
private fun EtiquetaProducto(
    texto: String,
    fondo: Color,
    textoColor: Color
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(fondo)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(
            text = texto,
            color = textoColor,
            fontSize = 8.sp,
            fontWeight = FontWeight.ExtraBold
        )
    }
}

// --------------------------------------------------
// COMPONENTE: OPCIONES DE SALSAS
// --------------------------------------------------

@Composable
private fun OpcionSalsa(
    emoji: String,
    nombre: String,
    descripcion: String,
    seleccionada: Boolean,
    picante: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 6.dp)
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
            Text(
                text = emoji,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.width(9.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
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

            Text(
                text = descripcion,
                color = MutedText,
                fontSize = 9.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // Casilla decorativa, sin funcionalidad
        Box(
            modifier = Modifier
                .size(18.dp)
                .clip(RoundedCornerShape(5.dp))
                .background(
                    if (seleccionada) CreamColor else Color.Transparent
                )
                .border(
                    width = 1.dp,
                    color = if (seleccionada) CreamColor else Color.Gray,
                    shape = RoundedCornerShape(5.dp)
                )
        )
    }
}

// --------------------------------------------------
// COMPONENTE: INGREDIENTES ADICIONALES
// --------------------------------------------------

@Composable
private fun OpcionAdicional(
    emoji: String,
    nombre: String,
    precio: String,
    cantidad: String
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
            Text(
                text = emoji,
                fontSize = 17.sp
            )
        }

        Spacer(modifier = Modifier.width(9.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = nombre,
                color = CreamColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = precio,
                color = PrimaryYellow,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Controles visuales, sin funcionalidad
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(7.dp))
                .background(Color(0xFF1C1B19))
                .padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Default.Remove,
                contentDescription = null,
                tint = MutedText,
                modifier = Modifier.size(17.dp)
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
                contentDescription = null,
                tint = CreamColor,
                modifier = Modifier.size(17.dp)
            )
        }
    }
}

// --------------------------------------------------
// COMPONENTE: BARRA INFERIOR
// --------------------------------------------------

@Composable
private fun BarraInferiorPersonalizar() {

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

            // Cantidad decorativa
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
                    modifier = Modifier.size(17.dp)
                )

                Text(
                    text = "1",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp)
                )

                Icon(
                    Icons.Default.Add,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(17.dp)
                )
            }

            Spacer(modifier = Modifier.width(9.dp))

            // Botón decorativo
            Row(
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(PrimaryYellow)
                    .padding(horizontal = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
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
                    text = "S/ 25.50",
                    color = Color.Black,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}