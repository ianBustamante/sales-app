package com.example.sales.data.remote.api

import com.example.sales.data.remote.dto.CustomerDto
import com.example.sales.data.remote.dto.ApiResponse
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface CustomerApiService {
    @GET("customers/")
    suspend fun getCustomers(): ApiResponse<List<CustomerDto>>

    @GET("customers/{id}")
    suspend fun findCustomerById(
        @Path("id") id: String // 👈 Corregido de "code" a "id" para que coincida con la URL
    ): ApiResponse<CustomerDto>

    @POST("customers/")
    suspend fun saveCustomer(
        @Body customer: CustomerDto
    ): ApiResponse<CustomerDto>

    @PUT("customers/{id}") // 👈 Corregido el typo "costomers"
    suspend fun updateCustomer(
        @Path("id") id: String, // 👈 Agregado el @Path necesario
        @Body customer: CustomerDto
    ): ApiResponse<CustomerDto>

    @DELETE("customers/{id}")
    suspend fun deleteCustomer(
        @Path("id") id: String
    ): ApiResponse<CustomerDto> // O Unit si tu servidor no devuelve nada
}