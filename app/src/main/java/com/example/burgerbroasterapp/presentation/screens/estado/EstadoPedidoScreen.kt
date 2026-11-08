package com.example.burgerbroasterapp.presentation.screens.estado

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.RoomService
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.presentation.common.AppBottomBar
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SurfaceDark
import com.example.burgerbroasterapp.ui.theme.TertiaryOrange

@Composable
fun EstadoPedidoScreen(
    currentRoute: String = "",
    codigo: String = "#B-073",
    cliente: String = "Carlos Mendoza",
    espera: String = "8 - 12 min",
    pasoActual: Int = 2, // 1 = Recibido, 2 = En sartén, 3 = ¡Listo!
    productos: List<String> = listOf(
        "1x Hamburguesa Royal Clásica",
        "1x Combo 1/4 Pollo Broaster Crujiente"
    ),
    onNavigateToRoute: (String) -> Unit = {},
    onDescargarTicket: () -> Unit = {},
    onAyuda: () -> Unit = {}
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = DarkBackground,
        bottomBar = {
            AppBottomBar(
                currentRoute = currentRoute,
                onItemSelected = { item -> onNavigateToRoute(item.route) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            // Header
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                Text(
                    text = "Pedidos",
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
                        text = "Recojo en Local - Mostrador Central (15-20 min)",
                        color = Color.Gray,
                        fontSize = 12.sp
                    )
                }
            }

            TarjetaCodigo(codigo, cliente, espera, pasoActual, productos)

            TarjetaInstrucciones(codigo)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BotonSecundario(
                    texto = "Descargar Ticket",
                    icono = Icons.Default.Receipt,
                    modifier = Modifier.weight(1f),
                    onClick = onDescargarTicket
                )
                BotonSecundario(
                    texto = "Ayuda / Soporte",
                    icono = Icons.Default.SupportAgent,
                    modifier = Modifier.weight(1f),
                    onClick = onAyuda
                )
            }
        }
    }
}

@Composable
private fun TarjetaCodigo(
    codigo: String,
    cliente: String,
    espera: String,
    pasoActual: Int,
    productos: List<String>
) {
    var expandido by remember { mutableStateOf(false) }
    val textoEstado = when (pasoActual) {
        1 -> "RECIBIDO"
        2 -> "EN PREPARACIÓN"
        else -> "¡LISTO!"
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text("TU CÓDIGO DE RECOJO", color = Color.Gray, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(codigo, color = PrimaryYellow, fontSize = 38.sp, fontWeight = FontWeight.ExtraBold)
                }
                Text(
                    text = "EN PREPARACIÓN",
                    color = TertiaryOrange,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .clip(RoundedCornerShape(50))
                        .background(TertiaryOrange.copy(alpha = 0.2f))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }

            // Cliente y espera
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(DarkBackground)
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconoCirculo(Icons.Default.Person)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("Cliente", color = Color.Gray, fontSize = 12.sp)
                        Text(cliente, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Espera aprox.", color = Color.Gray, fontSize = 12.sp)
                        Text(espera, color = PrimaryYellow, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                    }
                    Spacer(Modifier.width(10.dp))
                    IconoCirculo(Icons.Default.Schedule)
                }
            }

            // Progreso en cocina
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("PROGRESO EN COCINA", color = Color.Gray, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text("Paso $pasoActual de 3", color = PrimaryYellow, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                PasoProgreso("Recibido", "19:42", Icons.Default.Check, 1, pasoActual)
                Linea(Modifier.weight(1f), activa = pasoActual > 1)
                PasoProgreso("En sartén", "19:44", Icons.Default.Restaurant, 2, pasoActual)
                Linea(Modifier.weight(1f), activa = pasoActual > 2)
                PasoProgreso("¡Listo!", "Pendiente", Icons.Default.RoomService, 3, pasoActual)
            }

            HorizontalDivider(color = Color.Gray.copy(alpha = 0.3f))

            // Detalle del pedido (desplegable)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expandido = !expandido },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Ver detalle del pedido (${productos.size} productos)",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Icon(
                    imageVector = if (expandido) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Color.Gray
                )
            }
            if (expandido) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    productos.forEach { Text("• $it", color = Color.Gray, fontSize = 13.sp) }
                }
            }
        }
    }
}

@Composable
private fun PasoProgreso(titulo: String, hora: String, icono: ImageVector, numero: Int, pasoActual: Int) {
    val colorCirculo = when {
        numero < pasoActual -> PrimaryYellow
        numero == pasoActual -> TertiaryOrange
        else -> Color(0xFF3A3A3A)
    }
    Column(modifier = Modifier.width(72.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .clip(CircleShape)
                .background(colorCirculo),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = if (numero <= pasoActual) Color.Black else Color.Gray
            )
        }
        Spacer(Modifier.height(6.dp))
        Text(
            titulo,
            color = if (numero <= pasoActual) Color.White else Color.Gray,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            hora,
            color = if (numero == pasoActual) PrimaryYellow else Color.Gray,
            fontSize = 12.sp
        )
    }
}

@Composable
private fun Linea(modifier: Modifier, activa: Boolean) {
    Box(
        modifier = modifier
            .padding(top = 22.dp)
            .height(2.dp)
            .background(if (activa) PrimaryYellow else Color(0xFF3A3A3A))
    )
}

@Composable
private fun TarjetaInstrucciones(codigo: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            IconoCirculo(Icons.Default.Campaign)
            Spacer(Modifier.width(12.dp))
            Column {
                Text("¿Cómo recoger tu orden?", color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(
                    "Cuando tu código $codigo aparezca en pantalla o tu estado marque \"¡Listo!\", " +
                            "acércate al mostrador central con tu nombre para retirar tu pedido recién salido del fuego.",
                    color = Color.Gray,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun BotonSecundario(texto: String, icono: ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier.height(50.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = SurfaceDark, contentColor = Color.White)
    ) {
        Icon(icono, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(Modifier.width(6.dp))
        Text(texto, fontWeight = FontWeight.Bold, fontSize = 12.sp)
    }
}

@Composable
private fun IconoCirculo(icono: ImageVector) {
    Box(
        modifier = Modifier
            .size(38.dp)
            .clip(CircleShape)
            .background(PrimaryYellow.copy(alpha = 0.2f)),
        contentAlignment = Alignment.Center
    ) {
        Icon(icono, contentDescription = null, tint = PrimaryYellow)
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF121110)
@Composable
private fun EstadoPedidoPreview() {
    EstadoPedidoScreen()
}
