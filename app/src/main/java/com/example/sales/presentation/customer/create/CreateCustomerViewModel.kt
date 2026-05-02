package com.example.sales.presentation.customer.create

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sales.domain.model.Customer
import com.example.sales.domain.usecase.customer.CreateCustomerUseCase
import com.example.sales.domain.usecase.customer.FindCustomerByCodeUseCase
import com.example.sales.domain.usecase.customer.UpdateCustomerUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.text.isBlank

@HiltViewModel
class CreateCustomerViewModel @Inject constructor(
    private val createCustomerUseCase: CreateCustomerUseCase,
    private val updateCustomerUseCase: UpdateCustomerUseCase, // 👈 Nuevo
    private val findCustomerByCodeUseCase: FindCustomerByCodeUseCase, // 👈 Nuevo
    savedStateHandle: SavedStateHandle // 👈 Para leer el customerCode de la ruta
) : ViewModel() {

    private val _state = MutableStateFlow(CreateCustomerUIState())
    val state: StateFlow<CreateCustomerUIState> = _state

    private val _effect = Channel<CreateCustomerUIEffect>()
    val effect = _effect.receiveAsFlow()

    init {
        // Al iniciar, verificamos si hay un código en la navegación
        val customerCode: String? = savedStateHandle["customerCode"]
        if (customerCode != null) {
            updateState { copy(isEditing = true, code = customerCode) }
            loadCustomerData(customerCode)
        }
    }

    private fun loadCustomerData(code: String) {
        viewModelScope.launch {
            updateState { copy(isLoading = true) }
            try {
                val customer = findCustomerByCodeUseCase(code)
                if (customer != null) {
                    updateState {
                        copy(
                            name = customer.name,
                            email = customer.email,
                            purchaseHistory = customer.purchaseHistory
                        )
                    }
                }
            } catch (e: Exception) {
                sendEffect(CreateCustomerUIEffect.ShowError("Error loading customer"))
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }

    private fun updateState(update: CreateCustomerUIState.() -> CreateCustomerUIState) {
        _state.update(update)
    }

    fun onEvent(event: CreateCustomerUIEvent) {
        when (event) {
            is CreateCustomerUIEvent.CodeChanged -> updateState { copy(code = event.value) }
            is CreateCustomerUIEvent.NameChanged -> updateState { copy(name = event.value) }
            is CreateCustomerUIEvent.EmailChanged -> updateState { copy(email = event.value) }
            is CreateCustomerUIEvent.PurchaseHistoryChanged -> updateState { copy(purchaseHistory = event.value) }
            CreateCustomerUIEvent.SaveClicked -> saveCustomer()
        }
    }

    private fun saveCustomer() {
        val currentState = state.value

        if (currentState.code.isBlank()) {
            sendEffect(CreateCustomerUIEffect.ShowError("Code required"))
            return
        }

        viewModelScope.launch {
            updateState { copy(isLoading = true) }
            try {
                val customer = Customer(
                    code = currentState.code,
                    name = currentState.name,
                    email = currentState.email,
                    purchaseHistory = currentState.purchaseHistory
                )

                // 👆 AQUÍ SE DECIDE: ¿CREAR O ACTUALIZAR?
                if (currentState.isEditing) {
                    updateCustomerUseCase(customer)
                    sendEffect(CreateCustomerUIEffect.ShowSuccess("Customer updated"))
                } else {
                    createCustomerUseCase(customer)
                    sendEffect(CreateCustomerUIEffect.ShowSuccess("Customer created"))
                }

                sendEffect(CreateCustomerUIEffect.NavigateBack)

            } catch (e: Exception) {
                sendEffect(CreateCustomerUIEffect.ShowError(e.message ?: "Unknown error"))
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }

    private fun sendEffect(effect: CreateCustomerUIEffect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }
}