package com.example.sales.data.repository

import com.example.sales.data.remote.datasource.ProductLocalDataSource

import com.example.sales.data.remote.mapper.toDomain
import com.example.sales.data.remote.mapper.toEntity
import com.example.sales.domain.model.Product
import com.example.sales.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomProductRepository(
    private val local: ProductLocalDataSource
) : ProductRepository {

    override fun getProducts(): Flow<List<Product>> {
        return local.getProducts().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun saveProduct(product: Product) {
        local.saveProduct(product.toEntity())
    }

    override suspend fun updateProduct(product: Product) { // 🔥 NUEVO
        local.saveProduct(product.toEntity())
    }

    override suspend fun deleteProduct(code: String) {
        local.deleteProduct(code)
    }

    override suspend fun findProductByCode(code: String): Product? {
        return local.findProductByCode(code)?.toDomain()
    }
}