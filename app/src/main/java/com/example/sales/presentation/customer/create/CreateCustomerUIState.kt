package com.example.sales.presentation.customer.create

data class CreateCustomerUIState(
    val code: String = "",
    val name: String = "",
    val email: String = "",             // 👈 Agregado
    val purchaseHistory: String = "",    // 👈 Agregado
    val isLoading: Boolean = false,
    val isEditing: Boolean = false       // 👈 Agregado
)