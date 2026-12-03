package com.manizeh.mercado.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface DummyJsonService {
    @GET("products")
    suspend fun getProducts(): ProductsResponse
}

interface JsonPlaceholderService {
    @GET("posts")
    suspend fun getPosts(): List<PostDto>
}

interface FrankfurterService {
    @GET("v2/rates")
    suspend fun getRates(
        @Query("base") base: String = "USD",
        @Query("quotes") quotes: String = "EUR,BOB"
    ): List<ExchangeRateDto>
}
