package com.example.burgerbroasterapp.presentation.screens.perfil.admin

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.burgerbroasterapp.ui.theme.DarkBackground
import com.example.burgerbroasterapp.ui.theme.PrimaryYellow
import com.example.burgerbroasterapp.ui.theme.SurfaceDark

@Composable
fun AccesoPersonalScreen(
    onLogin: (String, String) -> Boolean
) {
    var usuario by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mostrarPassword by remember { mutableStateOf(false) }
    var mensajeError by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("🔐", fontSize = 55.sp)

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Acceso del Personal",
            color = Color.White,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Ingresa tus credenciales administrativas",
            color = Color.LightGray,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        OutlinedTextField(
            value = usuario,
            onValueChange = {
                usuario = it
                mensajeError = ""
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Usuario") },
            singleLine = true,
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = PrimaryYellow,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = PrimaryYellow,
                unfocusedLabelColor = Color.LightGray,
                cursorColor = PrimaryYellow
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {
                if (it.length <= 9) {
                    password = it
                    mensajeError = ""
                }
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = if (mostrarPassword)
                VisualTransformation.None
            else
                PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            trailingIcon = {
                TextButton(
                    onClick = {
                        mostrarPassword = !mostrarPassword
                    }
                ) {
                    Text(
                        if (mostrarPassword) "Ocultar" else "Mostrar",
                        color = PrimaryYellow
                    )
                }
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = PrimaryYellow,
                unfocusedBorderColor = Color.Gray,
                focusedLabelColor = PrimaryYellow,
                unfocusedLabelColor = Color.LightGray,
                cursorColor = PrimaryYellow
            )
        )

        Text(
            text = "${password.length}/9 caracteres",
            color = Color.LightGray,
            fontSize = 11.sp,
            modifier = Modifier
                .align(Alignment.End)
                .padding(top = 5.dp)
        )

        if (mensajeError.isNotEmpty()) {
            Text(
                text = mensajeError,
                color = Color(0xFFFF6B6B),
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = {
                mensajeError = when {
                    usuario.isBlank() ->
                        "Ingresa tu nombre de usuario."

                    password.length != 9 ->
                        "La contraseña debe tener exactamente 9 caracteres."

                    !onLogin(usuario, password) ->
                        "Usuario o contraseña incorrectos. Inténtelo de nuevo."

                    else -> ""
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
                "Iniciar Sesión",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}
