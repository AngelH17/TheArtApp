package com.example.theartapp.network

import com.example.theartapp.model.PixabayImage
import com.example.theartapp.model.PixabayResponse
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.http.GET

private const val BASE_URL = "https://pixabay.com/api/"

private val json = Json {
    ignoreUnknownKeys = true
}

private val retrofit = Retrofit.Builder()
    .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
    .baseUrl(BASE_URL)
    .build()

interface ArtApiService {
    @GET("?key=55097660-75d859470551ddedd718e2b7d&q=art&image_type=photo&per_page=70")
    suspend fun getPhotos(): PixabayResponse
}


object ArtApi {
    val retrofitService: ArtApiService by lazy {
        retrofit.create(ArtApiService::class.java)
    }
}
