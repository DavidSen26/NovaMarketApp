
package com.novamarket.mobile.ui.products

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import com.novamarket.mobile.data.model.Producto
import com.novamarket.mobile.data.repository.ProductoRepository
import kotlinx.coroutines.launch

class ProductosViewModel : ViewModel() {

    private val repository = ProductoRepository()

    var productos = mutableStateOf<List<Producto>>(emptyList())
        private set

    var cargando = mutableStateOf(false)
        private set

    var error = mutableStateOf<String?>(null)
        private set

    fun cargarProductos() {
        viewModelScope.launch {

            cargando.value = true
            error.value = null

            try {
                Log.d("NovaMarketAPI", "Iniciando conexión con la API...")

                val respuesta = repository.obtenerProductos()

                productos.value = respuesta.productos

                Log.d(
                    "NovaMarketAPI",
                    "Productos cargados correctamente: ${respuesta.total}"
                )

            } catch (e: Exception) {

                Log.e(
                    "NovaMarketAPI",
                    "Error al cargar los productos",
                    e
                )

                error.value = e.message
                    ?: "No se pudieron cargar los productos"

            } finally {
                cargando.value = false
            }
        }
    }
}
