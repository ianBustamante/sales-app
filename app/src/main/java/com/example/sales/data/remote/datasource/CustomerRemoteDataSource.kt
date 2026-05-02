package com.example.sales.data.remote.datasource

import com.example.sales.data.remote.dto.ApiResponse
import com.example.sales.data.remote.dto.CustomerDto

interface CustomerRemoteDataSource {

    suspend fun getCustomers(): ApiResponse<List<CustomerDto>>

    suspend fun findCustomerByCode(code: String): ApiResponse<CustomerDto>

    suspend fun saveCustomer(customer: CustomerDto): ApiResponse<CustomerDto>

    suspend fun updateCustomer(
        code: String,
        customer: CustomerDto
    ): ApiResponse<CustomerDto>

    suspend fun deleteCustomer(code: String): ApiResponse<CustomerDto>
}