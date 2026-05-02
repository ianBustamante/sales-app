package com.example.sales.presentation.customer.create

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun CreateCustomerScreen(
    viewModel: CreateCustomerViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {

    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                CreateCustomerUIEffect.NavigateBack ->
                    onNavigateBack()

                is CreateCustomerUIEffect.ShowError ->
                    snackbarHostState.showSnackbar(effect.message)

                is CreateCustomerUIEffect.ShowSuccess ->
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
                .padding(20.dp)
                .padding(top = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            Text(
                text = if (state.isEditing) "Editar cliente" else "Agregar cliente",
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

                    // 🔥 CODE BLOQUEADO EN EDICIÓN
                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.code,
                        onValueChange = {
                            if (!state.isEditing) {
                                viewModel.onEvent(
                                    CreateCustomerUIEvent.CodeChanged(it)
                                )
                            }
                        },
                        label = { Text("Código") },
                        enabled = !state.isEditing
                    )

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.name,
                        onValueChange = {
                            viewModel.onEvent(
                                CreateCustomerUIEvent.NameChanged(it)
                            )
                        },
                        label = { Text("Nombre") }
                    )

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.email,
                        onValueChange = {
                            viewModel.onEvent(
                                CreateCustomerUIEvent.EmailChanged(it)
                            )
                        },
                        label = { Text("Correo") }
                    )

                    OutlinedTextField(
                        modifier = Modifier.fillMaxWidth(),
                        value = state.purchaseHistory,
                        onValueChange = {
                            viewModel.onEvent(
                                CreateCustomerUIEvent.PurchaseHistoryChanged(it)
                            )
                        },
                        label = { Text("Historial de compras") }
                    )

                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        onClick = {
                            viewModel.onEvent(
                                CreateCustomerUIEvent.SaveClicked
                            )
                        },
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text(if (state.isEditing) "Actualizar" else "Guardar")
                    }
                }
            }
        }
    }
}