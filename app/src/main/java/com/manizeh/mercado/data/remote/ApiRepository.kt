package com.manizeh.mercado.data.remote

class ApiRepository(
    private val productsApi: DummyJsonService = ApiClient.products,
    private val postsApi: JsonPlaceholderService = ApiClient.posts,
    private val exchangeApi: FrankfurterService = ApiClient.exchange
) {
    suspend fun getProducts() = productsApi.getProducts().products
    suspend fun getPosts() = postsApi.getPosts()
    suspend fun getRates() = exchangeApi.getRates()
}
