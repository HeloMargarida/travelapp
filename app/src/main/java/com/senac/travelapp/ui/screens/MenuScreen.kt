package com.senac.travelapp.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.senac.travelapp.data.model.Livro
import com.senac.travelapp.data.repository.LivroRepository
import kotlinx.coroutines.launch

@Composable
fun MenuScreen() {

    val repository = remember { LivroRepository() }
    var livros by remember { mutableStateOf<List<Livro>>(emptyList()) }
    var erro by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Menu Principal",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            scope.launch {
                try {
                    livros = repository.getLivros()
                    erro = ""
                    Log.d("API", "Livros: $livros")
                } catch (e: Exception) {
                    erro = "Erro ao carregar API"
                    Log.e("API", "Erro: ${e.message}")
                }
            }
        }) {
            Text("Carregar Livros")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Total de livros: ${livros.size}")

        if (erro.isNotEmpty()) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = erro, color = MaterialTheme.colorScheme.error)
        }
    }
}