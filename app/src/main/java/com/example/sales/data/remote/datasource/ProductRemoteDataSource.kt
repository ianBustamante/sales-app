package com.example.sales.data.remote.datasource

import com.example.sales.data.remote.dto.ProductDto
import com.example.sales.data.remote.dto.ApiResponse

interface ProductRemoteDataSource {
    suspend fun getProducts(): ApiResponse<List<ProductDto>>
    suspend fun findProductByCode(code: String): ApiResponse<ProductDto>
    suspend fun saveProduct(product: ProductDto): ApiResponse<ProductDto>
    suspend fun deleteProduct(code: String): ApiResponse<ProductDto>
    suspend fun updateProduct(
        code: String,
        product: ProductDto
    ): ApiResponse<ProductDto>
}