package edu.itvo.kmp1.feature.customer.presentation.viewmodel

import edu.itvo.kmp1.feature.customer.domain.model.Customer
import edu.itvo.kmp1.feature.customer.domain.usecase.DeleteCustomerUseCase
import edu.itvo.kmp1.feature.customer.domain.usecase.ObserveCustomersUseCase
import edu.itvo.kmp1.feature.customer.domain.usecase.SaveCustomerUseCase
import edu.itvo.kmp1.feature.customer.presentation.event.CustomerEvent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import me.tatarka.inject.annotations.Inject

class CustomerViewModel @Inject constructor(
    private val observeCustomersUseCase: ObserveCustomersUseCase,
    private val saveCustomerUseCase: SaveCustomerUseCase,
    private val deleteCustomerUseCase: DeleteCustomerUseCase
){

    private val scope = CoroutineScope(Dispatchers.Main)

    private val _customers =
        MutableStateFlow<List<Customer>>(emptyList())

    val customers: StateFlow<List<Customer>> = _customers

    init {
        observeCustomers()
    }

    private fun observeCustomers() {
        scope.launch {
            observeCustomersUseCase()
                .collect { list ->
                    _customers.value = list
                }
        }
    }

    // Propósito: Administra los eventos de la pantalla, forzando la recarga en tiempo real tras guardar o borrar de MySQL.
    fun onEvent(event: CustomerEvent) {
        when (event) {

            is CustomerEvent.SaveCustomer -> {
                scope.launch {
                    // Guarda el registro en MySQL y espera a que termine
                    launch { saveCustomerUseCase(event.customer) }.join()
                    // Refresca la interfaz automáticamente
                    observeCustomers()
                }
            }

            is CustomerEvent.DeleteCustomer -> {
                scope.launch {
                    // 1. 🔹 Lanza el borrado a Bun y con '.join()' obligamos a esperar a que termine la petición de red
                    launch { deleteCustomerUseCase(event.id) }.join()

                    // 2. 🔹 Recarga la lista fresca de la base de datos de inmediato
                    observeCustomers()
                }
            }
        }
    }
}