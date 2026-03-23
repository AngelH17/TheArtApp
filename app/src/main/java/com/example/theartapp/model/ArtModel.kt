package com.example.theartapp.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class PixabayResponse(
    val total: Int,
    val totalHits: Int,
    val hits: List<PixabayImage>
)

@Serializable
data class PixabayImage(
    val id: Int,
    @SerialName("webformatURL")
    val webformatUrl: String,
    @SerialName("largeImageURL")
    val largeImageUrl: String,
    val tags: String
)
