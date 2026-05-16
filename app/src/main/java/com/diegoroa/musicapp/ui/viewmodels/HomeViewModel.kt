package com.diegoroa.musicapp.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.diegoroa.musicapp.data.model.Album
import com.diegoroa.musicapp.data.repository.MusicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(val albums: List<Album>) : HomeUiState
    data class Error(val message: String) : HomeUiState
}

class HomeViewModel(private val repository: MusicRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        fetchAlbums()
    }

    fun fetchAlbums() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            try {
                // 1. Llamamos directamente a la lista de álbumes que regresa el repositorio
                val albums = repository.getAlbums()
                // 2. Si todo sale bien, actualizamos el estado con éxito
                _uiState.value = HomeUiState.Success(albums)
            } catch (e: Exception) {
                // 3. Si la petición de internet falla, atrapamos el error aquí
                _uiState.value = HomeUiState.Error(e.localizedMessage ?: "Unknown error occurred")
            }
        }
    }
}

