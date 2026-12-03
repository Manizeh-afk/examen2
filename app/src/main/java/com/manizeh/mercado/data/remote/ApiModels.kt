package com.manizeh.mercado.data.remote

import com.google.gson.annotations.SerializedName

data class ProductsResponse(
    @SerializedName("products") val products: List<ProductDto> = emptyList()
)

data class ProductDto(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val category: String,
    val thumbnail: String,
    val rating: RatingDto?
)

data class RatingDto(val rate: Double = 0.0)

data class PostDto(
    val userId: Int,
    val id: Int,
    val title: String,
    val body: String
)

data class ExchangeRateDto(
    val date: String,
    val base: String,
    val quote: String,
    val rate: Double
)
