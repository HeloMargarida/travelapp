package com.senac.BookStore.data.repository

import android.util.Log
import com.senac.BookStore.data.model.Livro
import com.senac.BookStore.data.api.RetrofitInstance

class LivroRepository {

    suspend fun getLivros(query: String = "travel"): List<Livro> {
        val response = RetrofitInstance.api.buscarLivros(query = query)
        Log.d("API_TESTE", "Total: ${response.docs.size} livros")
        return response.docs
    }
}