package com.example.clientesapp.data.repository

import com.example.clientesapp.data.local.ClienteDao
import com.example.clientesapp.data.local.ClienteEntity
import com.example.clientesapp.data.remote.ApiService
import kotlinx.coroutines.flow.Flow

class ClienteRepository(
    private val api: ApiService,
    private val dao: ClienteDao
) {
    fun getClientes(): Flow<List<ClienteEntity>> = dao.getClientes()

    suspend fun syncClientes() {
        val clientesApi = api.getClientes()
        val clientesEntity = clientesApi.map {
            ClienteEntity(it.id, it.nome, it.email)
        }
        dao.insertClientes(clientesEntity)
    }
}
