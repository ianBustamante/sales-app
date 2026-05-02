package com.example.sales.presentation.product.create

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun CreateProductScreen(
    viewModel: CreateProductViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {

    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                CreateProductUIEffect.NavigateBack -> onNavigateBack()

                is CreateProductUIEffect.ShowError ->
                    snackbarHostState.showSnackbar(effect.message)

                is CreateProductUIEffect.ShowSuccess ->
                    snackbarHostState.showSnackbar(effect.message)
            }
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            Text(
                text = if (state.isEditing) "Editar producto" else "Agregar producto",
                style = MaterialTheme.typography.titleLarge
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    // 🔥 CODE (BLOQUEADO EN EDICIÓN)
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.code,
                        onValueChange = {
                            viewModel.onEvent(
                                CreateProductUIEvent.CodeChanged(it)
                            )
                        },
                        label = { Text("Code") },
                        enabled = !state.isEditing // 🔥 CLAVE
                    )

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.description,
                        onValueChange = {
                            viewModel.onEvent(
                                CreateProductUIEvent.DescriptionChanged(it)
                            )
                        },
                        label = { Text("Descripción") }
                    )

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.category,
                        onValueChange = {
                            viewModel.onEvent(
                                CreateProductUIEvent.CategoryChanged(it)
                            )
                        },
                        label = { Text("Categoría") }
                    )

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.price,
                        onValueChange = {
                            viewModel.onEvent(
                                CreateProductUIEvent.PriceChanged(it)
                            )
                        },
                        label = { Text("Precio") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.stock,
                        onValueChange = {
                            viewModel.onEvent(
                                CreateProductUIEvent.StockChanged(it)
                            )
                        },
                        label = { Text("Disponibilidad") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )

                    Column {
                        Text("¿Aplica impuesto?")
                        Row(verticalAlignment = Alignment.CenterVertically) {

                            Switch(
                                checked = state.taxable,
                                onCheckedChange = {
                                    viewModel.onEvent(
                                        CreateProductUIEvent.TaxableChanged(it)
                                    )
                                }
                            )

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(if (state.taxable) "Sí" else "No")
                        }
                    }

                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        onClick = {
                            viewModel.onEvent(CreateProductUIEvent.SaveClicked)
                        },
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(
                            if (state.isEditing) "Actualizar" else "Guardar"
                        )
                    }
                }
            }
        }
    }
}