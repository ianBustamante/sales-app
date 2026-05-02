package com.example.sales.presentation.product.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.ui.unit.dp
import com.example.sales.domain.model.Product


@Composable
fun ListProductScreen(
    onAddProduct: () -> Unit,
    onGoToCustomers: () -> Unit,
    onEditProduct: (String) -> Unit, // 🔥 NUEVO
    viewModel: ListProductViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState.collectAsState()
    var productToDelete by remember { mutableStateOf<Product?>(null)}

    Scaffold(
        floatingActionButton = {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.End
            ) {
                Button(
                    onClick = onGoToCustomers,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text("Ver clientes")
                }

                FloatingActionButton(
                    onClick = onAddProduct
                ) {
                    Icon(Icons.Default.Add, contentDescription = null)
                }
            }
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            when {
                uiState.isLoading -> {
                    CircularProgressIndicator()
                }

                uiState.products.isEmpty() -> {
                    EmptyProductsView()
                }

                else -> {
                    ListProduct(
                        products = uiState.products,
                        onDeleteProduct = { product ->
                            productToDelete = product
                        },
                        onEditProduct = { product ->
                            onEditProduct(product.code) // 🔥 CLAVE
                        }
                    )
                }
            }
        }

        productToDelete?.let { product ->
            AlertDialog(
                onDismissRequest = { productToDelete = null },
                title = { Text("Confirmar eliminación") },
                text = { Text("Eliminar ${product.description}?") },
                confirmButton = {
                    TextButton(
                        onClick = {
                            viewModel.deleteProduct(product)
                            productToDelete = null
                        }
                    ) { Text("Eliminar") }
                },
                dismissButton = {
                    TextButton(
                        onClick = { productToDelete = null }
                    ) { Text("Cancelar") }
                }
            )
        }
    }
}