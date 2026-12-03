package com.manizeh.mercado.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ApiClient {
    private fun retrofit(url: String): Retrofit =
        Retrofit.Builder()
            .baseUrl(url)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    val products: DummyJsonService =
        retrofit("https://dummyjson.com/").create(DummyJsonService::class.java)

    val posts: JsonPlaceholderService =
        retrofit("https://jsonplaceholder.typicode.com/").create(JsonPlaceholderService::class.java)

    val exchange: FrankfurterService =
        retrofit("https://api.frankfurter.dev/").create(FrankfurterService::class.java)
}
