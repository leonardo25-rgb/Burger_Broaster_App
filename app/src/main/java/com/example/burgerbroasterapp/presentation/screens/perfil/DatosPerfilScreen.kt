package com.example.burgerbroasterapp.presentation.screens.perfil

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SurfaceDark

@Composable
fun DatosPersonalesScreen(
    nombreActual: String,
    onGuardar: (String) -> Unit
) {
    var nombre by remember(nombreActual) {
        mutableStateOf(nombreActual)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text(
            text = "Edita tus datos personales",
            color = Color.LightGray,
            fontSize = 14.sp
        )

        Text(
            text = "Nombre completo",
            color = Color.White,
            fontWeight = FontWeight.Medium
        )

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Ingresa tu nombre completo") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = PrimaryYellow,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = PrimaryYellow,
                cursorColor = PrimaryYellow
            )
        )

        Button(
            onClick = {
                if (nombre.isNotBlank()) {
                    onGuardar(nombre.trim())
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
                "Guardar cambios",
                fontWeight = FontWeight.Bold
            )
        }
    }
}
