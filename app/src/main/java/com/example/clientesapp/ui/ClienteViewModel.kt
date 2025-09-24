package com.example.clientesapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.clientesapp.data.local.ClienteEntity
import com.example.clientesapp.data.repository.ClienteRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ClienteViewModel(private val repository: ClienteRepository) : ViewModel() {
    val clientes: StateFlow<List<ClienteEntity>> =
        repository.getClientes()
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
}
