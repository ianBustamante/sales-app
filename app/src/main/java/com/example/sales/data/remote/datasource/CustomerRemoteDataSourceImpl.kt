package com.example.sales.data.remote.datasource

import com.example.sales.data.remote.api.CustomerApiService
import com.example.sales.data.remote.dto.ApiResponse
import com.example.sales.data.remote.dto.CustomerDto
import javax.inject.Inject

class CustomerRemoteDataSourceImpl @Inject constructor(
    private val apiService: CustomerApiService
) : CustomerRemoteDataSource {

    override suspend fun getCustomers(): ApiResponse<List<CustomerDto>> {
        return apiService.getCustomers()
    }

    override suspend fun findCustomerById(id: String): ApiResponse<CustomerDto> {
        return apiService.findCustomerById(id)
    }

    override suspend fun saveCustomer(customer: CustomerDto): ApiResponse<CustomerDto> {
        return apiService.saveCustomer(customer)
    }

    override suspend fun updateCustomer(id: String, customer: CustomerDto): ApiResponse<CustomerDto> {
        return apiService.updateCustomer(id, customer)
    }

    override suspend fun deleteCustomer(id: String): ApiResponse<CustomerDto> {
        return apiService.deleteCustomer(id)
    }
}