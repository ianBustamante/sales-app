package com.example.sales.data.respository // Ojo: Si ya le quitaste la 's' a tu carpeta, pon repository

import android.util.Log
import com.example.sales.data.local.datasource.ProductLocalDataSource
// IMPORTS DE MAPPERS LOCALES


import com.example.sales.data.remote.datasource.ProductRemoteDataSource
// IMPORTS DE MAPPERS REMOTOS
import com.example.sales.data.remote.mapper.toDomain
import com.example.sales.data.remote.mapper.toEntity
import com.example.sales.data.remote.mapper.toDto

import com.example.sales.domain.model.Product
import com.example.sales.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val remote: ProductRemoteDataSource,
    private val local: ProductLocalDataSource
) : ProductRepository {

    override fun getProducts(): Flow<List<Product>> = flow {
        try {
            // Llamamos a la API y desempaquetamos el ApiResponse
            val response = remote.getProducts()

            if (response.success) {
                val products = response.data.map { it.toDomain() }
                Log.d("PRODUCTS", "Productos descargados: ${products.size}")
                local.replaceAll(products.map { it.toEntity() })
            }
        } catch (e: Exception) {
            Log.e("PRODUCTS_ERROR", e.message ?: "Error desconocido", e)
        }

        emitAll(
            local.getProducts()
                .map { list -> list.map { it.toDomain() } }
        )
    }

    override suspend fun findProductByCode(productCode: String): Product? {
        val localProduct = local.findProductByCode(productCode)
        if (localProduct != null) {
            return localProduct.toDomain()
        }

        return try {
            val response = remote.findProductByCode(productCode)
            if (response.success) {
                local.saveProduct(response.data.toEntity())
                response.data.toDomain()
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun saveProduct(product: Product) {
        try {
            val response = remote.saveProduct(product.toDto())
            if (response.success) {
                local.saveProduct(response.data.toEntity())
            }
        } catch (e: Exception) {
            local.saveProduct(product.toEntity())
        }
    }

    override suspend fun deleteProduct(productCode: String) {
        try {
            remote.deleteProduct(productCode)
            local.deleteProduct(productCode)
        } catch (e: Exception) {
            local.deleteProduct(productCode)
        }
    }
}