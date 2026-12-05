package com.novamarket.mobile.data.model

data class ProductoResponse(
    val total: Int,
    val productos: List<Producto>
)

data class Producto(
    val id_producto: Int,
    val nombre_producto: String,
    val descripcion: String,
    val precio: String,
    val stock: Int,
    val imagen: String?,
    val id_categoria: Int?,
    val id_promocion: Int?
)