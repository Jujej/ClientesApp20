package com.example.clientesapp.data.remote

import retrofit2.http.GET

interface ApiService {
    @GET("clientes")
    suspend fun getClientes(): List<ClienteDto>
}
