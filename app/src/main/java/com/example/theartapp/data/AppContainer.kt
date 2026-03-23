package com.example.theartapp.data

import com.example.theartapp.network.ArtApiService
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit

interface AppContainer {
    val artPhotosRepository: ArtPhotoRepository
}

class DefaultAppContainer : AppContainer {
    private val BASE_URL = "https://pixabay.com/api/"

    private val json = Json {
        ignoreUnknownKeys = true
    }

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .baseUrl(BASE_URL)
        .build()

    private val retrofitService: ArtApiService by lazy {
        retrofit.create(ArtApiService::class.java)
    }

    override val artPhotosRepository: ArtPhotoRepository by lazy {
        NetworkArtPhotoRepository(retrofitService)
    }
}
