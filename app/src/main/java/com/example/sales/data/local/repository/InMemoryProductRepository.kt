package com.example.sales.data.local.repository

import com.example.sales.domain.model.Product
import com.example.sales.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow


class InMemoryProductRepository : ProductRepository {

    private val products = mutableListOf<Product>()

    private val productsFlow = MutableStateFlow<List<Product>>(emptyList())

    override fun getProducts(): Flow<List<Product>> {
        return productsFlow.asStateFlow()
    }

    override suspend fun saveProduct(product: Product) {
        products.add(product)
        productsFlow.value = products.toList()
    }

    override suspend fun updateProduct(product: Product) {
        val index = products.indexOfFirst { p -> p.code == product.code }
        if (index != -1) {
            products[index] = product
            productsFlow.value = products.toList()
        }
    }

    override suspend fun deleteProduct(code: String) {
        products.removeAll { p -> p.code == code }
        productsFlow.value = products.toList()
    }

    override suspend fun findProductByCode(code: String): Product? {
        return products.find { p -> p.code == code }
    }
}