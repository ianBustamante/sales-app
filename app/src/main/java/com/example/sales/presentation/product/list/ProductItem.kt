package com.example.sales.presentation.product.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sales.domain.model.Product


@Composable
fun ProductItem(
    product: Product,
    onDeleteProduct: (Product) -> Unit,
    onEditProduct: (Product) -> Unit // 🔥 NUEVO
) {

    Column(modifier = Modifier.fillMaxWidth()) {

        Text(text = product.description)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {

            Button(
                onClick = { onEditProduct(product) } // 🔥 CLAVE
            ) {
                Text("Editar")
            }

            Button(
                onClick = { onDeleteProduct(product) }
            ) {
                Text("Eliminar")
            }
        }
    }
}