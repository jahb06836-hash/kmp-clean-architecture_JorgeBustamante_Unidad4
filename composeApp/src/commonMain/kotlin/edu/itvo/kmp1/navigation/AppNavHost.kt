package edu.itvo.kmp1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import edu.itvo.kmp1.feature.customer.presentation.screen.CustomerFormScreen
import edu.itvo.kmp1.feature.customer.presentation.screen.CustomerListScreen
import edu.itvo.kmp1.feature.customer.presentation.viewmodel.CustomerViewModel
// Imports de productos
import edu.itvo.kmp1.feature.products.presentation.screen.ProductFormScreen
import edu.itvo.kmp1.feature.products.presentation.screen.ProductListScreen
import edu.itvo.kmp1.feature.products.presentation.viewmodel.ProductViewModel

@Composable
fun AppNavHost(
    customerViewModel: CustomerViewModel,
    productViewModel: ProductViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = CustomerRoutes.List.route
    ) {
        composable(CustomerRoutes.List.route) {
            CustomerListScreen(
                viewModel = customerViewModel,
                onAddClick = {
                    navController.navigate(CustomerRoutes.Form.route)
                },
                onNavigateToProducts = {
                    navController.navigate(ProductRoutes.List.route)
                }
            )
        }
        composable(CustomerRoutes.Form.route) {
            CustomerFormScreen(
                viewModel = customerViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(ProductRoutes.List.route) {
            ProductListScreen(
                viewModel = productViewModel,
                onAddClick = {
                    navController.navigate(ProductRoutes.Form.route)
                },
                onNavigateToCustomers = {
                    navController.navigate(CustomerRoutes.List.route)
                }
            )
        }


        composable(ProductRoutes.Form.route) {
            ProductFormScreen(
                viewModel = productViewModel,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}