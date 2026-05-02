package com.example.sales.data.repository

import com.example.sales.data.remote.datasource.CustomerRemoteDataSource
import com.example.sales.data.remote.dto.CustomerDto
import com.example.sales.domain.model.Customer
import com.example.sales.domain.repository.CustomerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CustomerRepositoryImpl @Inject constructor(
    private val remoteDataSource: CustomerRemoteDataSource
) : CustomerRepository {

    override suspend fun findCustomerByCode(customerCode: String): Customer? {
        return try {
            val response = remoteDataSource.findCustomerByCode(customerCode)

            if (response.success) {
                val dto = response.data
                Customer(
                    code = dto.code,
                    name = dto.name,
                    email = dto.email,
                    purchaseHistory = ""
                )
            } else null

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override fun getCustomers(): Flow<List<Customer>> = flow {
        try {
            val response = remoteDataSource.getCustomers()

            if (response.success) {
                val customers = response.data.map { dto ->
                    Customer(
                        code = dto.code,
                        name = dto.name,
                        email = dto.email,
                        purchaseHistory = ""
                    )
                }
                emit(customers)
            } else {
                emit(emptyList())
            }

        } catch (e: Exception) {
            e.printStackTrace()
            emit(emptyList())
        }
    }

    override suspend fun saveCustomer(customer: Customer) {
        try {
            val dto = CustomerDto(
                code = customer.code,
                name = customer.name,
                email = customer.email
            )

            val response = remoteDataSource.saveCustomer(dto)

            println("SAVE CUSTOMER -> ${response.success}")

        } catch (e: Exception) {
            println("ERROR SAVE CUSTOMER -> ${e.message}")
        }
    }

    override suspend fun updateCustomer(customer: Customer) {
        try {
            val dto = CustomerDto(
                code = customer.code,
                name = customer.name,
                email = customer.email
            )

            val response = remoteDataSource.updateCustomer(customer.code, dto)

            println("UPDATE CUSTOMER -> ${response.success}")

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override suspend fun deleteCustomer(customerCode: String) {
        try {
            remoteDataSource.deleteCustomer(customerCode)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}