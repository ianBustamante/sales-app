package com.example.sales.data.remote.api

import com.example.sales.data.remote.dto.ApiResponse
import com.example.sales.data.remote.dto.CustomerDto
import retrofit2.http.*

interface CustomerApiService {

    @GET("customers/")
    suspend fun getCustomers(): ApiResponse<List<CustomerDto>>

    @GET("customers/{code}")
    suspend fun findCustomerByCode(
        @Path("code") code: String
    ): ApiResponse<CustomerDto>

    @POST("customers/")
    suspend fun saveCustomer(
        @Body customer: CustomerDto
    ): ApiResponse<CustomerDto>

    @PUT("customers/{code}")
    suspend fun updateCustomer(
        @Path("code") code: String,
        @Body customer: CustomerDto
    ): ApiResponse<CustomerDto>

    @DELETE("customers/{code}")
    suspend fun deleteCustomer(
        @Path("code") code: String
    ): ApiResponse<CustomerDto>
}