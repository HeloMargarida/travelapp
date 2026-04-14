package com.senac.BookStore.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.senac.BookStore.data.model.Livro
import com.senac.BookStore.data.repository.LivroRepository
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen() {
    val repository = remember { LivroRepository() }
    var livros by remember { mutableStateOf<List<Livro>>(emptyList()) }
    var erro by remember { mutableStateOf("") }
    var carregando by remember { mutableStateOf(false) }
    var busca by remember { mutableStateOf("travel") }

    val scope = rememberCoroutineScope()

    fun carregar() {
        scope.launch {
            carregando = true
            erro = ""
            try {
                livros = repository.getLivros(busca)
            } catch (e: Exception) {
                erro = "Erro ao carregar: ${e.message}"
                Log.e("API", "Erro: ${e.message}")
            } finally {
                carregando = false
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "📚 Book Store",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de busca
        OutlinedTextField(
            value = busca,
            onValueChange = { busca = it },
            label = { Text("Buscar livros") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = { carregar() },
            modifier = Modifier.fillMaxWidth(),
            enabled = !carregando,
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(if (carregando) "Buscando..." else "🔍 Buscar Livros")
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (carregando) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }

        if (erro.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = erro, color = MaterialTheme.colorScheme.error)
        }

        if (livros.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "${livros.size} livros encontrados",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.outline
            )
            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(livros) { livro ->
                    LivroCard(livro)
                }
            }
        }
    }
}

@Composable
fun LivroCard(livro: Livro) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Imagem da capa
            AsyncImage(
                model = livro.getCoverUrl(),
                contentDescription = "Capa do livro ${livro.title}",
                modifier = Modifier
                    .width(80.dp)
                    .height(110.dp)
                    .clip(RoundedCornerShape(10.dp)),
                contentScale = ContentScale.Crop
            )

            // Informações
            Column(
                modifier = Modifier
                    .weight(1f)
                    .height(110.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = livro.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = livro.getAuthor(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.outline,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = livro.getDescricao(),
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Preço + botão
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = livro.getPreco(),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    FilledTonalButton(
                        onClick = {},
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text("Comprar", style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }
    }
}