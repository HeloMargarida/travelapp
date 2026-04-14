package com.senac.BookStore.data.api

import com.senac.BookStore.data.model.BuscaResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("search.json")
    suspend fun buscarLivros(
        @Query("q") query: String = "travel",
        @Query("limit") limit: Int = 20,
        @Query("lang") lang: String = "por"
    ): BuscaResponse
}