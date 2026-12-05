package com.novamarket.mobile.data.remote

import com.novamarket.mobile.data.model.ProductoResponse
import retrofit2.http.GET

interface ProductoApi {

    @GET("api/productos")
    suspend fun obtenerProductos(): ProductoResponse

}