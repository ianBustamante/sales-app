package com.example.sales.data.remote.datasource

import com.example.sales.data.remote.api.ProductApiService
import com.example.sales.data.remote.dto.ApiResponse
import com.example.sales.data.remote.dto.ProductDto
import javax.inject.Inject

// Esta clase toma tu API de Retrofit y hace el trabajo real
class ProductRemoteDataSourceImpl @Inject constructor(
    private val apiService: ProductApiService
) : ProductRemoteDataSource {

    override suspend fun getProducts(): ApiResponse<List<ProductDto>> {
        return apiService.getProducts()
    }

    override suspend fun findProductByCode(code: String): ApiResponse<ProductDto> {
        return apiService.findProductByCode(code)
    }

    override suspend fun saveProduct(product: ProductDto): ApiResponse<ProductDto> {
        return apiService.saveProduct(product)
    }

    override suspend fun deleteProduct(code: String): ApiResponse<ProductDto> {
        return apiService.deleteProduct(code)
    }
}