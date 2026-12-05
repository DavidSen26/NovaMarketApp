package com.novamarket.mobile.ui.products

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProductosScreen(viewModel: ProductosViewModel) {

    val productos = viewModel.productos.value
    val cargando = viewModel.cargando.value
    val error = viewModel.error.value

    LaunchedEffect(Unit) {
        viewModel.cargarProductos()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Nuestros productos",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF12345A)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Encuentra todo lo que necesitas en NovaMarket",
            color = Color.Gray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        when {
            cargando -> {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Cargando productos...")
                }
            }

            error != null -> {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "No se pudieron cargar los productos",
                        color = MaterialTheme.colorScheme.error
                    )

                    Text(text = error)

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(onClick = { viewModel.cargarProductos() }) {
                        Text("Intentar nuevamente")
                    }
                }
            }

            productos.isEmpty() -> {
                Text("No hay productos disponibles.")
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(productos) { producto ->

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFFF1F4F5)
                            ),
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 3.dp
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {
                                Text(
                                    text = producto.nombre_producto,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF12345A)
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Text(
                                    text = producto.descripcion,
                                    color = Color.DarkGray
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Text(
                                    text = "Precio: $${producto.precio}",
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF16834A)
                                )

                                Text(
                                    text = "Stock disponible: ${producto.stock}",
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

