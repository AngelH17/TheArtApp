package com.example.theartapp.data

import com.example.theartapp.model.PixabayImage
import com.example.theartapp.network.ArtApiService

interface ArtPhotoRepository {
    suspend fun getPhotos(): List<PixabayImage>
}

class NetworkArtPhotoRepository(
    private val artApiService: ArtApiService
) : ArtPhotoRepository {
    override suspend fun getPhotos(): List<PixabayImage> = artApiService.getPhotos().hits
}
