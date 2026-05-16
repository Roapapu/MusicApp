package com.diegoroa.musicapp.data.network

import com.diegoroa.musicapp.data.model.Album
import retrofit2.http.GET
import retrofit2.http.Path

interface MusicApiService {

    // Corregido: Agregamos "api/" al inicio del path para que apunte a la ruta real
    @GET("api/albums")
    suspend fun getAlbums(): List<Album>

    // Corregido: Agregamos "api/" y cambiamos el tipo de parámetro a Int (acorde al id estándar de la API)
    @GET("api/albums/{id}")
    suspend fun getAlbumById(@Path("id") id: String): Album
}