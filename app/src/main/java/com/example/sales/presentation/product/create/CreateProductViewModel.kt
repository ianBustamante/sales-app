package com.example.sales.presentation.product.create

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sales.domain.model.Product
import com.example.sales.domain.usecase.product.CreateProductUseCase
import com.example.sales.domain.usecase.product.FindProductByCodeUseCase
import com.example.sales.domain.usecase.product.UpdateProductUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateProductViewModel @Inject constructor(
    private val createProductUseCase: CreateProductUseCase,
    private val updateProductUseCase: UpdateProductUseCase,
    private val findProductByCodeUseCase: FindProductByCodeUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(CreateProductUIState())
    val state: StateFlow<CreateProductUIState> = _state

    private val _effect = Channel<CreateProductUIEffect>()
    val effect = _effect.receiveAsFlow()

    init {
        val productCode: String? = savedStateHandle["productCode"]
        if (productCode != null) {
            updateState { copy(isEditing = true, code = productCode) }
            loadProduct(productCode)
        }
    }

    private fun loadProduct(code: String) {
        viewModelScope.launch {
            updateState { copy(isLoading = true) }

            try {
                val product = findProductByCodeUseCase(code)
                if (product != null) {
                    updateState {
                        copy(
                            description = product.description,
                            category = product.category,
                            price = product.price.toString(),
                            stock = product.stock.toString(),
                            taxable = product.taxable
                        )
                    }
                }
            } catch (e: Exception) {
                sendEffect(CreateProductUIEffect.ShowError("Error loading product"))
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }

    fun onEvent(event: CreateProductUIEvent) {
        when (event) {
            is CreateProductUIEvent.CodeChanged ->
                updateState { copy(code = event.value) }

            is CreateProductUIEvent.DescriptionChanged ->
                updateState { copy(description = event.value) }

            is CreateProductUIEvent.CategoryChanged ->
                updateState { copy(category = event.value) }

            is CreateProductUIEvent.PriceChanged ->
                updateState { copy(price = event.value) }

            is CreateProductUIEvent.StockChanged ->
                updateState { copy(stock = event.value) }

            is CreateProductUIEvent.TaxableChanged ->
                updateState { copy(taxable = event.value) }

            CreateProductUIEvent.SaveClicked ->
                saveProduct()
        }
    }

    private fun saveProduct() {
        val s = state.value

        if (s.code.isBlank()) {
            sendEffect(CreateProductUIEffect.ShowError("Code required"))
            return
        }

        viewModelScope.launch {
            updateState { copy(isLoading = true) }

            try {
                val product = Product(
                    code = s.code,
                    description = s.description,
                    category = s.category,
                    price = s.price.toDoubleOrNull() ?: 0.0,
                    stock = s.stock.toIntOrNull() ?: 0,
                    taxable = s.taxable
                )

                if (s.isEditing) {
                    updateProductUseCase(product)
                    sendEffect(CreateProductUIEffect.ShowSuccess("Producto actualizado"))
                } else {
                    createProductUseCase(product)
                    sendEffect(CreateProductUIEffect.ShowSuccess("Producto creado"))
                }

                sendEffect(CreateProductUIEffect.NavigateBack)

            } catch (e: Exception) {
                sendEffect(CreateProductUIEffect.ShowError(e.message ?: "Error"))
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }

    private fun updateState(update: CreateProductUIState.() -> CreateProductUIState) {
        _state.update(update)
    }

    private fun sendEffect(effect: CreateProductUIEffect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }
}