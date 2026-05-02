package com.example.sales.data.repository

import com.example.sales.data.local.datasource.ProductLocalDataSource
import com.example.sales.data.remote.datasource.ProductRemoteDataSource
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
        emitAll(
            local.getProducts()
                .map { list -> list.map { it.toDomain() } }
        )
    }

    override suspend fun findProductByCode(productCode: String): Product? {
        val localProduct = local.findProductByCode(productCode)
        return localProduct?.toDomain()
    }


    override suspend fun saveProduct(product: Product) {
        try {
            val response = remote.saveProduct(product.toDto())
            if (response.success) {
                local.saveProduct(response.data.toEntity())
            } else {
                local.saveProduct(product.toEntity())
            }
        } catch (e: Exception) {
            local.saveProduct(product.toEntity())
        }
    }


    override suspend fun updateProduct(product: Product) {

        try {
            val response = remote.updateProduct(
                product.code,
                product.toDto()
            )

            if (response.success) {

                local.saveProduct(response.data.toEntity())
            } else {
                // fallback local
                local.saveProduct(product.toEntity())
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