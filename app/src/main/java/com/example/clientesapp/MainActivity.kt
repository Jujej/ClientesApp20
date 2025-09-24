package com.example.clientesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.room.Room
import com.example.clientesapp.data.local.AppDatabase
import com.example.clientesapp.data.repository.ClienteRepository
import com.example.clientesapp.data.remote.ApiService
import com.example.clientesapp.ui.ClienteListScreen
import com.example.clientesapp.ui.ClienteViewModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "clientes.db"
        ).fallbackToDestructiveMigration()
        // prepopulate is handled in AppDatabase callback
        val database = db.build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://example.com/") // placeholder
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val api = retrofit.create(ApiService::class.java)

        val repository = ClienteRepository(api, database.clienteDao())
        val viewModel = ClienteViewModel(repository)

        setContent {
            Surface {
                ClienteListScreen(viewModel = viewModel)
            }
            // load from repo if needed
            LaunchedEffect(Unit) {
                // repository.syncClientes() // optional: sync with API
            }
        }
    }
}
