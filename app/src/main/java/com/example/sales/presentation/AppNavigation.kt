package com.example.sales.presentation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType // 👈 Asegúrate de tener este import
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.sales.presentation.customer.create.CreateCustomerScreen
import com.example.sales.presentation.customer.list.ListCustomerScreen
import com.example.sales.presentation.product.create.CreateProductScreen
import com.example.sales.presentation.product.list.ListProductScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "product_list"
    ) {
        // Pantalla de Lista de Productos
        composable("product_list") {
            ListProductScreen(
                viewModel = hiltViewModel(),
                onAddProduct = {
                    navController.navigate("create_product")
                },
                onEditProduct = { code -> // 🔥 ESTE FALTABA
                    navController.navigate("create_product?productCode=$code")
                },
                onGoToCustomers = {
                    navController.navigate("customer_list")
                }
            )
        }

        // Pantalla de Crear Producto
        composable(
            route = "create_product?productCode={productCode}",
            arguments = listOf(
                navArgument("productCode") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {
            CreateProductScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // Pantalla de Lista de Clientes
        composable("customer_list") {
            ListCustomerScreen(
                viewModel = hiltViewModel(),
                onAddCustomer = {
                    navController.navigate("create_customer")
                },
                // 👇 ESTA ES LA LÍNEA QUE FALTABA Y QUE ARREGLA EL ERROR
                onEditCustomer = { code ->
                    navController.navigate("create_customer?customerCode=$code")
                },
                onGoToProducts = {
                    navController.navigate("product_list")
                }
            )
        }

        // Pantalla de Crear/Editar Cliente
        composable(
            route = "create_customer?customerCode={customerCode}",
            arguments = listOf(
                navArgument("customerCode") {
                    type = NavType.StringType // 👈 Definimos que es un texto
                    nullable = true
                    defaultValue = null
                }
            )
        ) {
            CreateCustomerScreen(
                // Aquí Hilt se encarga del ViewModel automáticamente
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}