package com.example.sales.data.remote.datasource

import com.example.sales.data.remote.dto.ApiResponse
import com.example.sales.data.remote.dto.CustomerDto

interface CustomerRemoteDataSource {
    suspend fun getCustomers(): ApiResponse<List<CustomerDto>>
    suspend fun findCustomerById(id: String): ApiResponse<CustomerDto>
    suspend fun saveCustomer(customer: CustomerDto): ApiResponse<CustomerDto>
    suspend fun updateCustomer(id: String, customer: CustomerDto): ApiResponse<CustomerDto>
    suspend fun deleteCustomer(id: String): ApiResponse<CustomerDto>
}