package edu.itvo.kmp1.feature.customer.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.kmp1.feature.customer.domain.model.Customer
import edu.itvo.kmp1.feature.customer.presentation.event.CustomerEvent
import edu.itvo.kmp1.feature.customer.presentation.viewmodel.CustomerViewModel

@Composable
fun CustomerListScreen(
    viewModel: CustomerViewModel,
    onAddClick: () -> Unit,
    onNavigateToProducts: () -> Unit,
    modifier: Modifier = Modifier
) {
    val customerList by viewModel.customers.collectAsState(initial = emptyList())

    Scaffold { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Barra superior de navegación entre módulos
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = "Clientes", style = MaterialTheme.typography.titleLarge)
                    TextButton(
                        onClick = onNavigateToProducts,
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text("Ir a Productos 📦 ▶", color = MaterialTheme.colorScheme.secondary)
                    }
                }

                Button(onClick = onAddClick) {
                    Text("Agregar +")
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))

            // Contenedor principal del listado dinámico
            Box(modifier = Modifier.fillMaxSize().weight(1f)) {
                if (customerList.isEmpty()) {
                    Text(
                        text = "No hay clientes registrados o cargando...",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(customerList) { item: Customer ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 8.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            )
                        ) {
                            // Organizamos los datos a la izquierda y el botón de borrado a la derecha
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                // Sección de textos
                                Column(modifier = Modifier.weight(0.7f)) {
                                    Text(text = item.name, style = MaterialTheme.typography.titleMedium)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(text = "Email: ${item.email}", style = MaterialTheme.typography.bodyMedium)
                                }

                                // Botón estilizado para forzar la eliminación de registros de MySQL
                                Button(
                                    onClick = {
                                        viewModel.onEvent(CustomerEvent.DeleteCustomer(item.id))
                                    },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.error
                                    ),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                                    modifier = Modifier.padding(start = 8.dp)
                                ) {
                                    Text("Borrar", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}