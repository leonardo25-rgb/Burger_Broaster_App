package com.example.burgerbroasterapp.presentation.screens.perfil

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow

@Composable
fun DireccionScreen(
    direccionActual: String,
    onGuardar: (String) -> Unit
) {
    var direccion by remember(direccionActual) {
        mutableStateOf(direccionActual)
    }

    var mostrarAvisoMapa by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(
            "Dirección de entrega",
            color = Color.White,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Escribe la dirección donde deseas recibir tus pedidos.",
            color = Color.LightGray,
            fontSize = 14.sp
        )

        OutlinedTextField(
            value = direccion,
            onValueChange = { direccion = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp),
            placeholder = {
                Text("Ej. Av. Los Olivos 123, Lima")
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = PrimaryYellow,
                unfocusedBorderColor = Color.Gray,
                cursorColor = PrimaryYellow
            )
        )

        OutlinedButton(
            onClick = { mostrarAvisoMapa = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = PrimaryYellow
            )
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("📍", fontSize = 22.sp)
                Spacer(modifier = Modifier.width(10.dp))
                Text("Ubicar en el mapa")
            }
        }

        Button(
            onClick = {
                if (direccion.isNotBlank()) {
                    onGuardar(direccion.trim())
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryYellow,
                contentColor = Color.Black
            )
        ) {
            Text(
                "Guardar dirección",
                fontWeight = FontWeight.Bold
            )
        }
    }

    if (mostrarAvisoMapa) {
        AlertDialog(
            onDismissRequest = {
                mostrarAvisoMapa = false
            },
            title = {
                Text("Ubicación en el mapa")
            },
            text = {
                Text(
                    "La selección de ubicación mediante Google Maps estará disponible próximamente."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        mostrarAvisoMapa = false
                    }
                ) {
                    Text("Entendido", color = PrimaryYellow)
                }
            },
            containerColor = Color(0xFF292929),
            titleContentColor = Color.White,
            textContentColor = Color.LightGray
        )
    }
}
