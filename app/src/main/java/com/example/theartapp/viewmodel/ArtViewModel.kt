package com.example.theartapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.theartapp.ArtPhotoApplication
import com.example.theartapp.data.ArtPhotoRepository
import com.example.theartapp.model.PixabayImage
import kotlinx.coroutines.launch
import java.io.IOException

sealed interface ArtUiState {
    data class Success(val photos: List<PixabayImage>) : ArtUiState
    object Error : ArtUiState
    object Loading : ArtUiState
}

class ArtViewModel(private val artPhotosRepository: ArtPhotoRepository) : ViewModel() {
    var artUiState: ArtUiState by mutableStateOf(ArtUiState.Loading)
        private set

    init {
        getArtPhotos()
    }

    fun getArtPhotos() {
        viewModelScope.launch {
            artUiState = ArtUiState.Loading
            artUiState = try {
                ArtUiState.Success(artPhotosRepository.getPhotos())
            } catch (e: IOException) {
                ArtUiState.Error
            } catch (e: Exception) {
                ArtUiState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as ArtPhotoApplication)
                val artPhotosRepository = application.container.artPhotosRepository
                ArtViewModel(artPhotosRepository = artPhotosRepository)
            }
        }
    }
}
