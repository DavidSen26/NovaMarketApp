package com.novamarket.mobile.data.repository

import com.novamarket.mobile.data.model.ProductoResponse
import com.novamarket.mobile.data.remote.RetrofitClient

class ProductoRepository {

    suspend fun obtenerProductos(): ProductoResponse {
        return RetrofitClient.productoApi.obtenerProductos()
    }
}
