package com.diegoroa.musicapp.data.repository

import com.diegoroa.musicapp.data.model.Album
import com.diegoroa.musicapp.data.network.NetworkModule

class MusicRepository {
    suspend fun getAlbums(): List<Album> {
        return NetworkModule.musicApiService.getAlbums()
    }

    // CORREGIDO: Cambiado a String
    suspend fun getAlbumById(id: String): Album {
        return NetworkModule.musicApiService.getAlbumById(id)
    }
}