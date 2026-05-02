package com.example.sales.domain.usecase.customer

import com.example.sales.domain.model.Customer
import com.example.sales.domain.repository.CustomerRepository
import javax.inject.Inject

class FindCustomerByCodeUseCase @Inject constructor(
    private val repository: CustomerRepository
) {
    suspend operator fun invoke(code: String): Customer? {
        // Simplemente le pide al repositorio que busque al cliente
        return repository.findCustomerByCode(code)
    }
}