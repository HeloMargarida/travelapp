package com.senac.travelapp.data.api
import com.senac.travelapp.data.model.Livro
import retrofit2.http.GET

interface ApiService {

    @GET("books")
    suspend fun getLivros(): List<Livro>
}