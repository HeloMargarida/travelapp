package com.senac.BookStore.data.model

data class Livro(
    val key: String,
    val title: String,
    val author_name: List<String>?,
    val cover_i: Int?,
    val first_publish_year: Int?,
    val subject: List<String>?
) {
    fun getCoverUrl(): String {
        return if (cover_i != null) {
            "https://covers.openlibrary.org/b/id/$cover_i-M.jpg"
        } else {
            "https://via.placeholder.com/150x200?text=Sem+Capa"
        }
    }

    fun getAuthor(): String = author_name?.firstOrNull() ?: "Autor desconhecido"

    fun getPreco(): String {
        // Preço simulado baseado no ID da capa para parecer real
        val base = (cover_i ?: 1) % 50 + 20
        return "R$ $base,90"
    }

    fun getDescricao(): String {
        val subjects = subject?.take(3)?.joinToString(", ") ?: "Literatura geral"
        return "Publicado em ${first_publish_year ?: "N/A"} · $subjects"
    }
}