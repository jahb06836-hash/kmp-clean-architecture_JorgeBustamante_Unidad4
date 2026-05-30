package edu.itvo.kmp1.feature.products.presentation.screen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import edu.itvo.kmp1.feature.products.presentation.component.ProductFormCard
import edu.itvo.kmp1.feature.products.presentation.event.ProductEvent
import edu.itvo.kmp1.feature.products.presentation.viewmodel.ProductViewModel

@Composable
fun ProductFormScreen(
    viewModel: ProductViewModel,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold { paddingValues ->
        ProductFormCard(
            onSaveClick = { product ->
                viewModel.onEvent(ProductEvent.SaveProduct(product))
                onNavigateBack() // Regresa automáticamente al listado después de insertar
            },
            modifier = modifier.fillMaxSize().padding(paddingValues)
        )
    }
}