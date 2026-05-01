package com.example.sales.data.remote.api

import com.example.sales.data.remote.dto.ProductDto
import com.example.sales.data.remote.dto.ApiResponse
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductApiService {
    @GET("products/") // 👈 Nota la diagonal al final para que coincida con tu Web Service
    suspend fun getProducts(): ApiResponse<List<ProductDto>>

    @GET("products/{code}")
    suspend fun findProductByCode(
        @Path("code") code: String
    ): ApiResponse<ProductDto>

    @POST("products/")
    suspend fun saveProduct(
        @Body product: ProductDto
    ): ApiResponse<ProductDto>

    @PUT("products/{code}")
    suspend fun updateProduct(
        @Path("code") code: String, // 👈 Te faltaba el @Path aquí para actualizar
        @Body product: ProductDto
    ): ApiResponse<ProductDto>

    @DELETE("products/{code}")
    suspend fun deleteProduct(
        @Path("code") code: String
    ): ApiResponse<ProductDto> // O Unit si tu servidor no devuelve nada al borrar
}