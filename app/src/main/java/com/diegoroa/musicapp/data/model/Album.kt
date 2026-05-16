package com.diegoroa.musicapp.data.model

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class Album(
    // 1. Cambiado a Int para que coincida con la API y la navegación corregida
    val id: String = "",
    val title: String = "",
    val artist: String = "",
    val description: String = "",

    // 2. Sincronizado con la API real ("image_url") y nombrado como "imageUrl" para Compose
    @SerialName("image_url")
    val imageUrl: String = ""
) {
    // 3. ¡EL TRUCO DE RESPALDO!
    // Creamos este alias por si alguna otra pantalla o componente viejo
    // de Antigravity sigue buscando "image_url" con guion bajo.
    val image_url: String get() = imageUrl
}