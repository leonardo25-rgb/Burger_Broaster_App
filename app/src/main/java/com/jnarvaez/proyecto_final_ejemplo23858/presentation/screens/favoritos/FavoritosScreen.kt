package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.favoritos

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.CargandoScreen
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.ProductoItem
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BorderDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardSurfaceDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.InputDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextMuted
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextPrimary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextSecondary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowPrimary

@Composable
fun FavoritosScreen(
    onPersonalizarClick: (String) -> Unit,
    onExplorarMenuClick: () -> Unit,
    viewModel: FavoritosViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarFavoritos()
    }

    if (state.estaCargando) {
        CargandoScreen()
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BgDark)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Favorite, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "LISTA PERSONAL", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "Mis Favoritos ", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                        Text(text = "(${state.allFavoritos.size} guardados)", fontSize = 13.sp, color = TextSecondary)
                    }
                }
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(36.dp)
                        .background(CardSurfaceDark, RoundedCornerShape(10.dp))
                ) {
                    Icon(Icons.Default.Tune, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(18.dp))
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = state.query,
                onValueChange = viewModel::onQueryChange,
                placeholder = { Text("Buscar entre tus favoritos...", fontSize = 12.sp, color = TextMuted) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary) },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = InputDark,
                    unfocusedContainerColor = InputDark,
                    focusedBorderColor = YellowPrimary,
                    unfocusedBorderColor = BorderDark,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            val tabs = listOf(
                "Todos" to state.allFavoritos.size,
                "Salchipapas" to state.allFavoritos.count { it.categoria == "Salchipapas" },
                "Hamburguesas" to state.allFavoritos.count { it.categoria == "Hamburguesas" },
                "Broaster" to state.allFavoritos.count { it.categoria == "Broaster" }
            )

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(tabs) { (nombre, cantidad) ->
                    val activo = state.categoriaSeleccionada == nombre
                    Surface(
                        shape = CircleShape,
                        color = if (activo) YellowPrimary else CardDark,
                        border = BorderStroke(1.dp, if (activo) YellowPrimary else BorderDark),
                        modifier = Modifier.clickable { viewModel.onCategoriaSelect(nombre) }
                    ) {
                        Text(
                            text = "$nombre ($cantidad)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (activo) BgDark else TextPrimary,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(state.filteredFavoritos, key = { it.id }) { prod ->
                    ProductoItem(
                        producto = prod,
                        onPersonalizarClick = { onPersonalizarClick(prod.id) },
                        onAgregarClick = { viewModel.agregarRapido(prod) },
                        onFavoritoClick = { viewModel.quitarFavorito(prod.id) }
                    )
                }

                item {
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = CardDark),
                        border = BorderStroke(1.dp, BorderDark),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(42.dp)
                                    .background(YellowPrimary.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                            ) {
                                Icon(Icons.Default.BookmarkAdd, contentDescription = null, tint = YellowPrimary)
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(text = "¿Antojo de algo nuevo?", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Guarda más smashburgers y broasters en tus favoritos para pedir con un solo toque.",
                                fontSize = 12.sp,
                                color = TextSecondary,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            Button(
                                onClick = onExplorarMenuClick,
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = CardSurfaceDark, contentColor = TextPrimary)
                            ) {
                                Text(text = "Explorar Menú Completo", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(14.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}