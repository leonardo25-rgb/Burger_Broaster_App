package com.jnarvaez.proyecto_final_ejemplo23858.presentation.screens.admin_carta

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.jnarvaez.proyecto_final_ejemplo23858.presentation.common.CargandoScreen
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BgDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.BorderDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.CardSurfaceDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.GreenSuccess
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.InputDark
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.RedAccent
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.RedDarkBg
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextMuted
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextPrimary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.TextSecondary
import com.jnarvaez.proyecto_final_ejemplo23858.ui.theme.YellowPrimary
import java.util.Locale

@Composable
fun GestionCartaScreen(
    onNuevoProducto: () -> Unit,
    onEditarProducto: (String) -> Unit,
    viewModel: CartaAdminViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.cargarProductos()
    }

    if (state.estaCargando) {
        CargandoScreen()
    } else {
        val activosCount = state.allProductos.count { it.disponible }
        val agotadosCount = state.allProductos.count { !it.disponible }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(BgDark)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 24.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "Gestión de Carta", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(shape = CircleShape, color = CardSurfaceDark) {
                                Text(
                                    text = "• $activosCount activos",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = YellowPrimary,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            Surface(shape = CircleShape, color = RedDarkBg) {
                                Text(
                                    text = "• $agotadosCount agotados",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFFF8A80),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }

                    Button(
                        onClick = onNuevoProducto,
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = YellowPrimary, contentColor = BgDark)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(text = "Nuevo", fontWeight = FontWeight.ExtraBold)
                    }
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = CardDark,
                    border = BorderStroke(1.dp, BorderDark),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Bolt, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Los cambios en carta se sincronizan al instante",
                            fontSize = 12.sp,
                            color = TextSecondary,
                            modifier = Modifier.weight(1f)
                        )
                        Text(text = "AUDITAR", fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, color = YellowPrimary)
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = CardDark),
                    border = BorderStroke(1.dp, BorderDark),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(38.dp)
                                .background(YellowPrimary.copy(alpha = 0.2f), RoundedCornerShape(10.dp))
                        ) {
                            Icon(Icons.Default.Restaurant, contentDescription = null, tint = YellowPrimary)
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(text = "Configurar Cremas y Adicionales", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                            Text(text = "Tártara casera, ají pollero, salsas BBQ y tocinos", fontSize = 11.sp, color = TextSecondary)
                        }
                        Text(text = "8 tipos", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = YellowPrimary)
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = YellowPrimary, modifier = Modifier.size(16.dp))
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = state.query,
                    onValueChange = viewModel::onQueryChange,
                    placeholder = { Text("Buscar hamburguesa, salchipapa, broaster...", fontSize = 12.sp, color = TextMuted) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = TextSecondary) },
                    trailingIcon = { Icon(Icons.Default.Tune, contentDescription = null, tint = TextSecondary) },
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
            }

            item {
                val cats = listOf("Todas", "Hamburguesas", "Salchipapas", "Broaster")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(cats) { cat ->
                        val activo = state.categoriaSeleccionada == cat
                        Surface(
                            shape = CircleShape,
                            color = if (activo) YellowPrimary else CardDark,
                            border = BorderStroke(1.dp, if (activo) YellowPrimary else BorderDark),
                            modifier = Modifier.clickable { viewModel.onCategoriaSelect(cat) }
                        ) {
                            Text(
                                text = cat,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (activo) BgDark else TextPrimary,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }

            items(state.filteredProductos, key = { it.id }) { prod ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (prod.disponible) CardDark else RedDarkBg.copy(alpha = 0.45f)
                    ),
                    border = BorderStroke(1.dp, if (prod.disponible) BorderDark else RedAccent.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Image(
                                painter = painterResource(id = prod.imagenRes),
                                contentDescription = prod.nombre,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .alpha(if (prod.disponible) 1f else 0.45f)
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = prod.nombre,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = TextPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(
                                        onClick = { onEditarProducto(prod.id) },
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Icon(Icons.Default.Edit, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(16.dp))
                                    }
                                }
                                Text(
                                    text = if (prod.disponible) prod.descripcion else "• Producto pausado en local",
                                    fontSize = 11.sp,
                                    color = if (prod.disponible) TextSecondary else Color(0xFFFF8A80),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = String.format(Locale.US, "S/ %.2f", prod.precio),
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = if (prod.disponible) YellowPrimary else TextSecondary
                                    )
                                    Text(
                                        text = if (prod.disponible) "Stock: ${prod.stock} u." else "0 raciones",
                                        fontSize = 11.sp,
                                        color = if (prod.disponible) TextSecondary else Color(0xFFFF8A80),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .background(if (prod.disponible) GreenSuccess else Color(0xFFFF8A80), CircleShape)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (prod.disponible) "DISPONIBLE" else "AGOTADO",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = if (prod.disponible) GreenSuccess else Color(0xFFFF8A80)
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                if (!prod.disponible) {
                                    Button(
                                        onClick = { viewModel.toggleDisponibilidad(prod.id, true) },
                                        shape = RoundedCornerShape(8.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = RedAccent, contentColor = Color.White),
                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp),
                                        modifier = Modifier.height(30.dp)
                                    ) {
                                        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(14.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(text = "Reactivar stock", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                    }
                                    Spacer(modifier = Modifier.width(8.dp))
                                } else {
                                    Text(
                                        text = "Editar",
                                        fontSize = 12.sp,
                                        color = TextSecondary,
                                        modifier = Modifier.clickable { onEditarProducto(prod.id) }
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                }

                                Switch(
                                    checked = prod.disponible,
                                    onCheckedChange = { viewModel.toggleDisponibilidad(prod.id, it) },
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = Color.White,
                                        checkedTrackColor = GreenSuccess
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}