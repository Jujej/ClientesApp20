package com.example.clientesapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.clientesapp.data.local.ClienteEntity

@Composable
fun ClienteListScreen(viewModel: ClienteViewModel) {
    val clientes by viewModel.clientes.collectAsState()

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Lista de Clientes", style = MaterialTheme.typography.titleLarge)
            LazyColumn {
                items(clientes) { cliente ->
                    ClienteItem(cliente)
                }
            }
        }
    }
}

@Composable
fun ClienteItem(cliente: ClienteEntity) {
    Card(modifier = Modifier
        .padding(vertical = 6.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text("ID: ${'$'}{cliente.id}", style = MaterialTheme.typography.bodyMedium)
            Text("Nome: ${'$'}{cliente.nome}", style = MaterialTheme.typography.bodyLarge)
            Text("Email: ${'$'}{cliente.email}", style = MaterialTheme.typography.bodySmall)
        }
    }
}
