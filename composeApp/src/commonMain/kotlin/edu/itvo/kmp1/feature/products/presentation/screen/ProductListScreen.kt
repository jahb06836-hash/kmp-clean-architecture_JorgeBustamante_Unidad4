package edu.itvo.kmp1.feature.products.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.kmp1.feature.products.presentation.component.ProductItemCard
import edu.itvo.kmp1.feature.products.presentation.event.ProductEvent
import edu.itvo.kmp1.feature.products.presentation.viewmodel.ProductViewModel

@Composable
fun ProductListScreen(
    viewModel: ProductViewModel,
    onAddClick: () -> Unit,
    onNavigateToCustomers: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onEvent(ProductEvent.LoadProducts)
    }

    Scaffold { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Productos", style = MaterialTheme.typography.titleLarge)
                    TextButton(
                        onClick = onNavigateToCustomers,
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text("◀ Volver a Clientes 👥", color = MaterialTheme.colorScheme.primary)
                    }
                }

                Button(onClick = onAddClick) {
                    Text("Agregar +")
                }
            }

            Box(modifier = Modifier.fillMaxSize().weight(1f)) {
                if (uiState.isLoading) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                uiState.errorMessage?.let { error ->
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier.align(Alignment.Center).padding(16.dp)
                    )
                }

                if (!uiState.isLoading && uiState.products.isEmpty()) {
                    Text(
                        text = "No hay productos disponibles.",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(uiState.products) { item ->
                        ProductItemCard(
                            product = item,
                            onDeleteClick = { code ->
                                viewModel.onEvent(ProductEvent.DeleteProduct(code))
                            }
                        )
                    }
                }
            }
        }
    }
}